# API Documentation - AI Robo Farming

## Base URL
```
http://localhost:5000/api
```

## Authentication

Currently using session-based authentication. Include `credentials: 'include'` in fetch requests.

## Response Format

All responses are JSON:
```json
{
  "success": true,
  "data": {},
  "error": null
}
```

---

## Endpoints

### 🔐 Authentication

#### Register User
```
POST /auth/register
Content-Type: application/json

{
  "username": "farmer",
  "email": "farmer@example.com",
  "password": "password123",
  "farm_name": "Green Valley Farm"
}

Response: 201 Created
{
  "success": true,
  "user_id": "uuid",
  "username": "farmer"
}
```

#### Login User
```
POST /auth/login
Content-Type: application/json

{
  "username": "farmer",
  "password": "password123"
}

Response: 200 OK
{
  "success": true,
  "user_id": "uuid",
  "username": "farmer",
  "farm_name": "Green Valley Farm"
}
```

#### Logout User
```
POST /auth/logout

Response: 200 OK
{
  "success": true
}
```

---

### 🗺️ Fields

#### Get All Fields
```
GET /fields

Response: 200 OK
{
  "fields": [
    {
      "field_id": "uuid",
      "user_id": "uuid",
      "name": "North Field",
      "latitude": 37.7749,
      "longitude": -122.4194,
      "area_hectares": 5.0,
      "crop_type": "wheat",
      "created_at": "2024-05-01T10:00:00"
    }
  ]
}
```

#### Create Field
```
POST /fields
Content-Type: application/json

{
  "name": "North Field",
  "latitude": 37.7749,
  "longitude": -122.4194,
  "area_hectares": 5.0,
  "crop_type": "wheat"
}

Response: 201 Created
{
  "success": true,
  "field": { /* field object */ }
}
```

---

### 🤖 Navigation

#### Calculate Path
```
POST /navigation/path
Content-Type: application/json

{
  "start_x": 20,
  "start_y": 20,
  "goal_x": 80,
  "goal_y": 80,
  "algorithm": "a_star",
  "obstacles": [[50, 50], [51, 50], [50, 51]]
}

Response: 200 OK
{
  "algorithm": "a_star",
  "path": [[20, 20], [21, 21], ..., [80, 80]],
  "length": 85,
  "found": true
}
```

**Supported Algorithms:**
- `a_star` - Optimal with heuristic (recommended)
- `bfs` - Breadth-first search
- `dfs` - Depth-first search
- `ucs` - Uniform cost search
- `greedy` - Greedy best-first

---

### ✓ Tasks

#### Get Field Tasks
```
GET /tasks/<field_id>

Response: 200 OK
{
  "tasks": [
    {
      "task_id": "uuid",
      "field_id": "uuid",
      "task_type": "watering",
      "status": "pending",
      "priority": 8,
      "scheduled_time": null,
      "location_x": 50,
      "location_y": 50,
      "parameters": {},
      "created_at": "2024-05-01T10:00:00"
    }
  ]
}
```

#### Create Task
```
POST /tasks
Content-Type: application/json

{
  "field_id": "uuid",
  "task_type": "watering",
  "priority": 8,
  "location_x": 50,
  "location_y": 50,
  "parameters": {
    "duration_minutes": 20,
    "water_volume": 100
  }
}

Response: 201 Created
{
  "success": true,
  "task": { /* task object */ }
}
```

**Task Types:**
- `watering`
- `spraying`
- `inspection`
- `planting`
- `harvesting`

#### Update Task Status
```
PUT /tasks/<task_id>/status
Content-Type: application/json

{
  "status": "completed"
}

Response: 200 OK
{
  "success": true,
  "task": { /* updated task */ }
}
```

**Status Values:**
- `pending`
- `in_progress`
- `completed`
- `failed`

---

### ☁️ Weather

#### Get Current Weather
```
GET /weather/current/<field_id>

Response: 200 OK
{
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
  "timestamp": "2024-05-01T10:00:00"
}
```

#### Get Weather Forecast
```
GET /weather/forecast/<field_id>?days=7

Response: 200 OK
{
  "forecast": [
    {
      "date": "2024-05-02",
      "temperature": 23.5,
      "humidity": 60,
      "wind_speed": 7.2,
      "condition": "sunny",
      "rainfall_chance": 10
    }
  ]
}
```

#### Get Irrigation Recommendations
```
GET /weather/irrigation/<field_id>

Response: 200 OK
{
  "irrigation_needed": true,
  "urgency": "high",
  "hours_until_irrigation": 4,
  "estimated_water_needed": 25.5,
  "reason": "Soil moisture below optimal level"
}
```

---

### 📷 Image Analysis

#### Analyze Field Image
```
POST /analyze/image
Content-Type: multipart/form-data

[Binary image file]

Response: 200 OK
{
  "health": {
    "health_score": 78.5,
    "green_coverage": 85.2,
    "brown_coverage": 5.1,
    "anomalies_detected": 2,
    "analysis": "Healthy crop",
    "recommendations": [
      "Continue normal care routine",
      "Maintain current watering schedule"
    ]
  },
  "obstacles": {
    "obstacles_count": 1,
    "obstacles": [
      {
        "location": [100, 150],
        "size": [50, 30],
        "area": 1500
      }
    ],
    "clearance_percentage": 95
  },
  "coordinates": {
    "latitude": 37.7749,
    "longitude": -122.4194,
    "altitude": 10.0,
    "field_area_hectares": 5.0
  }
}
```

---

### 🤖 Robot Control

#### Get Robot State
```
GET /robot/state

Response: 200 OK
{
  "x": 50.0,
  "y": 50.0,
  "battery": 85.5,
  "status": "idle",
  "current_task": "",
  "tasks_completed": 12,
  "distance_traveled": 4.5
}
```

