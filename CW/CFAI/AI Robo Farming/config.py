# Configuration for AI Robo Farming

# Backend Settings
BACKEND_HOST = "0.0.0.0"
BACKEND_PORT = 5000
DEBUG_MODE = True

# Frontend Settings
FRONTEND_HOST = "localhost"
FRONTEND_PORT = 8000

# Database Settings (for future SQL implementation)
DB_TYPE = "sqlite"  # sqlite, postgresql, mongodb
DB_PATH = "farming.db"

# API Settings
API_TIMEOUT = 30
API_MAX_UPLOAD_SIZE = 10  # MB

# Weather Settings
WEATHER_API_KEY = ""  # Leave empty to use demo mode
WEATHER_UPDATE_INTERVAL = 3600  # seconds

# Robot Settings
ROBOT_BATTERY_CAPACITY = 100  # %
ROBOT_MAX_SPEED = 5  # m/s
ROBOT_CHARGING_RATE = 1.5  # %/min

# Field Settings
FIELD_GRID_WIDTH = 100  # cells
FIELD_GRID_HEIGHT = 100  # cells
FIELD_CELL_SIZE = 1  # meter

# Sensor Settings
SENSOR_UPDATE_RATE = 1000  # milliseconds
SENSOR_NOISE_LEVEL = 0.05  # 0-1

# Image Processing
IMAGE_MAX_WIDTH = 1920
IMAGE_MAX_HEIGHT = 1920
MIN_CROP_COVERAGE = 40  # %

# Logging
LOG_LEVEL = "DEBUG"
LOG_FILE = "farming_robot.log"
