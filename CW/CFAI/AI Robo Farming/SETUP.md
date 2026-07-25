# Setup Guide for AI Robo Farming

## 📋 Prerequisites

- Python 3.8 or higher
- pip (Python package manager)
- Git (optional, for version control)
- Modern web browser

## 🔧 Installation Steps

### Step 1: Install Python Dependencies

```bash
# Navigate to project directory
cd "AI Robo Farming"

# Install backend requirements
pip install -r backend/requirements.txt
```

### Step 2: Verify Installation

```bash
# Check Flask
python -c "import flask; print(f'Flask {flask.__version__}')"

# Check OpenCV
python -c "import cv2; print(f'OpenCV {cv2.__version__}')"

# Check Flask-CORS
python -c "import flask_cors; print('Flask-CORS OK')"

# Check Flask-SocketIO
python -c "import flask_socketio; print('Flask-SocketIO OK')"
```

### Step 3: Run the Application

```bash
# Start everything
python run.py
```

This will:
1. Start Flask backend on http://localhost:5000
2. Serve frontend on http://localhost:8000
3. Open browser automatically

### Step 4: Login

Use demo credentials:
- Username: `farmer`
- Password: `password123`

## 🌐 Manual Backend Start (Alternative)

```bash
cd backend/api
python app.py
```

Then open http://localhost:5000 in your browser.

## 🛠️ Development Setup

### Enable Debug Mode

Edit `backend/api/app.py`:
```python
if __name__ == '__main__':
    socketio.run(app, host='0.0.0.0', port=5000, debug=True)
```

### Add Custom Weather API Key

1. Get free API key from OpenWeatherMap: https://openweathermap.org/api
2. Create `.env` file in backend/api:
```
OPENWEATHER_API_KEY=your_api_key_here
```
3. Restart backend

### Database Setup (Future)

For persistent storage, follow these steps:

```bash
# Install PostgreSQL adapter
pip install psycopg2-binary

# Or install MongoDB driver
pip install pymongo
```

Then update `backend/models/database.py` to use real database.

## 🐛 Troubleshooting

### Issue: "Port 5000 already in use"
```bash
# Find and kill process using port 5000
# On Mac/Linux:
lsof -i :5000 | grep LISTEN | awk '{print $2}' | xargs kill -9

# On Windows:
netstat -ano | findstr :5000
taskkill /PID <PID> /F
```

### Issue: Import errors
```bash
# Ensure correct Python environment
which python  # Should be your venv python
python -m pip list  # Check installed packages

# Reinstall requirements
pip install -r backend/requirements.txt --force-reinstall
```

### Issue: OpenCV not working
```bash
# OpenCV sometimes needs system dependencies
# On Mac:
brew install opencv

# On Ubuntu:
sudo apt-get install libsm6 libxext6

# Then reinstall
pip install --force-reinstall opencv-python
```

### Issue: WebSocket connection fails
```bash
# Check firewall
# Verify both backend and frontend are running
# Check browser console for CORS errors
# Try: python app.py --cors '*'
```

## 📊 Testing the System

### Test Backend API

```bash
# Health check
curl http://localhost:5000/api/health

# Get fields (no auth required in demo)
curl http://localhost:5000/api/fields

# Test pathfinding
curl -X POST http://localhost:5000/api/navigation/path \
  -H "Content-Type: application/json" \
  -d '{
    "start_x": 20,
    "start_y": 20,
    "goal_x": 80,
    "goal_y": 80,
    "algorithm": "a_star",
    "obstacles": []
  }'
```

### Test Frontend

1. Open http://localhost:8000 or http://localhost:5000
2. Login with farmer/password123
3. Test each feature:
   - Create a field
   - Upload image
   - Run robot actions
   - Check weather
   - View analytics

## 🔄 Common Workflows

### Adding a New Field

1. Click "Fields" in sidebar
2. Click "+ Add Field"
3. Enter field details:
   - Name: My Field
   - Latitude: 37.7749
   - Longitude: -122.4194
   - Area: 5.0 hectares
   - Crop: wheat
