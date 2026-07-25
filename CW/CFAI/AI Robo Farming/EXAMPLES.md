# Usage Examples - AI Robo Farming

## Complete Walkthrough

### 1. Starting the Application

```bash
cd "AI Robo Farming"
python run.py
```

Expected output:
```
🚀 Starting Backend Server...
🌐 Opening Frontend in Browser...
✅ Backend running on: http://localhost:5000
✅ Frontend running on: http://localhost:8000
💡 Demo Credentials: farmer / password123
```

---

## Web Application Examples

### Example 1: Create and Analyze a Field

#### Step 1: Login
- Open http://localhost:5000 in browser
- Click on Fields
- Enter username: `farmer`
- Enter password: `password123`
- Click Login

#### Step 2: Add New Field
1. Click "+ Add Field" button
2. Fill in form:
   - Field Name: "Apple Orchard"
   - Latitude: 37.7749
   - Longitude: -122.4194
   - Area: 10.0 hectares
   - Crop Type: apple trees
3. Click "Create Field"

#### Step 3: View Field Details
1. Click on the newly created field card
2. See field map with location marked
3. View current sensor readings:
   - Soil Moisture: 45.2%
   - Temperature: 22.5°C
   - Humidity: 65%

#### Step 4: Analyze Field Image
1. In field details modal, find "Image Analysis" section
2. Click "Choose File" and select a farm image (JPG/PNG)
3. Click "Analyze Image"
4. Results show:
   - Health Score: 78.5/100
   - Green Coverage: 85.2%
   - Anomalies: 2 detected
   - Recommendations listed

---

### Example 2: Robot Navigation and Task Execution

#### Step 1: Calculate Navigation Path
1. Go to field details
2. Click "Calculate Navigation"
3. Select algorithm (try "A*" first)
4. Enter:
   - Start X: 20
   - Start Y: 20
   - Goal X: 80
   - Goal Y: 80
5. Red path line appears on map showing optimal route

#### Step 2: Switch to Robot Control
1. Click "Robot Control" in sidebar
2. See robot status panel:
   - Status: idle
   - Battery: 100%
   - Position: X: 50, Y: 50
   - Tasks Completed: 0

#### Step 3: Execute Robot Actions

**Watering Task:**
1. Click "💧 Start Watering"
2. Action log shows: "watering: Success"
3. Battery drops from 100% to 97.5%
4. Tasks Completed increases to 1
5. See sensor update showing water dispensed: 50 liters

**Field Inspection:**
1. Click "🔍 Inspect Field"
2. See inspection results:
   - Area Scanned: 100
   - Anomalies Found: 2
   - Crop Health: 78.5%
   - Moisture: 45.2%
3. Battery drops another 2.5%

**Spraying Treatment:**
1. Click "🌿 Spray Treatment"
2. Results show:
   - Chemical: fertilizer
   - Coverage: 96.8%
   - Used: 50 liters
3. Battery: 92.5%

**Battery Charging:**
1. Click "🔌 Charge Battery"
2. Battery increases by 45%
3. Battery: 100%

---

### Example 3: Weather Planning and Irrigation

#### Step 1: View Current Weather
1. Click "Weather" in sidebar
2. See current conditions:
   - Temperature: 22.5°C
   - Humidity: 65%
   - Wind Speed: 8.5 m/s
   - Condition: ☀️ Sunny

#### Step 2: Check 7-Day Forecast
1. Scroll down to "7-Day Forecast"
2. See forecast cards showing:
   - Date
   - Temperature
   - Rainfall chance
   - Wind speed

Example forecast:
```
May 2: ☀️ 23.5°C, 💧 10%, 💨 7.2 m/s
May 3: ☁️ 21.0°C, 💧 20%, 💨 5.0 m/s
May 4: 🌧️ 18.5°C, 💧 80%, 💨 12.0 m/s
```

#### Step 3: Get Irrigation Recommendations
1. Scroll to "Irrigation Recommendations"
2. See recommendation:
   ```
   🌊 Irrigation Status
   WATERING NEEDED
   Urgency: high
   Time to start: 4 hours
   Water needed: 25.5 mm
   Reason: Soil moisture below optimal level
   ```

#### Step 4: Plan Spraying Window
Based on forecast, best time to spray is May 2 (sunny, low wind, low rain chance)

---

### Example 4: Task Management

#### Step 1: Create Multiple Tasks
1. Click "Tasks" in sidebar
2. In field details, click "+ Add Task"
3. Create tasks:
   - Task 1: watering at X:50, Y:50, Priority: 8
   - Task 2: inspection at X:60, Y:60, Priority: 6
   - Task 3: spraying at X:70, Y:70, Priority: 7

#### Step 2: Filter Tasks
1. Click filter buttons:
   - "All" - see all 3 tasks
   - "Pending" - see all pending tasks
   - "Completed" - see completed tasks
   - "In Progress" - see running tasks

