"""
Flask API for AI Farming Robot
"""
from flask import Flask, request, jsonify, session
from flask_cors import CORS
from flask_socketio import SocketIO, emit, join_room, leave_room
import os
import hashlib
import uuid
from datetime import timedelta

# Import services and models
from algorithms.navigation import NavigationAlgorithms, FieldGrid
from algorithms.scheduling import SchedulingCSP, Task, TaskType
from algorithms.probabilistic import ProbabilisticReasoning, WeatherCondition
from services.image_processor import ImageProcessor
from services.weather_service import WeatherService
from services.robot_simulator import RobotSimulator
from models.database import Database, User, Field, FarmingTask, TaskStatus, SensorReading, WeatherForecast

# Initialize Flask app with static folder
import os
from pathlib import Path

# Setup paths for frontend files
backend_dir = Path(__file__).parent
project_dir = backend_dir.parent.parent
frontend_dir = project_dir / 'frontend'

app = Flask(__name__, 
            static_folder=str(frontend_dir),
            static_url_path='',
            template_folder=str(frontend_dir))
app.secret_key = "farming-robot-secret-key-2024"
app.config['SESSION_COOKIE_SAMESITE'] = 'Lax'
app.config['SESSION_COOKIE_SECURE'] = False  # For development
CORS(app)

# Initialize Socket.IO for real-time updates
socketio = SocketIO(app, cors_allowed_origins="*")

# Initialize services
db = Database()
weather_service = WeatherService()
robot_simulator = RobotSimulator()
probabilistic_reasoning = ProbabilisticReasoning()

# Demo data setup
def setup_demo_data():
    """Setup demo users and fields"""
    user = User(
        user_id=str(uuid.uuid4()),
        username="farmer",
        email="farmer@example.com",
        password_hash=hashlib.sha256("password123".encode()).hexdigest(),
        farm_name="Green Valley Farm"
    )
    db.create_user(user)
    
    field = Field(
        field_id=str(uuid.uuid4()),
        user_id=user.user_id,
        name="North Field",
        latitude=37.7749,
        longitude=-122.4194,
        area_hectares=5.0,
        crop_type="wheat"
    )
    db.create_field(field)


# ==================== Authentication Endpoints ====================

@app.route('/api/auth/register', methods=['POST'])
def register():
    """Register new user"""
    try:
        data = request.json
        
        if db.get_user_by_username(data['username']):
            return jsonify({'error': 'Username already exists'}), 400
        
        user_id = str(uuid.uuid4())
        password_hash = hashlib.sha256(data['password'].encode()).hexdigest()
        
        user = User(
            user_id=user_id,
            username=data['username'],
            email=data['email'],
            password_hash=password_hash,
            farm_name=data.get('farm_name', 'My Farm')
        )
        
        db.create_user(user)
        session['user_id'] = user_id
        
        return jsonify({
            'success': True,
            'user_id': user_id,
            'username': data['username']
        }), 201
    
    except Exception as e:
        return jsonify({'error': str(e)}), 500


@app.route('/api/auth/login', methods=['POST'])
def login():
    """Login user"""
    try:
        data = request.json
        user = db.get_user_by_username(data['username'])
        
        if not user:
            return jsonify({'error': 'Invalid credentials'}), 401
        
        password_hash = hashlib.sha256(data['password'].encode()).hexdigest()
        if user.password_hash != password_hash:
            return jsonify({'error': 'Invalid credentials'}), 401
        
        session['user_id'] = user.user_id
        
        return jsonify({
            'success': True,
            'user_id': user.user_id,
            'username': user.username,
            'farm_name': user.farm_name
        }), 200
    
    except Exception as e:
        return jsonify({'error': str(e)}), 500


@app.route('/api/auth/logout', methods=['POST'])
def logout():
    """Logout user"""
    session.clear()
    return jsonify({'success': True}), 200


# ==================== Field Endpoints ====================

