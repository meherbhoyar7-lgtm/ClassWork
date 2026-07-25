# ==================== AI ROBO FARMING ====================
# Complete AI-Powered Farming Robot Management System
# 
# This is the main entry point. Run this file to start the application.

import sys
import os
import webbrowser
from pathlib import Path
import time
import threading

# Setup paths
project_dir = Path(__file__).parent
backend_dir = project_dir / 'backend'
backend_api_dir = backend_dir / 'api'

# Add backend to Python path
sys.path.insert(0, str(backend_dir))
sys.path.insert(0, str(backend_api_dir))

def start_app():
    """Start Flask app directly"""
    print("🚀 Starting Flask Server with Frontend...")
    print("🌐 Opening http://localhost:5000 in browser...\n")
    
    # Open browser after a short delay
    def open_browser():
        time.sleep(2)
        webbrowser.open('http://localhost:5000')
    
    browser_thread = threading.Thread(target=open_browser, daemon=True)
    browser_thread.start()
    
    # Change to backend API directory
    os.chdir(backend_api_dir)
    
    # Import and run Flask app
    try:
        from app import app, socketio, setup_demo_data
        
        # Setup demo data
        setup_demo_data()
        
        # Run Flask with SocketIO
        print("✅ Flask server starting on http://localhost:5000")
        print("="*60)
        socketio.run(app, host='0.0.0.0', port=5000, debug=True, use_reloader=False)
    
    except Exception as e:
        print(f"❌ Error starting app: {e}")
        print(f"Make sure dependencies are installed:")
        print(f"  pip3 install Flask Flask-CORS Flask-SocketIO python-socketio python-engineio opencv-python Pillow requests")
        sys.exit(1)

if __name__ == '__main__':
    print("""
    ╔══════════════════════════════════════════════════════════╗
    ║       🌾 AI ROBO FARMING - Intelligent Agriculture 🌾   ║
    ║                                                          ║
    ║              Starting Application Suite...              ║
    ╚══════════════════════════════════════════════════════════╝
    """)
    
    print("\n📋 Features:")
    print("   ✓ AI Navigation (BFS, DFS, A*, UCS, Greedy)")
    print("   ✓ Task Scheduling (CSP)")
    print("   ✓ Probabilistic Decision Making")
    print("   ✓ Image Analysis (Crop Health & Obstacles)")
    print("   ✓ Weather Integration & Forecasting")
    print("   ✓ Real-time Robot Control")
    print("   ✓ Interactive Web Dashboard")
    print("   ✓ AI Advisor Chatbot")
    print("   ✓ Live Sensor Monitoring")
    
    print("\n" + "="*60)
    
    # Start the application
    start_app()