#### Step 3: Task Details
Each task card shows:
- Task type with icon
- Priority level (1-10)
- Current status badge
- Location coordinates

---

### Example 5: Field Analytics

#### Step 1: View Analytics Dashboard
1. Click "Analysis" in sidebar
2. See four charts:

**Soil Moisture Trend**
- Line chart showing moisture over 24 hours
- Range: 35-50%
- Peak at 8 AM, dip at 4 PM

**Temperature Trend**
- Line chart showing temperature variation
- Range: 17-28°C
- Lowest at midnight, highest at noon

**Crop Health Distribution**
- Doughnut chart:
  - Healthy: 45% (green)
  - Good: 35% (yellow)
  - Fair: 15% (orange)
  - Poor: 5% (red)

**Task Completion Rate**
- Bar chart by day of week
- Mon: 8, Tue: 12, Wed: 10, Thu: 15, Fri: 14, Sat: 11, Sun: 9

#### Step 2: Performance Metrics
Below charts see metrics:
- Total Tasks Completed: 83
- Average Task Duration: 28 min
- Field Coverage: 95%
- System Uptime: 99.8%
- Robot Efficiency: 94.2%

---

### Example 6: AI Advisor and Chatbot

#### Step 1: View AI Recommendations
1. Click "AI Advisor" in sidebar
2. See current recommendations:

```
WATER
start_watering
Confidence: 75%
████████░░ 75%

SPRAY
spray_pesticide
Confidence: 45%
████░░░░░░ 45%

INSPECT
perform_inspection
Confidence: 90%
█████████░ 90%
```

#### Step 2: Chat with AI Assistant
1. In chat panel at bottom, click input field
2. Type: "How much water should I use?"
3. Bot responds: "Based on soil moisture at 45%, I recommend watering for 20 minutes, using approximately 100 liters of water."

#### Example Conversations:
```
User: What's the weather tomorrow?
Bot: Tomorrow's forecast shows cloudy conditions with a high of 21°C. 
     Rain probability is 20%. Good day for inspection tasks.

User: Is my crop healthy?
Bot: Crop health analysis shows 78% green coverage. Overall health is good.
     Consider monitoring anomalies in zone B.

User: When should I spray?
Bot: Based on weather forecast, May 2 morning is optimal for spraying.
     Low wind (7.2 m/s) and no rain expected. Start at 6 AM.

User: Robot battery?
Bot: Robot currently at 92.5% battery. Completed 12 tasks today.
     Recommend charging after next task.
```

---

## Programmatic API Examples

### Python Example: Complete Farm Workflow

```python
import requests
import json
from time import sleep

BASE_URL = "http://localhost:5000/api"
session = requests.Session()

# 1. Login
login_response = session.post(f"{BASE_URL}/auth/login", json={
    "username": "farmer",
    "password": "password123"
})
print(f"✅ Logged in: {login_response.json()['username']}")

# 2. Get fields
fields_response = session.get(f"{BASE_URL}/fields")
fields = fields_response.json()['fields']
field_id = fields[0]['field_id']
print(f"✅ Field: {fields[0]['name']}")

# 3. Get current weather
weather_response = session.get(f"{BASE_URL}/weather/current/{field_id}")
weather = weather_response.json()
print(f"✅ Weather: {weather['condition']}, {weather['temperature']}°C")

# 4. Calculate optimal path using A*
path_response = session.post(f"{BASE_URL}/navigation/path", json={
    "start_x": 20,
    "start_y": 20,
    "goal_x": 80,
    "goal_y": 80,
    "algorithm": "a_star",
    "obstacles": []
})
path = path_response.json()['path']
print(f"✅ Path found: {len(path)} waypoints")

# 5. Create tasks
for i, (x, y) in enumerate([(30, 30), (60, 60), (80, 80)]):
    task_response = session.post(f"{BASE_URL}/tasks", json={
        "field_id": field_id,
        "task_type": ["watering", "inspection", "spraying"][i],
        "priority": 8 - i,
        "location_x": x,
        "location_y": y,
        "parameters": {}
    })
    print(f"✅ Task {i+1} created")

# 6. Get AI decisions
decisions_response = session.post(f"{BASE_URL}/decisions/farming", json={
    "sensor_data": {
        "soil_moisture": 0.45,
        "temperature": 22.5,
        "crop_health": 0.78,
        "pest_probability": 0.1
    },
    "weather_data": {
        "condition": "SUNNY"
    }
})
decisions = decisions_response.json()['decisions']
print(f"✅ AI Decisions:")
for decision, details in decisions.items():
    print(f"   {decision}: {details['action']} ({details['confidence']*100:.0f}%)")

# 7. Execute robot actions
robot_actions = [
    ('watering', {'duration_minutes': 15}),
    ('inspection', {'area_size': 100}),
    ('spray', {'area_size': 100, 'chemical_type': 'fertilizer'})
]

for action, params in robot_actions:
    response = session.post(f"{BASE_URL}/robot/action/{action}", json=params)
    result = response.json()
    print(f"✅ {action.capitalize()}: {'Success' if result['success'] else 'Failed'}")
    sleep(1)

# 8. Check robot state
state_response = session.get(f"{BASE_URL}/robot/state")
state = state_response.json()
print(f"✅ Robot State:")
print(f"   Battery: {state['battery']:.1f}%")
print(f"   Tasks: {state['tasks_completed']}")
print(f"   Distance: {state['distance_traveled']:.1f}m")
```