@app.route('/api/fields', methods=['GET'])
def get_fields():
    """Get all fields for user"""
    try:
        user_id = session.get('user_id')
        if not user_id:
            return jsonify({'error': 'Unauthorized'}), 401
        
        fields = db.get_user_fields(user_id)
        return jsonify({
            'fields': [asdict(f) for f in fields]
        }), 200
    except Exception as e:
        return jsonify({'error': str(e)}), 500


@app.route('/api/fields', methods=['POST'])
def create_field():
    """Create new field"""
    try:
        user_id = session.get('user_id')
        if not user_id:
            return jsonify({'error': 'Unauthorized'}), 401
        
        data = request.json
        field = Field(
            field_id=str(uuid.uuid4()),
            user_id=user_id,
            name=data['name'],
            latitude=data['latitude'],
            longitude=data['longitude'],
            area_hectares=data['area_hectares'],
            crop_type=data['crop_type']
        )
        
        db.create_field(field)
        
        return jsonify({
            'success': True,
            'field': asdict(field)
        }), 201
    except Exception as e:
        return jsonify({'error': str(e)}), 500


# ==================== Image Analysis Endpoints ====================

@app.route('/api/analyze/image', methods=['POST'])
def analyze_image():
    """Analyze field image for crop health"""
    try:
        if 'image' not in request.files:
            return jsonify({'error': 'No image provided'}), 400
        
        image_file = request.files['image']
        image_bytes = image_file.read()
        
        # Analyze crop health
        health_analysis = ImageProcessor.analyze_crop_health(image_bytes)
        
        # Detect obstacles
        obstacles = ImageProcessor.detect_obstacles(image_bytes)
        
        # Get field coordinates
        coordinates = ImageProcessor.get_field_coordinates(image_bytes)
        
        return jsonify({
            'health': health_analysis,
            'obstacles': obstacles,
            'coordinates': coordinates
        }), 200
    
    except Exception as e:
        return jsonify({'error': str(e)}), 500


# ==================== Weather Endpoints ====================

@app.route('/api/weather/current/<field_id>', methods=['GET'])
def get_weather(field_id):
    """Get current weather for field"""
    try:
        field = db.get_field(field_id)
        if not field:
            return jsonify({'error': 'Field not found'}), 404
        
        weather = weather_service.get_current_weather(field.latitude, field.longitude)
        
        return jsonify(weather), 200
    except Exception as e:
        return jsonify({'error': str(e)}), 500


@app.route('/api/weather/forecast/<field_id>', methods=['GET'])
def get_forecast(field_id):
    """Get weather forecast for field"""
    try:
        field = db.get_field(field_id)
        if not field:
            return jsonify({'error': 'Field not found'}), 404
        
        days = request.args.get('days', 7, type=int)
        forecast = weather_service.get_weather_forecast(field.latitude, field.longitude, days)
        
        return jsonify({'forecast': forecast}), 200
    except Exception as e:
        return jsonify({'error': str(e)}), 500


@app.route('/api/weather/irrigation/<field_id>', methods=['GET'])
def get_irrigation_schedule(field_id):
    """Get irrigation recommendations"""
    try:
        field = db.get_field(field_id)
        if not field:
            return jsonify({'error': 'Field not found'}), 404
        
        # Get current weather
        weather = weather_service.get_current_weather(field.latitude, field.longitude)
        
        # Get latest sensor reading
        sensor = db.get_latest_reading(field_id)
        soil_moisture = sensor.soil_moisture / 100 if sensor else 0.5
        
        # Calculate irrigation
        irrigation = weather_service.calculate_irrigation_schedule(weather, soil_moisture)
        
        return jsonify(irrigation), 200
    except Exception as e:
        return jsonify({'error': str(e)}), 500


# ==================== Navigation Endpoints ====================

