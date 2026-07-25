"""
Image processing service for field analysis
"""
import cv2
import numpy as np
from PIL import Image
from typing import Tuple, Dict, List
import io
import base64


class ImageProcessor:
    """Process field images for crop health and obstacle detection"""
    
    @staticmethod
    def analyze_crop_health(image_path_or_bytes) -> Dict:
        """Analyze crop health from image"""
        image = ImageProcessor._load_image(image_path_or_bytes)
        
        # Convert to HSV for better color analysis
        hsv = cv2.cvtColor(image, cv2.COLOR_BGR2HSV)
        
        # Detect green pixels (healthy crops)
        lower_green = np.array([25, 40, 40])
        upper_green = np.array([90, 255, 255])
        mask_green = cv2.inRange(hsv, lower_green, upper_green)
        
        # Detect brown/yellow pixels (unhealthy crops)
        lower_brown = np.array([10, 40, 40])
        upper_brown = np.array([25, 255, 255])
        mask_brown = cv2.inRange(hsv, lower_brown, upper_brown)
        
        # Calculate percentages
        total_pixels = mask_green.size
        green_pixels = np.count_nonzero(mask_green)
        brown_pixels = np.count_nonzero(mask_brown)
        
        green_ratio = green_pixels / total_pixels if total_pixels > 0 else 0
        brown_ratio = brown_pixels / total_pixels if total_pixels > 0 else 0
        
        # Health score (0-100)
        health_score = (green_ratio * 100) - (brown_ratio * 20)
        health_score = max(0, min(100, health_score))
        
        # Detect anomalies (diseased spots)
        anomalies = ImageProcessor._detect_anomalies(mask_green, mask_brown)
        
        return {
            "health_score": round(health_score, 2),
            "green_coverage": round(green_ratio * 100, 2),
            "brown_coverage": round(brown_ratio * 100, 2),
            "anomalies_detected": len(anomalies),
            "analysis": "Healthy crop" if health_score > 70 else ("Moderate concern" if health_score > 40 else "Critical attention needed"),
            "recommendations": ImageProcessor._get_health_recommendations(health_score, anomalies)
        }
    
    @staticmethod
    def detect_obstacles(image_path_or_bytes) -> Dict:
        """Detect obstacles in field image"""
        image = ImageProcessor._load_image(image_path_or_bytes)
        
        # Convert to grayscale
        gray = cv2.cvtColor(image, cv2.COLOR_BGR2GRAY)
        
        # Edge detection
        edges = cv2.Canny(gray, 100, 200)
        
        # Find contours (obstacles)
        contours, _ = cv2.findContours(edges, cv2.RETR_EXTERNAL, cv2.CHAIN_APPROX_SIMPLE)
        
        # Analyze obstacles
        obstacles = []
        for contour in contours:
            area = cv2.contourArea(contour)
            if area > 500:  # Minimum obstacle size
                x, y, w, h = cv2.boundingRect(contour)
                obstacles.append({
                    "location": (x, y),
                    "size": (w, h),
                    "area": float(area)
                })
        
        return {
            "obstacles_count": len(obstacles),
            "obstacles": obstacles[:5],  # Top 5 obstacles
            "clearance_percentage": max(0, 100 - (len(obstacles) * 5))
        }
    
    @staticmethod
    def get_field_coordinates(image_path_or_bytes) -> Dict:
        """Extract GPS/coordinate information from field image"""
        # In real scenario, this would read EXIF data
        # For now, return simulated coordinates
        return {
            "latitude": 37.7749 + np.random.uniform(-0.01, 0.01),
            "longitude": -122.4194 + np.random.uniform(-0.01, 0.01),
            "altitude": 10.0,
            "field_area_hectares": 5.0
        }
    
    @staticmethod
    def _load_image(image_path_or_bytes):
        """Load image from file path or bytes"""
        if isinstance(image_path_or_bytes, str):
            return cv2.imread(image_path_or_bytes)
        elif isinstance(image_path_or_bytes, bytes):
            nparr = np.frombuffer(image_path_or_bytes, np.uint8)
            return cv2.imdecode(nparr, cv2.IMREAD_COLOR)
        else:
            return image_path_or_bytes
    
    @staticmethod
    def _detect_anomalies(mask_healthy, mask_unhealthy):
        """Detect anomalous regions"""
        # Morphological operations to find clusters
        kernel = cv2.getStructuringElement(cv2.MORPH_RECT, (5, 5))
        anomalies = cv2.morphologyEx(mask_unhealthy, cv2.MORPH_OPEN, kernel)
        
        contours, _ = cv2.findContours(anomalies, cv2.RETR_EXTERNAL, cv2.CHAIN_APPROX_SIMPLE)
        return [(cv2.boundingRect(c)) for c in contours if cv2.contourArea(c) > 100]
    
    @staticmethod
    def _get_health_recommendations(health_score: float, anomalies: List) -> List[str]:
        """Get farming recommendations based on health"""
        recommendations = []
        
        if health_score < 40:
            recommendations.append("Immediate irrigation required")
            recommendations.append("Check for pest infestation")
            recommendations.append("Consider fungicide treatment")
        elif health_score < 70:
            recommendations.append("Monitor watering schedule")
            recommendations.append("Increase fertilizer application")
            recommendations.append("Watch for disease symptoms")
        else:
            recommendations.append("Continue normal care routine")
            recommendations.append("Maintain current watering schedule")
        
        if len(anomalies) > 3:
            recommendations.append("High anomaly count - investigate affected areas")
        
        return recommendations
