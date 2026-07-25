#!/usr/bin/env python3
"""
Quick Start Guide - AI Robo Farming
Run this file for instant setup verification
"""

import os
import sys
import platform

def check_python_version():
    """Check if Python version is compatible"""
    version = sys.version_info
    print(f"🐍 Python Version: {version.major}.{version.minor}.{version.micro}")
    if version.major < 3 or (version.major == 3 and version.minor < 8):
        print("   ❌ Error: Python 3.8+ required")
        return False
    print("   ✅ OK")
    return True

def check_dependencies():
    """Check if required packages are installed"""
    print("\n📦 Checking Dependencies...")
    
    required = {
        'flask': 'Flask',
        'flask_cors': 'Flask-CORS',
        'flask_socketio': 'Flask-SocketIO',
        'cv2': 'OpenCV',
        'PIL': 'Pillow',
        'numpy': 'NumPy',
        'requests': 'Requests'
    }
    
    missing = []
    for module, name in required.items():
        try:
            __import__(module)
            print(f"   ✅ {name}")
        except ImportError:
            print(f"   ❌ {name} (install with: pip install -r backend/requirements.txt)")
            missing.append(name)
    
    return len(missing) == 0

def check_project_structure():
    """Check if all required files exist"""
    print("\n📁 Project Structure...")
    
    required_files = [
        'backend/api/app.py',
        'backend/algorithms/navigation.py',
        'backend/algorithms/scheduling.py',
        'backend/algorithms/probabilistic.py',
        'backend/services/image_processor.py',
        'backend/services/weather_service.py',
        'backend/services/robot_simulator.py',
        'backend/models/database.py',
        'backend/requirements.txt',
        'frontend/index.html',
        'frontend/styles.css',
        'frontend/app.js',
        'README.md',
        'API_DOCS.md',
        'EXAMPLES.md',
        'SETUP.md'
    ]
    
    all_exist = True
    for file_path in required_files:
        if os.path.exists(file_path):
            print(f"   ✅ {file_path}")
        else:
            print(f"   ❌ {file_path} (MISSING)")
            all_exist = False
    
    return all_exist

def show_system_info():
    """Show system information"""
    print("\n🖥️  System Information")
    print(f"   OS: {platform.system()} {platform.release()}")
    print(f"   Platform: {platform.platform()}")
    print(f"   Processor: {platform.processor() or 'Unknown'}")

def show_quick_start():
    """Show quick start instructions"""
    print("\n" + "="*60)
    print("🚀 QUICK START INSTRUCTIONS")
    print("="*60)
    
    print("""
1️⃣  INSTALL DEPENDENCIES
    pip install -r backend/requirements.txt

2️⃣  RUN THE APPLICATION
    python run.py
    
    Or manually:
    - Terminal 1: cd backend/api && python app.py
    - Terminal 2: Open http://localhost:5000 in browser

3️⃣  LOGIN
    Username: farmer
    Password: password123

4️⃣  EXPLORE
    - Create fields
    - Upload images
    - Run robot tasks
    - Check weather
    - View analytics

5️⃣  LEARN MORE
    - README.md - Full documentation
    - SETUP.md - Detailed setup guide
    - API_DOCS.md - Complete API reference
    - EXAMPLES.md - Code examples
    
📚 DOCUMENTATION FILES
    README.md       - Project overview & features
    SETUP.md        - Installation & setup guide
    API_DOCS.md     - API reference with examples
    EXAMPLES.md     - Usage examples & tutorials
    config.py       - Configuration settings
    
🎯 KEY FEATURES
    ✓ BFS, DFS, A*, UCS, Greedy pathfinding
    ✓ CSP task scheduling
    ✓ Bayesian probabilistic reasoning
    ✓ Image processing & crop analysis
    ✓ Weather forecasting
    ✓ Real-time robot simulation
    ✓ Interactive web dashboard
    ✓ AI advisor chatbot
    ✓ WebSocket real-time updates

🔗 ENDPOINTS
    Backend:  http://localhost:5000/api
    Frontend: http://localhost:8000 (or 5000)
    
💡 TIPS
    - Use browser developer tools (F12) to debug
    - Check console for error messages
    - Try different AI algorithms for pathfinding
    - Upload actual farm images for analysis
    - Monitor sensor data in real-time

❓ TROUBLESHOOTING
    Port in use?
        lsof -i :5000
        kill -9 <PID>
    
    Import errors?
        pip install --force-reinstall -r backend/requirements.txt
    
    WebSocket issues?
        Check firewall, restart backend
    
    Weather not working?
        Add OpenWeatherMap API key to config
""")

def show_file_structure():
    """Show project file structure"""
    print("\n📊 PROJECT STRUCTURE")
    print("""
AI Robo Farming/
├── backend/
│   ├── algorithms/
│   │   ├── navigation.py      (BFS, DFS, A*, UCS, Greedy)
│   │   ├── scheduling.py      (CSP task scheduling)
│   │   └── probabilistic.py   (Bayesian reasoning)
│   ├── services/
│   │   ├── image_processor.py (Crop health analysis)
│   │   ├── weather_service.py (Weather API)
│   │   └── robot_simulator.py (Virtual robot)
│   ├── models/
│   │   └── database.py        (Data models)
│   ├── api/
│   │   └── app.py             (Flask API)
│   └── requirements.txt       (Dependencies)
├── frontend/
│   ├── index.html             (Web UI)
│   ├── styles.css             (Styling)
│   └── app.js                 (JavaScript logic)
├── run.py                     (Startup script)
├── config.py                  (Configuration)
├── README.md                  (Full documentation)
├── SETUP.md                   (Setup guide)
├── API_DOCS.md                (API reference)
├── EXAMPLES.md                (Code examples)
└── QUICK_START.py             (This file)
""")

def main():
    """Main function"""
    print("\n" + "="*60)
    print("🌾 AI ROBO FARMING - Quick Start Check 🌾")
    print("="*60 + "\n")
    
    # Run checks
    checks = {
        'Python Version': check_python_version,
        'Project Structure': check_project_structure
    }
    
    all_passed = True
    for name, check_func in checks.items():
        try:
            if not check_func():
                all_passed = False
        except Exception as e:
            print(f"   ❌ Error: {e}")
            all_passed = False
    
    # Check dependencies separately (might not be installed yet)
    print("\n📦 Dependencies (will be installed by pip)...")
    dependencies_needed = [
        'Flask',
        'Flask-CORS',
        'Flask-SocketIO',
        'OpenCV',
        'Pillow',
        'NumPy',
        'Requests'
    ]
    print("   Will install:")
    for dep in dependencies_needed:
        print(f"   ✓ {dep}")
    
    # System info
    show_system_info()
    
    # Show instructions
    show_quick_start()
    show_file_structure()
    
    # Summary
    print("="*60)
    if all_passed:
        print("✅ PROJECT STRUCTURE OK - Ready to install dependencies!")
        print("\nNext step:")
        print("   pip install -r backend/requirements.txt")
        print("   python run.py")
    else:
        print("⚠️  Fix the issues above before proceeding")
    
    print("="*60 + "\n")
    
    print("📖 For more information:")
    print("   - Read README.md for full documentation")
    print("   - Check SETUP.md for detailed setup")
    print("   - See EXAMPLES.md for usage examples")
    print("   - Review API_DOCS.md for API reference")
    print("\n🌾 Happy Farming! 🤖\n")

if __name__ == '__main__':
    main()