### JavaScript Example: Real-time Monitoring

```javascript
// Real-time sensor monitoring with WebSocket
const socket = io('http://localhost:5000');

// Connect and join field
socket.on('connect', () => {
  console.log('Connected to server');
  socket.emit('join_field', { field_id: 'your-field-id' });
});

// Update sensor display
setInterval(async () => {
  const response = await fetch('http://localhost:5000/api/robot/sensors');
  const sensors = await response.json();
  
  console.log('📊 Sensor Update:');
  console.log(`   Soil: ${sensors.soil_moisture.toFixed(1)}%`);
  console.log(`   Temp: ${sensors.temperature.toFixed(1)}°C`);
  console.log(`   Battery: ${sensors.battery_level.toFixed(1)}%`);
  
  // Update UI
  document.getElementById('soil').textContent = sensors.soil_moisture.toFixed(1) + '%';
  document.getElementById('temp').textContent = sensors.temperature.toFixed(1) + '°C';
  document.getElementById('battery').textContent = sensors.battery_level.toFixed(1) + '%';
}, 2000);

// Listen for robot actions
socket.on('robot_action', (data) => {
  console.log(`🤖 Robot: ${data.action} - ${data.result.success ? 'Success' : 'Failed'}`);
});

// Listen for sensor updates
socket.on('sensor_data', (data) => {
  console.log('📡 Sensor Data:', data);
});
```

---

## Command Line Examples

### Get Fields
```bash
curl -s http://localhost:5000/api/fields | jq '.fields[].name'
```

### Calculate Path
```bash
curl -X POST http://localhost:5000/api/navigation/path \
  -H "Content-Type: application/json" \
  -d '{
    "start_x": 10,
    "start_y": 10,
    "goal_x": 90,
    "goal_y": 90,
    "algorithm": "a_star",
    "obstacles": []
  }' | jq '.length'
```

### Test All Algorithms
```bash
for algo in a_star bfs dfs ucs greedy; do
  echo "Testing $algo..."
  curl -s -X POST http://localhost:5000/api/navigation/path \
    -H "Content-Type: application/json" \
    -d "{
      \"start_x\": 10,
      \"start_y\": 10,
      \"goal_x\": 90,
      \"goal_y\": 90,
      \"algorithm\": \"$algo\",
      \"obstacles\": []
    }" | jq "{algorithm: .algorithm, length: .length}"
done
```

### Get Weather Forecast
```bash
curl -s 'http://localhost:5000/api/weather/forecast/<field_id>?days=7' | \
  jq '.forecast[] | "\(.date): \(.temperature)°C, \(.condition)"'
```

---

## Testing Checklist

- [ ] Login/Register works
- [ ] Create field successfully
- [ ] Upload and analyze image
- [ ] View weather and forecast
- [ ] Calculate paths with all algorithms
- [ ] Create and manage tasks
- [ ] Execute robot actions
- [ ] Monitor sensors in real-time
- [ ] Get AI recommendations
- [ ] Chat with AI advisor
- [ ] View analytics and charts
- [ ] Filter and search tasks
- [ ] Open field map
- [ ] Responsive design on mobile

---

## Performance Testing

### Load Testing
```bash
# Install Apache Bench
# ab -n 1000 -c 10 http://localhost:5000/api/health

# Expected: ~95-99% success rate with <100ms avg response
```

### Memory Usage
```bash
# Monitor while running
# top -p $(pgrep -f "python app.py")

# Expected: <150MB for backend
```

---

## Troubleshooting Common Issues

### Issue: "Field not found" when creating tasks
**Solution:** Use correct field_id from /api/fields endpoint

### Issue: Image analysis returns empty
**Solution:** Ensure image is valid JPG/PNG, less than 10MB

### Issue: Weather shows demo data
**Solution:** Add real OpenWeatherMap API key to config

### Issue: Path not found
**Solution:** Check for obstacles blocking entire path, increase grid size

### Issue: Robot battery not updating
**Solution:** Ensure browser auto-refresh is on, check WebSocket connection

---

## Next Steps

1. ✅ Try all examples above
2. ✅ Create your own fields
3. ✅ Upload real farm images
4. ✅ Test path algorithms
5. ✅ Analyze performance
6. ✅ Modify code for your needs
7. ✅ Deploy to production

---

**Happy farming! 🌾🤖**
