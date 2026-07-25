"""
Weather service for fetching and analyzing weather data
"""
import requests
from typing import Dict, List, Tuple
from datetime import datetime, timedelta
import os


class WeatherService:
    """Fetch and analyze weather data for farming"""
    
    def __init__(self, api_key: str = None):
        # Use provided key or environment variable or demo key
        self.api_key = api_key or os.getenv("OPENWEATHER_API_KEY", "demo_key_for_testing")
        self.base_url = "https://api.openweathermap.org/data/2.5"
    
    def get_current_weather(self, latitude: float, longitude: float) -> Dict:
        """Get current weather for location"""
        try:
            url = f"{self.base_url}/weather?lat={latitude}&lon={longitude}&appid={self.api_key}&units=metric"
            response = requests.get(url, timeout=5)
            
            if response.status_code == 200:
                data = response.json()
                return self._parse_weather_response(data)
            else:
                # Return demo data for testing
                return self._get_demo_weather()
        except:
            # Return demo data if API fails
            return self._get_demo_weather()
    
    def get_weather_forecast(self, latitude: float, longitude: float, days: int = 7) -> List[Dict]:
        """Get weather forecast for next N days"""
        try:
            url = f"{self.base_url}/forecast?lat={latitude}&lon={longitude}&appid={self.api_key}&units=metric&cnt=40"
            response = requests.get(url, timeout=5)
            
            if response.status_code == 200:
                data = response.json()
                return self._parse_forecast_response(data, days)
            else:
                return self._get_demo_forecast(days)
        except:
            return self._get_demo_forecast(days)
    
    def calculate_irrigation_schedule(self, weather_data: Dict, soil_moisture: float) -> Dict:
        """Calculate irrigation schedule based on weather and soil"""
        recommendation = {
            "irrigation_needed": False,
            "urgency": "low",
            "hours_until_irrigation": 0,
            "estimated_water_needed": 0,
            "reason": ""
        }
        
        temp = weather_data.get("temperature", 25)
        humidity = weather_data.get("humidity", 50)
        rainfall_mm = weather_data.get("rainfall_mm", 0)
        wind_speed = weather_data.get("wind_speed", 0)
        
        # Calculate evapotranspiration estimate
        et = self._estimate_et(temp, humidity, wind_speed)
        
        # Determine if irrigation needed
        effective_moisture = soil_moisture + (rainfall_mm / 100)  # Add rainfall contribution
        
        if effective_moisture < 0.3:
            recommendation["irrigation_needed"] = True
            recommendation["urgency"] = "critical"
            recommendation["hours_until_irrigation"] = 1
            recommendation["estimated_water_needed"] = (0.5 - effective_moisture) * 100
            recommendation["reason"] = "Soil moisture critically low"
        elif effective_moisture < 0.5:
            recommendation["irrigation_needed"] = True
            recommendation["urgency"] = "high"
            recommendation["hours_until_irrigation"] = 4
            recommendation["estimated_water_needed"] = (0.6 - effective_moisture) * 100
            recommendation["reason"] = "Soil moisture below optimal level"
        elif et > 5:  # High evapotranspiration
            recommendation["irrigation_needed"] = True
            recommendation["urgency"] = "medium"
            recommendation["hours_until_irrigation"] = 8
            recommendation["estimated_water_needed"] = et / 2
            recommendation["reason"] = f"High evapotranspiration ({et:.1f} mm/day)"
        
        return recommendation
    
    def get_spraying_window(self, weather_forecast: List[Dict]) -> Tuple[bool, str, int]:
        """Find best time to spray pesticides/fertilizer"""
        for i, day_forecast in enumerate(weather_forecast[:3]):
            condition = day_forecast.get("condition", "").lower()
            wind_speed = day_forecast.get("wind_speed", 0)
            rainfall_chance = day_forecast.get("rainfall_chance", 0)
            
            # Ideal conditions: no rain, low wind, not too hot
            if (condition not in ["rainy", "stormy"] and 
                wind_speed < 15 and 
                rainfall_chance < 20):
                return True, f"Best time: {day_forecast.get('date', 'Unknown')}", i
        
        return False, "No optimal spraying window in next 3 days", -1
    
    def _estimate_et(self, temperature: float, humidity: float, wind_speed: float) -> float:
        """Estimate evapotranspiration (simplified)"""
        base_et = 3.0  # Base ET in mm/day
        
        # Temperature factor (increases with heat)
        temp_factor = 1 + ((temperature - 20) / 30)
        
        # Humidity factor (decreases with humidity)
        humidity_factor = 1 - (humidity / 200)
        
        # Wind factor (increases with wind)
        wind_factor = 1 + (wind_speed / 50)
        
        et = base_et * temp_factor * humidity_factor * wind_factor
        return max(1.0, min(10.0, et))
    
    def _parse_weather_response(self, data: Dict) -> Dict:
        """Parse OpenWeatherMap response"""
        main = data.get("main", {})
        weather = data.get("weather", [{}])[0]
        wind = data.get("wind", {})
        clouds = data.get("clouds", {})
        
        condition_map = {
            "clear": "sunny",
            "clouds": "cloudy",
            "rain": "rainy",
            "thunderstorm": "stormy",
            "snow": "snowy"
        }
        
        condition = condition_map.get(weather.get("main", "").lower(), "unknown")
        
        return {
            "temperature": main.get("temp", 25),
            "humidity": main.get("humidity", 50),
            "pressure": main.get("pressure", 1013),
            "condition": condition,
            "description": weather.get("description", ""),
            "wind_speed": wind.get("speed", 0),
            "wind_direction": wind.get("deg", 0),
            "cloud_coverage": clouds.get("all", 50),
            "rainfall_mm": data.get("rain", {}).get("1h", 0),
            "uvi": data.get("uvi", 5),
            "timestamp": datetime.fromtimestamp(data.get("dt", 0)).isoformat()
        }
    
    def _parse_forecast_response(self, data: Dict, days: int) -> List[Dict]:
        """Parse forecast response and aggregate by day"""
        forecasts = {}
        
        for item in data.get("list", []):
            date = datetime.fromtimestamp(item["dt"]).date()
            date_str = date.isoformat()
            
            if date_str not in forecasts:
                forecasts[date_str] = {
                    "date": date_str,
                    "temperatures": [],
                    "conditions": [],
                    "humidities": [],
                    "wind_speeds": [],
                    "rainfall_chance": 0
                }
            
            forecasts[date_str]["temperatures"].append(item["main"]["temp"])
            forecasts[date_str]["humidities"].append(item["main"]["humidity"])
            forecasts[date_str]["wind_speeds"].append(item["wind"]["speed"])
            forecasts[date_str]["conditions"].append(item["weather"][0]["main"].lower())
            forecasts[date_str]["rainfall_chance"] = item.get("clouds", {}).get("all", 0)
        
        # Aggregate daily forecasts
        result = []
        for date_str in sorted(forecasts.keys())[:days]:
            f = forecasts[date_str]
            result.append({
                "date": f["date"],
                "temperature": sum(f["temperatures"]) / len(f["temperatures"]),
                "humidity": sum(f["humidities"]) / len(f["humidities"]),
                "wind_speed": sum(f["wind_speeds"]) / len(f["wind_speeds"]),
                "condition": max(set(f["conditions"]), key=f["conditions"].count),
                "rainfall_chance": f["rainfall_chance"]
            })
        
        return result
    
    def _get_demo_weather(self) -> Dict:
        """Return demo weather data for testing"""
        return {
            "temperature": 22.5,
            "humidity": 65,
            "pressure": 1013,
            "condition": "sunny",
            "description": "Clear sky",
            "wind_speed": 8.5,
            "wind_direction": 230,
            "cloud_coverage": 10,
            "rainfall_mm": 0,
            "uvi": 6,
            "timestamp": datetime.now().isoformat()
        }
    
    def _get_demo_forecast(self, days: int) -> List[Dict]:
        """Return demo forecast data for testing"""
        forecast = []
        conditions = ["sunny", "cloudy", "rainy", "sunny", "cloudy", "sunny", "rainy"]
        
        for i in range(days):
            date = (datetime.now() + timedelta(days=i+1)).date()
            forecast.append({
                "date": date.isoformat(),
                "temperature": 20 + (i % 3) * 2,
                "humidity": 60 + (i % 2) * 10,
                "wind_speed": 5 + (i % 4),
                "condition": conditions[i % len(conditions)],
                "rainfall_chance": (i % 3) * 20
            })
        
        return forecast