#### Get Sensor Readings
```
GET /robot/sensors

Response: 200 OK
{
  "timestamp": "2024-05-01T10:00:00",
  "soil_moisture": 45.2,
  "temperature": 22.5,
  "humidity": 65.0,
  "light_level": 850.0,
  "battery_level": 85.5,
  "gps_x": 50.2,
  "gps_y": 50.3
}
```

#### Execute Watering
```
POST /robot/action/watering
Content-Type: application/json

{
  "duration_minutes": 10
}

Response: 200 OK
{
  "success": true,
  "task": "watering",
  "duration_minutes": 10,
  "water_dispensed_liters": 50.0,
  "battery_remaining": 82.5,
  "efficiency": 97.3
}
```

#### Execute Inspection
```
POST /robot/action/inspection
Content-Type: application/json

{
  "area_size": 100
}

Response: 200 OK
{
  "success": true,
  "task": "inspection",
  "area_scanned": 100,
  "anomalies_found": 2,
  "crop_health_avg": 78.5,
  "moisture_reading": 45.2,
  "battery_remaining": 80.0
}
```

#### Execute Spraying
```
POST /robot/action/spray
Content-Type: application/json

{
  "area_size": 100,
  "chemical_type": "fertilizer"
}

Response: 200 OK
{
  "success": true,
  "task": "spraying",
  "chemical_type": "fertilizer",
  "area_covered": 100,
  "chemical_used_liters": 50.0,
  "coverage_percentage": 96.8,
  "battery_remaining": 75.0
}
```

#### Charge Battery
```
POST /robot/charge
Content-Type: application/json

{
  "duration_minutes": 30
}

Response: 200 OK
{
  "success": true,
  "task": "charging",
  "duration_minutes": 30,
  "charge_gained": 45.0,
  "battery_remaining": 100.0
}
```

---

### 🤖💡 AI Decisions

#### Get Farming Decisions
```
POST /decisions/farming
Content-Type: application/json

{
  "sensor_data": {
    "soil_moisture": 0.45,
    "temperature": 22.5,
    "crop_health": 0.75,
    "pest_probability": 0.1
  },
  "weather_data": {
    "condition": "SUNNY"
  }
}

Response: 200 OK
{
  "decisions": {
    "water": {
      "action": "start_watering",
      "confidence": 0.75
    },
    "spray": {
      "action": "spray_pesticide",
      "confidence": 0.45
    },
    "inspect": {
      "action": "perform_inspection",
      "confidence": 0.9
    }
  },
  "timestamp": "2024-05-01T10:00:00"
}
```

---

### 💚 Health Check

#### Server Health
```
GET /health

Response: 200 OK
{
  "status": "healthy",
  "version": "1.0.0"
}
```

---

## Error Responses

### 400 Bad Request
```json
{
  "error": "Invalid parameters"
}
```

### 401 Unauthorized
```json
{
  "error": "Unauthorized"
}
```

### 404 Not Found
```json
{
  "error": "Field not found"
}
```

### 500 Internal Server Error
```json
{
  "error": "Internal server error"
}
```

---

## WebSocket Events

### Connection
```
socket = io('http://localhost:5000')

socket.on('connect', () => {
  console.log('Connected');
});
```

### Join Field
```
socket.emit('join_field', { field_id: 'uuid' });
```

### Listen for Updates
```
socket.on('sensor_data', (data) => {
  console.log('Sensor update:', data);
});

socket.on('robot_action', (data) => {
  console.log('Robot action:', data);
});
```

---

## Code Examples

### JavaScript (Fetch API)

```javascript
// Get fields
fetch('http://localhost:5000/api/fields', {
  credentials: 'include'
})
.then(r => r.json())
.then(data => console.log(data));

// Create task
fetch('http://localhost:5000/api/tasks', {
  method: 'POST',
  headers: { 'Content-Type': 'application/json' },
  body: JSON.stringify({
    field_id: 'uuid',
    task_type: 'watering',
    priority: 8,
    location_x: 50,
    location_y: 50,
    parameters: {}
  }),
  credentials: 'include'
})
.then(r => r.json())
.then(data => console.log(data));
```

### Python (Requests)

```python
import requests

# Get fields
response = requests.get(
  'http://localhost:5000/api/fields',
  cookies=session.cookies
)
print(response.json())

# Calculate path
response = requests.post(
  'http://localhost:5000/api/navigation/path',
  json={
    'start_x': 20,
    'start_y': 20,
    'goal_x': 80,
    'goal_y': 80,
    'algorithm': 'a_star',
    'obstacles': []
  }
)
print(response.json())
```

### cURL

```bash
# Get current weather
curl http://localhost:5000/api/weather/current/<field_id>

# Create field
curl -X POST http://localhost:5000/api/fields \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Test Field",
    "latitude": 37.7749,
    "longitude": -122.4194,
    "area_hectares": 5.0,
    "crop_type": "wheat"
  }'

# Analyze image
curl -X POST http://localhost:5000/api/analyze/image \
  -F "image=@field.jpg"
```

---

## Rate Limiting

Currently no rate limiting. In production, implement:
- 100 requests per minute per IP
- 1000 requests per hour per user
- 10 MB file upload limit

---

## Pagination

For list endpoints, add query parameters:
```
GET /fields?page=1&limit=10
```

---

## Filtering

Example with filters:
```
GET /tasks/<field_id>?status=pending&priority=8
```

---

## Versioning

Current API version: `v1.0`

Future: Add `/api/v2/...` for backwards compatibility

---

## Documentation Updates

Last updated: May 1, 2024