@app.route('/api/navigation/path', methods=['POST'])
def calculate_path():
    """Calculate navigation path using various algorithms"""
    try:
        data = request.json
        start = (int(data['start_x']), int(data['start_y']))
        goal = (int(data['goal_x']), int(data['goal_y']))
        obstacles = set(data.get('obstacles', []))
        algorithm = data.get('algorithm', 'a_star')
        
        # Create grid
        grid = FieldGrid(width=100, height=100, obstacles=obstacles)
        
        # Select algorithm
        if algorithm == 'bfs':
            path = NavigationAlgorithms.bfs(grid, start, goal)
        elif algorithm == 'dfs':
            path = NavigationAlgorithms.dfs(grid, start, goal)
        elif algorithm == 'ucs':
            path = NavigationAlgorithms.uniform_cost_search(grid, start, goal)
        elif algorithm == 'greedy':
            path = NavigationAlgorithms.greedy_best_first(grid, start, goal)
        else:  # a_star
            path = NavigationAlgorithms.a_star(grid, start, goal)
        
        return jsonify({
            'algorithm': algorithm,
            'path': path,
            'length': len(path),
            'found': len(path) > 0
        }), 200
    except Exception as e:
        return jsonify({'error': str(e)}), 500


# ==================== Task Management Endpoints ====================

@app.route('/api/tasks/<field_id>', methods=['GET'])
def get_tasks(field_id):
    """Get tasks for field"""
    try:
        tasks = db.get_field_tasks(field_id)
        return jsonify({
            'tasks': [asdict(t) if not isinstance(t.status, TaskStatus) else {**asdict(t), 'status': t.status.value} for t in tasks]
        }), 200
    except Exception as e:
        return jsonify({'error': str(e)}), 500


@app.route('/api/tasks', methods=['POST'])
def create_task():
    """Create new farming task"""
    try:
        data = request.json
        task = FarmingTask(
            task_id=str(uuid.uuid4()),
            field_id=data['field_id'],
            task_type=data['task_type'],
            status=TaskStatus.PENDING,
            priority=data.get('priority', 5),
            scheduled_time=None,
            completed_time=None,
            location_x=int(data['location_x']),
            location_y=int(data['location_y']),
            parameters=data.get('parameters', {})
        )
        
        db.create_task(task)
        
        return jsonify({
            'success': True,
            'task': {**asdict(task), 'status': task.status.value}
        }), 201
    except Exception as e:
        return jsonify({'error': str(e)}), 500


@app.route('/api/tasks/<task_id>/status', methods=['PUT'])
def update_task_status(task_id):
    """Update task status"""
    try:
        data = request.json
        status = TaskStatus[data['status'].upper()]
        db.update_task_status(task_id, status)
        
        task = db.get_task(task_id)
        
        return jsonify({
            'success': True,
            'task': {**asdict(task), 'status': task.status.value}
        }), 200
    except Exception as e:
        return jsonify({'error': str(e)}), 500


# ==================== Robot Simulation Endpoints ====================

@app.route('/api/robot/state', methods=['GET'])
def get_robot_state():
    """Get current robot state"""
    try:
        return jsonify(robot_simulator.get_state()), 200
    except Exception as e:
        return jsonify({'error': str(e)}), 500


@app.route('/api/robot/action/watering', methods=['POST'])
def robot_water():
    """Execute watering action"""
    try:
        data = request.json
        duration = data.get('duration_minutes', 10)
        result = robot_simulator.simulate_watering(duration)
        
        # Emit real-time update
        socketio.emit('robot_action', {
            'action': 'watering',
            'result': result,
            'state': robot_simulator.get_state()
        }, broadcast=True)
        
        return jsonify(result), 200
    except Exception as e:
        return jsonify({'error': str(e)}), 500


@app.route('/api/robot/action/inspection', methods=['POST'])
def robot_inspect():
    """Execute inspection action"""
    try:
        data = request.json
        area = data.get('area_size', 100)
        result = robot_simulator.simulate_inspection(area)
        
        socketio.emit('robot_action', {
            'action': 'inspection',
            'result': result,
            'state': robot_simulator.get_state()
        }, broadcast=True)
        
        return jsonify(result), 200
    except Exception as e:
        return jsonify({'error': str(e)}), 500


