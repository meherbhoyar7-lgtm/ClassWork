"""
Robot service for simulation and task execution
"""
from typing import Dict, List, Tuple
from dataclasses import dataclass, asdict
import json
import random
from datetime import datetime


@dataclass
class RobotState:
    """Current state of the robot"""
    x: float
    y: float
    battery: float  # 0-100%
    status: str  # "idle", "moving", "working", "charging"
    current_task: str
    tasks_completed: int
    distance_traveled: float
    
    def to_dict(self):
        return asdict(self)


class RobotSimulator:
    """Simulate robot actions and sensor data"""
    
    def __init__(self):
        self.state = RobotState(
            x=50, y=50, battery=100, 
            status="idle", current_task="",
            tasks_completed=0, distance_traveled=0
        )
        self.sensor_history = []
    
    def simulate_navigation(self, path: List[Tuple[int, int]]) -> Dict:
        """Simulate robot navigation along path"""
        self.state.status = "moving"
        self.state.current_task = "navigating"
        
        total_distance = 0
        battery_drain = 0.5  # % per cell
        
        for i in range(len(path) - 1):
            x1, y1 = path[i]
            x2, y2 = path[i + 1]
            distance = ((x2 - x1) ** 2 + (y2 - y1) ** 2) ** 0.5
            total_distance += distance
            self.state.battery -= battery_drain * distance
        
        self.state.x, self.state.y = path[-1]
        self.state.distance_traveled += total_distance
        
        return {
            "success": self.state.battery > 0,
            "distance_traveled": round(total_distance, 2),
            "battery_remaining": round(self.state.battery, 2),
            "position": (round(self.state.x), round(self.state.y))
        }
    
    def simulate_watering(self, duration_minutes: int) -> Dict:
        """Simulate watering task"""
        self.state.status = "working"
        self.state.current_task = "watering"
        
        battery_drain = duration_minutes * 0.3  # % per minute
        self.state.battery -= battery_drain
        
        success = self.state.battery > 0 and random.random() > 0.1
        
        if success:
            self.state.tasks_completed += 1
        
        return {
            "success": success,
            "task": "watering",
            "duration_minutes": duration_minutes,
            "water_dispensed_liters": duration_minutes * 5 if success else 0,
            "battery_remaining": round(self.state.battery, 2),
            "efficiency": round(95 + random.random() * 5, 1)
        }
    
    def simulate_inspection(self, area_size: int) -> Dict:
        """Simulate field inspection"""
        self.state.status = "working"
        self.state.current_task = "inspection"
        
        battery_drain = 5.0  # % per inspection
        self.state.battery -= battery_drain
        
        success = self.state.battery > 0
        
        if success:
            self.state.tasks_completed += 1
        
        return {
            "success": success,
            "task": "inspection",
            "area_scanned": area_size,
            "anomalies_found": random.randint(0, 3) if success else 0,
            "crop_health_avg": round(60 + random.random() * 35, 1),
            "moisture_reading": round(30 + random.random() * 50, 1),
            "battery_remaining": round(self.state.battery, 2)
        }
    
    def simulate_spraying(self, area_size: int, chemical_type: str) -> Dict:
        """Simulate pesticide/fertilizer spraying"""
        self.state.status = "working"
        self.state.current_task = "spraying"
        
        battery_drain = area_size * 0.02
        chemical_used = area_size * 0.5
        
        self.state.battery -= battery_drain
        
        success = self.state.battery > 0 and random.random() > 0.05
        
        if success:
            self.state.tasks_completed += 1
        
        return {
            "success": success,
            "task": "spraying",
            "chemical_type": chemical_type,
            "area_covered": area_size,
            "chemical_used_liters": chemical_used if success else 0,
            "coverage_percentage": round(90 + random.random() * 8, 1) if success else 0,
            "battery_remaining": round(self.state.battery, 2)
        }
    
    def simulate_sensors(self) -> Dict:
        """Simulate sensor readings"""
        # Add realistic sensor data with some noise
        soil_moisture = max(0, min(100, 40 + random.gauss(0, 10)))
        temperature = max(0, 20 + random.gauss(0, 5))
        humidity = max(0, min(100, 60 + random.gauss(0, 15)))
        light_level = 500 + random.gauss(0, 100)
        
        sensor_data = {
            "timestamp": datetime.now().isoformat(),
            "soil_moisture": round(soil_moisture, 2),
            "temperature": round(temperature, 2),
            "humidity": round(humidity, 2),
            "light_level": round(light_level, 2),
            "battery_level": round(self.state.battery, 2),
            "gps_x": round(self.state.x + random.gauss(0, 0.5), 2),
            "gps_y": round(self.state.y + random.gauss(0, 0.5), 2)
        }
        
        self.sensor_history.append(sensor_data)
        return sensor_data
    
    def charge_battery(self, duration_minutes: int) -> Dict:
        """Simulate battery charging"""
        self.state.status = "charging"
        self.state.current_task = "charging"
        
        charge_rate = 1.5  # % per minute
        charge_amount = min(100 - self.state.battery, duration_minutes * charge_rate)
        self.state.battery += charge_amount
        
        return {
            "success": True,
            "task": "charging",
            "duration_minutes": duration_minutes,
            "charge_gained": round(charge_amount, 2),
            "battery_remaining": round(self.state.battery, 2)
        }
    
    def get_state(self) -> Dict:
        """Get current robot state"""
        return self.state.to_dict()
    
    def reset(self):
        """Reset robot to initial state"""
        self.state = RobotState(
            x=50, y=50, battery=100,
            status="idle", current_task="",
            tasks_completed=0, distance_traveled=0
        )
        self.sensor_history = []
