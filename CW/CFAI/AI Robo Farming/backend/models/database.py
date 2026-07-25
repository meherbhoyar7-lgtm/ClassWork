"""
Database models for farming application
"""
from dataclasses import dataclass, asdict
from datetime import datetime
from typing import List, Optional, Dict
from enum import Enum


class TaskStatus(Enum):
    PENDING = "pending"
    IN_PROGRESS = "in_progress"
    COMPLETED = "completed"
    FAILED = "failed"


@dataclass
class User:
    user_id: str
    username: str
    email: str
    password_hash: str
    farm_name: str
    created_at: str = None
    
    def __post_init__(self):
        if self.created_at is None:
            self.created_at = datetime.now().isoformat()


@dataclass
class Field:
    field_id: str
    user_id: str
    name: str
    latitude: float
    longitude: float
    area_hectares: float
    crop_type: str
    created_at: str = None
    
    def __post_init__(self):
        if self.created_at is None:
            self.created_at = datetime.now().isoformat()


@dataclass
class FarmingTask:
    task_id: str
    field_id: str
    task_type: str  # watering, spraying, inspection, planting, harvesting
    status: TaskStatus
    priority: int
    scheduled_time: Optional[str]
    completed_time: Optional[str]
    location_x: int
    location_y: int
    parameters: Dict
    created_at: str = None
    
    def __post_init__(self):
        if self.created_at is None:
            self.created_at = datetime.now().isoformat()
        if isinstance(self.status, str):
            self.status = TaskStatus[self.status.upper()]


@dataclass
class SensorReading:
    reading_id: str
    field_id: str
    timestamp: str
    soil_moisture: float
    temperature: float
    humidity: float
    light_level: float
    gps_x: float
    gps_y: float
    
    def to_dict(self):
        return asdict(self)


@dataclass
class WeatherForecast:
    forecast_id: str
    field_id: str
    date: str
    condition: str
    temperature: float
    humidity: float
    rainfall_chance: float
    wind_speed: float
    recommendation: str


class Database:
    """In-memory database for demo (would use real DB in production)"""
    
    def __init__(self):
        self.users: Dict[str, User] = {}
        self.fields: Dict[str, Field] = {}
        self.tasks: Dict[str, FarmingTask] = {}
        self.sensor_readings: List[SensorReading] = []
        self.weather_forecasts: List[WeatherForecast] = []
    
    # User operations
    def create_user(self, user: User) -> User:
        self.users[user.user_id] = user
        return user
    
    def get_user(self, user_id: str) -> Optional[User]:
        return self.users.get(user_id)
    
    def get_user_by_username(self, username: str) -> Optional[User]:
        for user in self.users.values():
            if user.username == username:
                return user
        return None
    
    # Field operations
    def create_field(self, field: Field) -> Field:
        self.fields[field.field_id] = field
        return field
    
    def get_field(self, field_id: str) -> Optional[Field]:
        return self.fields.get(field_id)
    
    def get_user_fields(self, user_id: str) -> List[Field]:
        return [f for f in self.fields.values() if f.user_id == user_id]
    
    # Task operations
    def create_task(self, task: FarmingTask) -> FarmingTask:
        self.tasks[task.task_id] = task
        return task
    
    def get_task(self, task_id: str) -> Optional[FarmingTask]:
        return self.tasks.get(task_id)
    
    def get_field_tasks(self, field_id: str) -> List[FarmingTask]:
        return [t for t in self.tasks.values() if t.field_id == field_id]
    
    def update_task_status(self, task_id: str, status: TaskStatus):
        if task_id in self.tasks:
            self.tasks[task_id].status = status
            if status == TaskStatus.COMPLETED:
                self.tasks[task_id].completed_time = datetime.now().isoformat()
    
    # Sensor operations
    def add_sensor_reading(self, reading: SensorReading):
        self.sensor_readings.append(reading)
    
    def get_field_sensor_readings(self, field_id: str, limit: int = 100) -> List[SensorReading]:
        return [r for r in self.sensor_readings if r.field_id == field_id][-limit:]
    
    def get_latest_reading(self, field_id: str) -> Optional[SensorReading]:
        readings = self.get_field_sensor_readings(field_id, limit=1)
        return readings[0] if readings else None
    
    # Weather operations
    def add_weather_forecast(self, forecast: WeatherForecast):
        self.weather_forecasts.append(forecast)
    
    def get_field_weather(self, field_id: str) -> List[WeatherForecast]:
        return [f for f in self.weather_forecasts if f.field_id == field_id]