@app.route('/api/robot/action/spray', methods=['POST'])
def robot_spray():
    """Execute spraying action"""
    try:
        data = request.json
        area = data.get('area_size', 100)
        chemical = data.get('chemical_type', 'fertilizer')
        result = robot_simulator.simulate_spraying(area, chemical)
        
        socketio.emit('robot_action', {
            'action': 'spraying',
            'result': result,
            'state': robot_simulator.get_state()
        }, broadcast=True)
        
        return jsonify(result), 200
    except Exception as e:
        return jsonify({'error': str(e)}), 500


@app.route('/api/robot/sensors', methods=['GET'])
def get_sensors():
    """Get current sensor readings"""
    try:
        sensors = robot_simulator.simulate_sensors()
        return jsonify(sensors), 200
    except Exception as e:
        return jsonify({'error': str(e)}), 500


@app.route('/api/robot/charge', methods=['POST'])
def robot_charge():
    """Charge robot battery"""
    try:
        data = request.json
        duration = data.get('duration_minutes', 30)
        result = robot_simulator.charge_battery(duration)
        
        socketio.emit('robot_action', {
            'action': 'charging',
            'result': result,
            'state': robot_simulator.get_state()
        }, broadcast=True)
        
        return jsonify(result), 200
    except Exception as e:
        return jsonify({'error': str(e)}), 500


# ==================== Probabilistic Reasoning Endpoints ====================

@app.route('/api/decisions/farming', methods=['POST'])
def get_farming_decisions():
    """Get AI farming decisions based on sensor data"""
    try:
        data = request.json
        sensor_data = data.get('sensor_data', {})
        weather_data = data.get('weather_data', {})
        
        decisions = probabilistic_reasoning.make_decision(sensor_data, weather_data)
        
        return jsonify({
            'decisions': decisions,
            'timestamp': datetime.now().isoformat()
        }), 200
    except Exception as e:
        return jsonify({'error': str(e)}), 500


# ==================== WebSocket Events ====================

@socketio.on('connect')
def handle_connect():
    """Handle client connection"""
    emit('connection', {'data': 'Connected to farming robot server'})


@socketio.on('disconnect')
def handle_disconnect():
    """Handle client disconnection"""
    pass


@socketio.on('join_field')
def on_join_field(data):
    """Join field monitoring room"""
    field_id = data['field_id']
    join_room(field_id)
    emit('message', {'data': f'Joined monitoring for field {field_id}'})


@socketio.on('sensor_update')
def handle_sensor_update(data):
    """Broadcast sensor update to field room"""
    field_id = data['field_id']
    emit('sensor_data', data['sensor_data'], room=field_id)


# ==================== Utility ====================

def asdict(obj):
    """Convert dataclass to dict"""
    from dataclasses import asdict as _asdict
    d = _asdict(obj)
    # Convert enums to strings
    for key, value in d.items():
        if isinstance(value, Enum):
            d[key] = value.value
    return d


# ==================== Frontend Routes ====================

# Serve index.html for root path
@app.route('/')
def serve_index():
    """Serve index.html"""
    from flask import send_file
    return send_file('index.html')

# Serve static files (CSS, JS)
@app.route('/<path:filename>')
def serve_static(filename):
    """Serve static files"""
    from flask import send_file
    try:
        return send_file(filename)
    except:
        return send_file('index.html')


# Health check
@app.route('/api/health', methods=['GET'])
def health():
    """Health check endpoint"""
    return jsonify({'status': 'healthy', 'version': '1.0.0'}), 200


if __name__ == '__main__':
    # Setup demo data
    setup_demo_data()
    
    # Run with socket.io
    socketio.run(app, host='0.0.0.0', port=5000, debug=True)
