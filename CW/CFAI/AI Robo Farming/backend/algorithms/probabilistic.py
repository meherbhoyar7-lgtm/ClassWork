"""
Probabilistic reasoning for decision-making under uncertainty
"""
import math
from typing import Dict, List, Tuple, Optional
from enum import Enum
import random


class WeatherCondition(Enum):
    """Weather states for probabilistic reasoning"""
    SUNNY = "sunny"
    RAINY = "rainy"
    CLOUDY = "cloudy"
    STORMY = "stormy"


class SoilState(Enum):
    """Soil moisture states"""
    DRY = "dry"
    MOIST = "moist"
    WET = "wet"


class BayesianNetwork:
    """Simple Bayesian Network for farming decisions"""
    
    def __init__(self):
        # Prior probabilities
        self.weather_prior = {
            WeatherCondition.SUNNY: 0.5,
            WeatherCondition.CLOUDY: 0.3,
            WeatherCondition.RAINY: 0.15,
            WeatherCondition.STORMY: 0.05
        }
        
        # Likelihood: P(soil_moisture | watered)
        self.soil_likelihood_watered = {
            SoilState.DRY: 0.1,
            SoilState.MOIST: 0.8,
            SoilState.WET: 0.1
        }
        
        # Likelihood: P(soil_moisture | not_watered)
        self.soil_likelihood_not_watered = {
            SoilState.DRY: 0.7,
            SoilState.MOIST: 0.2,
            SoilState.WET: 0.1
        }
    
    def predict_weather_impact(self, weather: WeatherCondition, time_hours: int) -> Dict[str, float]:
        """Predict impact of weather on farming operations"""
        impacts = {
            "watering_needed": 0.0,
            "spraying_advisable": 0.0,
            "inspection_safe": 1.0,
            "crop_health": 1.0
        }
        
        if weather == WeatherCondition.SUNNY:
            impacts["watering_needed"] = 0.8 + (0.01 * time_hours)  # Increases with time
            impacts["spraying_advisable"] = 0.9
            impacts["inspection_safe"] = 1.0
            impacts["crop_health"] = 1.0
        
        elif weather == WeatherCondition.CLOUDY:
            impacts["watering_needed"] = 0.3
            impacts["spraying_advisable"] = 0.7
            impacts["inspection_safe"] = 1.0
            impacts["crop_health"] = 0.95
        
        elif weather == WeatherCondition.RAINY:
            impacts["watering_needed"] = 0.0
            impacts["spraying_advisable"] = 0.2
            impacts["inspection_safe"] = 0.6
            impacts["crop_health"] = 0.9
        
        elif weather == WeatherCondition.STORMY:
            impacts["watering_needed"] = 0.0
            impacts["spraying_advisable"] = 0.0
            impacts["inspection_safe"] = 0.2
            impacts["crop_health"] = 0.6
        
        return impacts
    
    def decision_watering_needed(self, soil_moisture: float, weather: WeatherCondition, 
                                  crop_health: float) -> Tuple[bool, float]:
        """Decide if watering is needed using probabilistic reasoning"""
        # P(watering_needed | evidence)
        
        # Base probability depends on soil moisture
        p_water = soil_moisture  # soil_moisture is in [0, 1]
        
        # Weather impact
        weather_impact = self.predict_weather_impact(weather, 0)
        p_water = p_water * 0.5 + weather_impact["watering_needed"] * 0.5
        
        # Crop health factor
        p_water = p_water * crop_health
        
        # Threshold decision
        decision = p_water > 0.4
        confidence = min(1.0, abs(p_water - 0.4) / 0.6)  # Confidence in decision
        
        return decision, confidence
    
    def decision_spraying_safe(self, weather: WeatherCondition, crop_health: float,
                               pest_probability: float) -> Tuple[bool, float]:
        """Decide if pesticide spraying is safe and needed"""
        weather_impact = self.predict_weather_impact(weather, 0)
        
        # Probability spraying is safe
        p_safe = weather_impact["spraying_advisable"] * 0.7 + crop_health * 0.3
        
        # Probability spraying is needed
        p_needed = pest_probability
        
        # Combined decision
        p_decision = p_safe * p_needed
        
        decision = p_decision > 0.3 and weather != WeatherCondition.STORMY
        confidence = min(1.0, p_decision)
        
        return decision, confidence
    
    def estimate_soil_moisture(self, last_moisture: float, days_since_watering: int,
                               weather_forecast: List[WeatherCondition]) -> float:
        """Estimate soil moisture based on recent history and forecast"""
        # Base moisture reduction (evaporation)
        moisture = last_moisture
        
        # Account for days since watering
        daily_evaporation = 0.05
        moisture -= daily_evaporation * days_since_watering
        
        # Account for forecast
        for i, weather in enumerate(weather_forecast[:3]):  # Next 3 days
            if weather == WeatherCondition.RAINY:
                moisture += 0.15 * (1 - i * 0.2)  # Rain decreases impact over time
            elif weather == WeatherCondition.SUNNY:
                moisture -= 0.08 * (1 + i * 0.1)  # More evaporation
        
        return max(0.0, min(1.0, moisture))