4. Click Create Field

### Analyzing a Field Image

1. Open field details
2. Scroll to "Image Analysis"
3. Select an image file
4. Click "Analyze Image"
5. View health score and recommendations

### Running Robot Tasks

1. Go to "Robot Control"
2. Click action button (Water, Inspect, Spray, Charge)
3. Monitor status and battery
4. Check action log for results

### Calculating Navigation Path

1. Open field details
2. Click "Calculate Navigation"
3. Select algorithm (A*, BFS, DFS, UCS, Greedy)
4. Enter start and goal coordinates
5. View path visualization on map

## 📚 Project File Reference

| File | Purpose |
|------|---------|
| `backend/algorithms/navigation.py` | Pathfinding algorithms |
| `backend/algorithms/scheduling.py` | Task scheduling with CSP |
| `backend/algorithms/probabilistic.py` | AI decision making |
| `backend/services/image_processor.py` | Image analysis |
| `backend/services/weather_service.py` | Weather integration |
| `backend/services/robot_simulator.py` | Robot simulation |
| `backend/models/database.py` | Data models |
| `backend/api/app.py` | Main Flask API |
| `frontend/index.html` | Web UI |
| `frontend/styles.css` | Styling |
| `frontend/app.js` | Frontend logic |
| `run.py` | Startup script |
| `config.py` | Configuration |

## 🔐 Security Checklist

- [ ] Change demo credentials in production
- [ ] Use environment variables for API keys
- [ ] Enable HTTPS/TLS
- [ ] Implement proper authentication (JWT)
- [ ] Add database encryption
- [ ] Set up rate limiting
- [ ] Validate all inputs
- [ ] Use prepared statements (SQL injection prevention)
- [ ] Regular security audits
- [ ] Keep dependencies updated

## 🚀 Deployment

### Local Network Access

To access from other machines on your network:

```python
# In backend/api/app.py
socketio.run(app, host='0.0.0.0', port=5000)

# Access from other machine using your IP:
# http://your_machine_ip:5000
```

### Cloud Deployment

For AWS, Heroku, or other platforms:

1. Move to production environment
2. Use PostgreSQL or MongoDB
3. Set up proper authentication
4. Configure HTTPS
5. Use gunicorn/uWSGI for production server
6. Set up monitoring and logging
7. Configure auto-scaling if needed

### Docker Deployment (Optional)

Create `Dockerfile`:
```dockerfile
FROM python:3.9
WORKDIR /app
COPY backend/requirements.txt .
RUN pip install -r requirements.txt
COPY . .
CMD ["python", "backend/api/app.py"]
```

```bash
# Build and run
docker build -t ai-robo-farming .
docker run -p 5000:5000 ai-robo-farming
```

## 📖 Next Steps

1. ✅ Install and run the application
2. ✅ Explore the dashboard
3. ✅ Test each AI algorithm
4. ✅ Upload field images
5. ✅ Review the source code
6. ✅ Modify for your needs
7. ✅ Deploy to production (when ready)

## 🎓 Learning Path

For those wanting to understand the system:

1. **Week 1**: Study README and project structure
2. **Week 2**: Understand AI algorithms
3. **Week 3**: Learn Flask and API design
4. **Week 4**: Explore frontend interactivity
5. **Week 5**: Implement enhancements
6. **Week 6**: Deploy and scale

## 📞 Support

Having issues? Try:

1. Check console for error messages
2. Review README.md
3. Check browser developer tools (F12)
4. Check backend logs
5. Test individual components

## ✨ Tips & Tricks

- **Keyboard Shortcut**: Use browser F12 for debugging
- **Performance**: Clear browser cache if experiencing slowness
- **Demo Mode**: Works completely offline (except weather)
- **Testing**: Create multiple fields to test different scenarios
- **Development**: Edit CSS/JS live without restarting

---

**Ready to start farming with AI? Let's go! 🌾🤖**