class MonteCarlo:
    """Monte Carlo methods for decision analysis"""
    
    @staticmethod
    def simulate_robot_success_rate(task_type: str, weather: WeatherCondition, 
                                   iterations: int = 1000) -> Tuple[float, float]:
        """Simulate success rate of robot completing task given weather"""
        successes = 0
        completion_times = []
        
        for _ in range(iterations):
            # Simulate with random variations
            success = MonteCarlo._simulate_single_task(task_type, weather)
            if success:
                successes += 1
                completion_times.append(random.uniform(30, 120))  # 30-120 min
        
        success_rate = successes / iterations
        avg_time = sum(completion_times) / len(completion_times) if completion_times else 0
        
        return success_rate, avg_time
    
    @staticmethod
    def _simulate_single_task(task_type: str, weather: WeatherCondition) -> bool:
        """Simulate single task execution"""
        base_success = {
            "watering": 0.95,
            "spraying": 0.85,
            "inspection": 0.90,
            "planting": 0.80,
            "harvesting": 0.75
        }.get(task_type, 0.8)
        
        weather_modifier = {
            WeatherCondition.SUNNY: 1.0,
            WeatherCondition.CLOUDY: 0.95,
            WeatherCondition.RAINY: 0.70,
            WeatherCondition.STORMY: 0.30
        }.get(weather, 0.8)
        
        success_prob = base_success * weather_modifier
        return random.random() < success_prob


class ProbabilisticReasoning:
    """Main class for probabilistic decision making"""
    
    def __init__(self):
        self.bayesian = BayesianNetwork()
    
    def make_decision(self, sensor_data: Dict, weather_data: Dict) -> Dict:
        """Make farming decisions based on sensor and weather data"""
        soil_moisture = sensor_data.get("soil_moisture", 0.5)
        crop_health = sensor_data.get("crop_health", 0.8)
        pest_probability = sensor_data.get("pest_probability", 0.1)
        
        weather = WeatherCondition[weather_data.get("condition", "SUNNY").upper()]
        
        decisions = {}
        
        # Watering decision
        water_decision, water_confidence = self.bayesian.decision_watering_needed(
            soil_moisture, weather, crop_health
        )
        decisions["water"] = {
            "action": "start_watering" if water_decision else "skip_watering",
            "confidence": water_confidence
        }
        
        # Spraying decision
        spray_decision, spray_confidence = self.bayesian.decision_spraying_safe(
            weather, crop_health, pest_probability
        )
        decisions["spray"] = {
            "action": "spray_pesticide" if spray_decision else "skip_spraying",
            "confidence": spray_confidence
        }
        
        # Inspection decision
        weather_impact = self.bayesian.predict_weather_impact(weather, 0)
        inspect_decision = weather_impact["inspection_safe"] > 0.5
        decisions["inspect"] = {
            "action": "perform_inspection" if inspect_decision else "postpone_inspection",
            "confidence": weather_impact["inspection_safe"]
        }
        
        return decisions
