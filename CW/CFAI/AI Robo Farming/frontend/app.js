/* ==================== AI Robo Farming Frontend ==================== */

// API Configuration
const API_BASE_URL = 'http://localhost:5000/api';
let socket = null;
let currentUser = null;
let currentField = null;
let fieldMap = null;
let charts = {};

// Initialize on page load
document.addEventListener('DOMContentLoaded', () => {
    initializeApp();
});

function initializeApp() {
    // Hide loading screen after delay
    setTimeout(() => {
        document.getElementById('loadingScreen').style.display = 'none';
    }, 1500);

    // Setup event listeners for authentication
    document.getElementById('loginForm').addEventListener('submit', handleLogin);
    document.getElementById('registerForm').addEventListener('submit', handleRegister);
    document.getElementById('showRegister').addEventListener('click', () => toggleAuthForms(true));
    document.getElementById('showLogin').addEventListener('click', () => toggleAuthForms(false));
    document.getElementById('logoutBtn').addEventListener('click', handleLogout);

    // Setup sidebar navigation
    document.querySelectorAll('.menu-item').forEach(item => {
        item.addEventListener('click', handleMenuClick);
    });

    // Setup page navigation
    document.querySelectorAll('.content-section').forEach(section => {
        section.style.display = 'none';
    });

    // Initialize WebSocket
    initializeSocket();

    // Check if user is already logged in (demo mode)
    loadDemoUser();
}

// ==================== Authentication ====================

function toggleAuthForms(showRegister) {
    const loginBox = document.querySelector('.login-box:first-of-type');
    const registerBox = document.getElementById('registerBox');

    if (showRegister) {
        loginBox.classList.add('hidden');
        registerBox.classList.remove('hidden');
    } else {
        loginBox.classList.remove('hidden');
        registerBox.classList.add('hidden');
    }
}

async function handleLogin(e) {
    e.preventDefault();
    const username = document.getElementById('username').value;
    const password = document.getElementById('password').value;

    try {
        const response = await fetch(`${API_BASE_URL}/auth/login`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ username, password }),
            credentials: 'include'
        });

        if (response.ok) {
            const data = await response.json();
            currentUser = data;
            switchToDashboard();
            loadFields();
            showNotification('Welcome back, ' + data.username + '!', 'success');
        } else {
            showNotification('Invalid credentials', 'error');
        }
    } catch (error) {
        showNotification('Login failed: ' + error.message, 'error');
    }
}

async function handleRegister(e) {
    e.preventDefault();
    const username = document.getElementById('regUsername').value;
    const email = document.getElementById('regEmail').value;
    const password = document.getElementById('regPassword').value;
    const farmName = document.getElementById('farmName').value;

    try {
        const response = await fetch(`${API_BASE_URL}/auth/register`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ username, email, password, farm_name: farmName }),
            credentials: 'include'
        });

        if (response.ok) {
            const data = await response.json();
            currentUser = data;
            switchToDashboard();
            loadFields();
            showNotification('Welcome to AI Robo Farming!', 'success');
        } else {
            showNotification('Registration failed', 'error');
        }
    } catch (error) {
        showNotification('Registration error: ' + error.message, 'error');
    }
}

async function handleLogout() {
    try {
        await fetch(`${API_BASE_URL}/auth/logout`, { method: 'POST', credentials: 'include' });
        currentUser = null;
        switchToLogin();
        showNotification('Logged out successfully', 'success');
    } catch (error) {
        showNotification('Logout error: ' + error.message, 'error');
    }
}

function switchToLogin() {
    document.getElementById('loginPage').classList.add('active');
    document.getElementById('dashboardPage').classList.remove('active');
}

function switchToDashboard() {
    document.getElementById('loginPage').classList.remove('active');
    document.getElementById('dashboardPage').classList.add('active');
    document.getElementById('farmName').textContent = currentUser?.farm_name || 'My Farm';
}

// ==================== Fields Management ====================

async function loadFields() {
    try {
        const response = await fetch(`${API_BASE_URL}/fields`, { credentials: 'include' });
        if (response.ok) {
            const data = await response.json();
            displayFields(data.fields);
        }
    } catch (error) {
        console.error('Error loading fields:', error);
    }
}

function displayFields(fields) {
    const grid = document.getElementById('fieldsGrid');
    grid.innerHTML = '';

    fields.forEach(field => {
        const card = document.createElement('div');
        card.className = 'field-card';
        card.innerHTML = `
            <div class="field-card-header">
                <h4>${field.name}</h4>
                <span class="crop-badge">${field.crop_type}</span>
            </div>
            <div class="field-info">
                <div class="field-info-item">
                    <span class="field-info-label">Size:</span>
                    <span>${field.area_hectares} ha</span>
                </div>
                <div class="field-info-item">
                    <span class="field-info-label">Location:</span>
                    <span>${field.latitude.toFixed(4)}, ${field.longitude.toFixed(4)}</span>
                </div>
                <div class="field-info-item">
                    <span class="field-info-label">Status:</span>
                    <span><span class="status-dot"></span>Active</span>
                </div>
            </div>
        `;
        card.addEventListener('click', () => openFieldDetails(field));
        grid.appendChild(card);
    });

    // Add new field card
    const addCard = document.createElement('div');
    addCard.className = 'field-card';
    addCard.style.display = 'flex';
    addCard.style.alignItems = 'center';
    addCard.style.justifyContent = 'center';
    addCard.style.cursor = 'pointer';
    addCard.innerHTML = '<span style="font-size: 3em;">+ Add Field</span>';
    addCard.addEventListener('click', () => openAddFieldModal());
    grid.appendChild(addCard);
}

function openAddFieldModal() {
    const modal = document.getElementById('addFieldModal');
    modal.classList.remove('hidden');
    modal.classList.add('active');

    const closeBtn = modal.querySelector('.close');
    closeBtn.onclick = () => {
        modal.classList.add('hidden');
        modal.classList.remove('active');
    };

    document.getElementById('addFieldForm').addEventListener('submit', handleAddField);
}

async function handleAddField(e) {
    e.preventDefault();

    const field = {
        name: document.getElementById('fieldName').value,
        latitude: parseFloat(document.getElementById('latitude').value),
        longitude: parseFloat(document.getElementById('longitude').value),
        area_hectares: parseFloat(document.getElementById('areaHectares').value),
        crop_type: document.getElementById('cropType').value
    };

    try {
        const response = await fetch(`${API_BASE_URL}/fields`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(field),
            credentials: 'include'
        });

        if (response.ok) {
            showNotification('Field created successfully!', 'success');
            loadFields();
            document.getElementById('addFieldModal').classList.add('hidden');
            document.getElementById('addFieldForm').reset();
        }
    } catch (error) {
        showNotification('Error creating field: ' + error.message, 'error');
    }
}

async function openFieldDetails(field) {
    currentField = field;
    const modal = document.getElementById('fieldDetailsModal');
    modal.classList.remove('hidden');
    modal.classList.add('active');

    document.getElementById('fieldDetailsTitle').textContent = field.name + ' - Details';

    // Initialize map
    setTimeout(() => initializeFieldMap(field), 100);

    // Load field data
    loadFieldTasks(field.field_id);
    loadSensorData(field.field_id);
    loadFieldWeather(field.field_id);

    const closeBtn = modal.querySelector('.close');
    closeBtn.onclick = () => {
        modal.classList.add('hidden');
        modal.classList.remove('active');
    };

    // Setup event listeners
    document.getElementById('calculatePathBtn').addEventListener('click', () => calculateNavPath(field));
    document.getElementById('addTaskBtn').addEventListener('click', () => openAddTaskModal(field.field_id));
    document.getElementById('analyzeImageBtn').addEventListener('click', () => analyzeFieldImage(field.field_id));
}

function initializeFieldMap(field) {
    const mapDiv = document.getElementById('fieldMap');
    if (fieldMap) {
        fieldMap.remove();
    }

    fieldMap = L.map('fieldMap').setView([field.latitude, field.longitude], 15);
    L.tileLayer('https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png', {
        maxZoom: 19,
        attribution: '© OpenStreetMap'
    }).addTo(fieldMap);

    // Add field marker
    L.marker([field.latitude, field.longitude]).addTo(fieldMap)
        .bindPopup(`<b>${field.name}</b><br>Crop: ${field.crop_type}`)
        .openPopup();

    // Add field circle
    L.circle([field.latitude, field.longitude], {
        color: 'green',
        fillColor: '#7fb069',
        fillOpacity: 0.3,
        radius: field.area_hectares * 100
    }).addTo(fieldMap);
}

// ==================== Sensor Data ====================

async function loadSensorData(fieldId) {
    try {
        const response = await fetch(`${API_BASE_URL}/robot/sensors`, { credentials: 'include' });
        if (response.ok) {
            const data = await response.json();
            displaySensorData(data);
        }
    } catch (error) {
        console.error('Error loading sensor data:', error);
    }
}

function displaySensorData(sensorData) {
    const sensorDiv = document.getElementById('sensorData');
    sensorDiv.innerHTML = `
        <div class="sensor-item">
            <div class="sensor-label">Soil Moisture</div>
            <div class="sensor-value">${sensorData.soil_moisture.toFixed(1)}%</div>
        </div>
        <div class="sensor-item">
            <div class="sensor-label">Temperature</div>
            <div class="sensor-value">${sensorData.temperature.toFixed(1)}°C</div>
        </div>
        <div class="sensor-item">
            <div class="sensor-label">Humidity</div>
            <div class="sensor-value">${sensorData.humidity.toFixed(1)}%</div>
        </div>
        <div class="sensor-item">
            <div class="sensor-label">Light Level</div>
            <div class="sensor-value">${sensorData.light_level.toFixed(0)}</div>
        </div>
        <div class="sensor-item">
            <div class="sensor-label">Position</div>
            <div class="sensor-value">X:${sensorData.gps_x} Y:${sensorData.gps_y}</div>
        </div>
    `;
}

// ==================== Field Weather ====================

async function loadFieldWeather(fieldId) {
    try {
        const response = await fetch(`${API_BASE_URL}/weather/current/${fieldId}`, { credentials: 'include' });
        if (response.ok) {
            const weather = await response.json();
            displayWeatherInfo(weather);
        }
    } catch (error) {
        console.error('Error loading weather:', error);
    }
}

function displayWeatherInfo(weather) {
    const icons = {
        'sunny': '☀️',
        'cloudy': '☁️',
        'rainy': '🌧️',
        'stormy': '⛈️'
    };

    const currentDiv = document.getElementById('currentWeather');
    currentDiv.innerHTML = `
        <div class="weather-condition">${icons[weather.condition] || '🌤️'}</div>
        <div class="weather-main">
            <div class="weather-item">
                <div class="weather-label">Temperature</div>
                <div class="weather-value">${weather.temperature.toFixed(1)}°C</div>
            </div>
            <div class="weather-item">
                <div class="weather-label">Humidity</div>
                <div class="weather-value">${weather.humidity}%</div>
            </div>
            <div class="weather-item">
                <div class="weather-label">Wind Speed</div>
                <div class="weather-value">${weather.wind_speed} m/s</div>
            </div>
        </div>
        <p style="text-align: center; margin-bottom: 0;">${weather.description}</p>
    `;
}

// ==================== Navigation Path ====================

async function calculateNavPath(field) {
    const startX = parseInt(prompt('Start X coordinate:', '20'));
    const startY = parseInt(prompt('Start Y coordinate:', '20'));
    const goalX = parseInt(prompt('Goal X coordinate:', '80'));
    const goalY = parseInt(prompt('Goal Y coordinate:', '80'));
    const algorithm = document.getElementById('algorithmSelect').value;

    if (startX === null || startY === null || goalX === null || goalY === null) return;

    try {
        const response = await fetch(`${API_BASE_URL}/navigation/path`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({
                start_x: startX,
                start_y: startY,
                goal_x: goalX,
                goal_y: goalY,
                algorithm: algorithm,
                obstacles: []
            }),
            credentials: 'include'
        });

        if (response.ok) {
            const data = await response.json();
            if (data.found) {
                visualizePath(data.path, field);
                showNotification(`Path found using ${algorithm}! Length: ${data.length}`, 'success');
            } else {
                showNotification('No path found', 'warning');
            }
        }
    } catch (error) {
        showNotification('Error calculating path: ' + error.message, 'error');
    }
}

function visualizePath(path, field) {
    if (!fieldMap) return;

    // Clear previous path layer
    fieldMap.eachLayer(layer => {
        if (layer instanceof L.Polyline && !(layer instanceof L.Marker)) {
            fieldMap.removeLayer(layer);
        }
    });

    // Convert path to lat/lng
    const bounds = 0.01;
    const latLngPath = path.map(([x, y]) => [
        field.latitude - (50 - x) * bounds / 50,
        field.longitude + (y - 50) * bounds / 50
    ]);

    L.polyline(latLngPath, {
        color: 'red',
        weight: 3,
        opacity: 0.7,
        dashArray: '5, 5'
    }).addTo(fieldMap);
}

// ==================== Image Analysis ====================

async function analyzeFieldImage(fieldId) {
    const imageFile = document.getElementById('imageUpload').files[0];
    if (!imageFile) {
        showNotification('Please select an image', 'warning');
        return;
    }

    const formData = new FormData();
    formData.append('image', imageFile);

    try {
        const response = await fetch(`${API_BASE_URL}/analyze/image`, {
            method: 'POST',
            body: formData,
            credentials: 'include'
        });

        if (response.ok) {
            const analysis = await response.json();
            displayImageAnalysis(analysis);
            showNotification('Image analysis complete!', 'success');
        }
    } catch (error) {
        showNotification('Error analyzing image: ' + error.message, 'error');
    }
}

function displayImageAnalysis(analysis) {
    const resultsDiv = document.getElementById('analysisResults');
    resultsDiv.classList.remove('hidden');

    const healthColor = analysis.health.health_score > 70 ? '#27ae60' : (analysis.health.health_score > 40 ? '#e67e22' : '#e74c3c');

    resultsDiv.innerHTML = `
        <h4>Crop Health Analysis</h4>
        <div class="analysis-item">
            <span class="analysis-label">Health Score</span>
            <span class="analysis-value" style="color: ${healthColor};">${analysis.health.health_score.toFixed(1)}/100</span>
        </div>
        <div class="analysis-item">
            <span class="analysis-label">Green Coverage</span>
            <span class="analysis-value">${analysis.health.green_coverage.toFixed(1)}%</span>
        </div>
        <div class="analysis-item">
            <span class="analysis-label">Anomalies Detected</span>
            <span class="analysis-value">${analysis.health.anomalies_detected}</span>
        </div>
        <div class="analysis-item">
            <span class="analysis-label">Assessment</span>
            <span>${analysis.health.analysis}</span>
        </div>
        <h4 style="margin-top: 15px;">Recommendations:</h4>
        <ul class="recommendations">
            ${analysis.health.recommendations.map(r => `<li>${r}</li>`).join('')}
        </ul>
        <h4 style="margin-top: 15px;">Obstacles Detected: ${analysis.obstacles.obstacles_count}</h4>
    `;
}

// ==================== Tasks ====================

async function loadFieldTasks(fieldId) {
    try {
        const response = await fetch(`${API_BASE_URL}/tasks/${fieldId}`, { credentials: 'include' });
        if (response.ok) {
            const data = await response.json();
            displayFieldTasks(data.tasks);
        }
    } catch (error) {
        console.error('Error loading tasks:', error);
    }
}

function displayFieldTasks(tasks) {
    const taskDiv = document.getElementById('fieldTasks');
    taskDiv.innerHTML = '';

    tasks.forEach(task => {
        const card = document.createElement('div');
        card.className = 'task-card';
        const statusClass = task.status.toLowerCase().replace('_', '-');
        card.innerHTML = `
            <div class="task-info">
                <div class="task-title">${task.task_type}</div>
                <div class="task-details">Priority: ${task.priority}/10</div>
                <span class="task-status ${statusClass}">${task.status}</span>
            </div>
        `;
        taskDiv.appendChild(card);
    });
}

async function openAddTaskModal(fieldId) {
    const taskType = prompt('Task type (watering, spraying, inspection):', 'watering');
    if (!taskType) return;

    const priority = prompt('Priority (1-10):', '5');
    if (!priority) return;

    const locationX = prompt('Location X:', '50');
    const locationY = prompt('Location Y:', '50');

    if (!locationX || !locationY) return;

    try {
        const response = await fetch(`${API_BASE_URL}/tasks`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({
                field_id: fieldId,
                task_type: taskType,
                priority: parseInt(priority),
                location_x: parseInt(locationX),
                location_y: parseInt(locationY),
                parameters: {}
            }),
            credentials: 'include'
        });

        if (response.ok) {
            showNotification('Task created!', 'success');
            loadFieldTasks(fieldId);
        }
    } catch (error) {
        showNotification('Error creating task: ' + error.message, 'error');
    }
}

// ==================== Robot Control ====================

async function updateRobotState() {
    try {
        const response = await fetch(`${API_BASE_URL}/robot/state`, { credentials: 'include' });
        if (response.ok) {
            const state = await response.json();
            displayRobotState(state);
        }
    } catch (error) {
        console.error('Error loading robot state:', error);
    }
}

function displayRobotState(state) {
    document.getElementById('robotStatus').textContent = state.status.toUpperCase();
    document.getElementById('robotStatus').style.backgroundColor = 
        state.status === 'idle' ? '#27ae60' : '#e67e22';

    document.getElementById('batteryPercent').textContent = state.battery.toFixed(1) + '%';
    document.getElementById('batteryFill').style.width = state.battery + '%';

    if (state.battery < 20) {
        document.getElementById('batteryFill').style.background = '#e74c3c';
    } else if (state.battery < 50) {
        document.getElementById('batteryFill').style.background = '#e67e22';
    } else {
        document.getElementById('batteryFill').style.background = 'linear-gradient(90deg, #27ae60, #2d5016)';
    }

    document.getElementById('robotPosition').textContent = `X: ${state.x.toFixed(1)}, Y: ${state.y.toFixed(1)}`;
    document.getElementById('tasksCompleted').textContent = state.tasks_completed;
    document.getElementById('distanceTraveled').textContent = state.distance_traveled.toFixed(1) + ' m';
}

async function executeRobotAction(action) {
    const endpoint = `${API_BASE_URL}/robot/action/${action}`;

    try {
        const response = await fetch(endpoint, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({
                duration_minutes: 10,
                area_size: 100,
                chemical_type: 'fertilizer'
            }),
            credentials: 'include'
        });

        if (response.ok) {
            const result = await response.json();
            logAction(`${action}: ${result.success ? 'Success' : 'Failed'}`, result.success);
            updateRobotState();
        }
    } catch (error) {
        logAction(`${action}: Error - ${error.message}`, false);
    }
}

function logAction(message, success) {
    const log = document.getElementById('actionLog');
    const entry = document.createElement('div');
    entry.className = `log-entry ${success ? 'success' : 'error'}`;
    entry.innerHTML = `
        <span class="timestamp">${new Date().toLocaleTimeString()}</span>
        <span class="action">${message}</span>
    `;
    log.insertBefore(entry, log.firstChild);

    // Keep only last 20 entries
    while (log.children.length > 20) {
        log.removeChild(log.lastChild);
    }
}

// ==================== WebSocket ====================

function initializeSocket() {
    socket = io('http://localhost:5000', {
        reconnection: true,
        reconnectionDelay: 1000,
        reconnectionDelayMax: 5000,
        reconnectionAttempts: 5
    });

    socket.on('connect', () => {
        console.log('Connected to server');
        if (currentField) {
            socket.emit('join_field', { field_id: currentField.field_id });
        }
    });

    socket.on('robot_action', (data) => {
        logAction(`Robot action: ${data.action}`, data.result.success);
        updateRobotState();
    });

    socket.on('sensor_data', (data) => {
        displaySensorData(data);
    });

    socket.on('disconnect', () => {
        console.log('Disconnected from server');
    });
}

// ==================== Weather Page ====================

function displayCurrentWeatherPage() {
    if (!currentField) return;

    loadFieldWeather(currentField.field_id);
    loadWeatherForecast(currentField.field_id);
    loadIrrigationRecommendations(currentField.field_id);
}

async function loadWeatherForecast(fieldId) {
    try {
        const response = await fetch(`${API_BASE_URL}/weather/forecast/${fieldId}?days=7`, {
            credentials: 'include'
        });

        if (response.ok) {
            const data = await response.json();
            displayForecast(data.forecast);
        }
    } catch (error) {
        console.error('Error loading forecast:', error);
    }
}

function displayForecast(forecast) {
    const icons = {
        'sunny': '☀️',
        'cloudy': '☁️',
        'rainy': '🌧️',
        'stormy': '⛈️'
    };

    const forecastDiv = document.getElementById('weatherForecast');
    forecastDiv.innerHTML = forecast.map(day => `
        <div class="forecast-card">
            <div class="forecast-date">${new Date(day.date).toLocaleDateString()}</div>
            <div class="forecast-icon">${icons[day.condition] || '🌤️'}</div>
            <div class="forecast-details">
                <div>${day.temperature.toFixed(1)}°C</div>
                <div>💧 ${day.rainfall_chance}%</div>
                <div>💨 ${day.wind_speed.toFixed(1)} m/s</div>
            </div>
        </div>
    `).join('');
}

async function loadIrrigationRecommendations(fieldId) {
    try {
        const response = await fetch(`${API_BASE_URL}/weather/irrigation/${fieldId}`, {
            credentials: 'include'
        });

        if (response.ok) {
            const data = await response.json();
            displayIrrigationInfo(data);
        }
    } catch (error) {
        console.error('Error loading irrigation:', error);
    }
}

function displayIrrigationInfo(irrigation) {
    const recDiv = document.getElementById('irrigationRecommendations');
    recDiv.innerHTML = `
        <div class="recommendation-item">
            <div class="recommendation-title">🌊 Irrigation Status</div>
            <div class="recommendation-desc">
                <strong>${irrigation.irrigation_needed ? 'WATERING NEEDED' : 'No watering required'}</strong><br>
                Urgency: <strong>${irrigation.urgency}</strong><br>
                Time to start: ${irrigation.hours_until_irrigation} hours<br>
                Water needed: ${irrigation.estimated_water_needed.toFixed(1)} mm<br>
                Reason: ${irrigation.reason}
            </div>
        </div>
    `;
}

// ==================== AI Advisor ====================

async function loadAIAdvisor() {
    try {
        const response = await fetch(`${API_BASE_URL}/robot/sensors`, { credentials: 'include' });
        const sensorData = await response.ok ? await response.json() : {};

        if (currentField) {
            const weatherResponse = await fetch(`${API_BASE_URL}/weather/current/${currentField.field_id}`, {
                credentials: 'include'
            });
            const weatherData = await weatherResponse.ok ? await weatherResponse.json() : {};

            const decisionsResponse = await fetch(`${API_BASE_URL}/decisions/farming`, {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify({
                    sensor_data: {
                        soil_moisture: sensorData.soil_moisture / 100,
                        temperature: sensorData.temperature,
                        crop_health: 0.75,
                        pest_probability: 0.1
                    },
                    weather_data: {
                        condition: weatherData.condition || 'SUNNY'
                    }
                }),
                credentials: 'include'
            });

            if (decisionsResponse.ok) {
                const decisions = await decisionsResponse.json();
                displayAIRecommendations(decisions.decisions);
            }
        }
    } catch (error) {
        console.error('Error loading AI advisor:', error);
    }
}

function displayAIRecommendations(decisions) {
    const recDiv = document.getElementById('advisorRecommendations');
    recDiv.innerHTML = '';

    Object.entries(decisions).forEach(([key, decision]) => {
        const item = document.createElement('div');
        item.className = 'recommendation-item';
        item.innerHTML = `
            <div class="recommendation-title">${key.toUpperCase()}</div>
            <div class="recommendation-desc">${decision.action}</div>
            <div class="recommendation-confidence">
                Confidence: ${(decision.confidence * 100).toFixed(0)}%
                <div class="confidence-bar">
                    <div class="confidence-fill" style="width: ${decision.confidence * 100}%"></div>
                </div>
            </div>
        `;
        recDiv.appendChild(item);
    });
}

// ==================== Charts ====================

function initializeCharts() {
    // Soil Moisture Chart
    const soilCtx = document.getElementById('soilMoistureChart')?.getContext('2d');
    if (soilCtx) {
        charts.soil = new Chart(soilCtx, {
            type: 'line',
            data: {
                labels: ['00:00', '04:00', '08:00', '12:00', '16:00', '20:00', '24:00'],
                datasets: [{
                    label: 'Soil Moisture (%)',
                    data: [45, 42, 38, 35, 40, 48, 50],
                    borderColor: '#2d5016',
                    backgroundColor: 'rgba(45, 80, 22, 0.1)',
                    tension: 0.4,
                    fill: true
                }]
            },
            options: {
                responsive: true,
                maintainAspectRatio: false,
                plugins: {
                    legend: { display: true }
                },
                scales: {
                    y: { beginAtZero: true, max: 100 }
                }
            }
        });
    }

    // Temperature Chart
    const tempCtx = document.getElementById('temperatureChart')?.getContext('2d');
    if (tempCtx) {
        charts.temp = new Chart(tempCtx, {
            type: 'line',
            data: {
                labels: ['00:00', '04:00', '08:00', '12:00', '16:00', '20:00', '24:00'],
                datasets: [{
                    label: 'Temperature (°C)',
                    data: [18, 17, 19, 25, 28, 24, 20],
                    borderColor: '#e74c3c',
                    backgroundColor: 'rgba(231, 76, 60, 0.1)',
                    tension: 0.4,
                    fill: true
                }]
            },
            options: {
                responsive: true,
                maintainAspectRatio: false,
                plugins: {
                    legend: { display: true }
                }
            }
        });
    }

    // Health Distribution Chart
    const healthCtx = document.getElementById('healthChart')?.getContext('2d');
    if (healthCtx) {
        charts.health = new Chart(healthCtx, {
            type: 'doughnut',
            data: {
                labels: ['Healthy', 'Good', 'Fair', 'Poor'],
                datasets: [{
                    data: [45, 35, 15, 5],
                    backgroundColor: ['#27ae60', '#f39c12', '#e67e22', '#e74c3c']
                }]
            },
            options: {
                responsive: true,
                maintainAspectRatio: false
            }
        });
    }

    // Task Completion Chart
    const taskCtx = document.getElementById('taskChart')?.getContext('2d');
    if (taskCtx) {
        charts.task = new Chart(taskCtx, {
            type: 'bar',
            data: {
                labels: ['Mon', 'Tue', 'Wed', 'Thu', 'Fri', 'Sat', 'Sun'],
                datasets: [{
                    label: 'Tasks Completed',
                    data: [8, 12, 10, 15, 14, 11, 9],
                    backgroundColor: '#2d5016'
                }]
            },
            options: {
                responsive: true,
                maintainAspectRatio: false,
                plugins: {
                    legend: { display: true }
                }
            }
        });
    }
}

// ==================== UI Navigation ====================

function handleMenuClick(e) {
    const menuItem = e.currentTarget;
    const pageName = menuItem.getAttribute('data-page');

    // Update active menu
    document.querySelectorAll('.menu-item').forEach(item => {
        item.classList.remove('active');
    });
    menuItem.classList.add('active');

    // Show corresponding page
    document.querySelectorAll('.content-section').forEach(section => {
        section.classList.remove('active');
    });

    const pageMap = {
        'fields': 'fieldsPage',
        'robot': 'robotPage',
        'tasks': 'tasksPage',
        'weather': 'weatherPage',
        'analysis': 'analysisPage',
        'ai-advisor': 'aiAdvisorPage'
    };

    const pageId = pageMap[pageName];
    if (pageId) {
        document.getElementById(pageId).classList.add('active');

        // Initialize page-specific content
        if (pageName === 'robot') {
            updateRobotState();
            // Setup action buttons
            document.getElementById('waterBtn').onclick = () => executeRobotAction('watering');
            document.getElementById('inspectBtn').onclick = () => executeRobotAction('inspection');
            document.getElementById('sprayBtn').onclick = () => executeRobotAction('spray');
            document.getElementById('chargeBtn').onclick = () => executeRobotAction('charge');

            // Real-time sensor updates
            setInterval(async () => {
                const response = await fetch(`${API_BASE_URL}/robot/sensors`, { credentials: 'include' });
                if (response.ok) {
                    const data = await response.json();
                    const feedDiv = document.getElementById('robotSensorFeed');
                    feedDiv.innerHTML = `
                        <div class="sensor-item">
                            <div class="sensor-label">Soil Moisture</div>
                            <div class="sensor-value">${data.soil_moisture.toFixed(1)}%</div>
                        </div>
                        <div class="sensor-item">
                            <div class="sensor-label">Temperature</div>
                            <div class="sensor-value">${data.temperature.toFixed(1)}°C</div>
                        </div>
                        <div class="sensor-item">
                            <div class="sensor-label">Humidity</div>
                            <div class="sensor-value">${data.humidity.toFixed(1)}%</div>
                        </div>
                        <div class="sensor-item">
                            <div class="sensor-label">Light</div>
                            <div class="sensor-value">${data.light_level.toFixed(0)}</div>
                        </div>
                    `;
                }
            }, 2000);
        } else if (pageName === 'weather') {
            displayCurrentWeatherPage();
        } else if (pageName === 'analysis') {
            initializeCharts();
        } else if (pageName === 'ai-advisor') {
            loadAIAdvisor();
            setupChatbot();
        }
    }
}

// ==================== Chatbot ====================

function setupChatbot() {
    const chatInput = document.getElementById('chatInput');
    const sendBtn = document.getElementById('sendChatBtn');

    sendBtn.addEventListener('click', () => sendChatMessage(chatInput.value));
    chatInput.addEventListener('keypress', (e) => {
        if (e.key === 'Enter') sendChatMessage(chatInput.value);
    });
}

function sendChatMessage(message) {
    if (!message.trim()) return;

    // Add user message
    const messagesDiv = document.getElementById('chatMessages');
    const userMsg = document.createElement('div');
    userMsg.className = 'message user-message';
    userMsg.innerHTML = `<p>${message}</p>`;
    messagesDiv.appendChild(userMsg);

    // Bot response
    const botMsg = document.createElement('div');
    botMsg.className = 'message bot-message';
    botMsg.innerHTML = `<p>${generateBotResponse(message)}</p>`;
    setTimeout(() => messagesDiv.appendChild(botMsg), 500);

    messagesDiv.scrollTop = messagesDiv.scrollHeight;
    document.getElementById('chatInput').value = '';
}

function generateBotResponse(userMessage) {
    const lowercaseMsg = userMessage.toLowerCase();

    if (lowercaseMsg.includes('water') || lowercaseMsg.includes('moisture')) {
        return "Based on current sensor readings, soil moisture is at 45%. I recommend watering in 4 hours if weather remains sunny.";
    } else if (lowercaseMsg.includes('weather')) {
        return "Current forecast shows sunny conditions today with temperature around 25°C. Perfect for crop inspection!";
    } else if (lowercaseMsg.includes('health') || lowercaseMsg.includes('crop')) {
        return "Crop health analysis shows 78% green coverage. Overall health is good. Consider monitoring anomalies in zone B.";
    } else if (lowercaseMsg.includes('robot') || lowercaseMsg.includes('status')) {
        return "Robot is currently idle with 85% battery. It has completed 12 tasks today and traveled 4.5km. Ready for next assignment!";
    } else if (lowercaseMsg.includes('spray') || lowercaseMsg.includes('pesticide')) {
        return "Weather conditions are optimal for spraying tomorrow morning. Low wind speed and no rain forecasted. I recommend starting at 6 AM.";
    } else {
        return "I'm your AI farming assistant. I can help with watering schedules, pest management, weather planning, and robot control. What would you like to know?";
    }
}

// ==================== Notifications ====================

function showNotification(message, type = 'info') {
    const container = document.getElementById('notifications');
    const notif = document.createElement('div');
    notif.className = `notification ${type}`;
    notif.textContent = message;

    container.appendChild(notif);

    setTimeout(() => {
        notif.style.animation = 'slideOut 0.3s ease';
        setTimeout(() => notif.remove(), 300);
    }, 3000);
}

// ==================== Demo Data ====================

function loadDemoUser() {
    currentUser = {
        user_id: 'demo-user',
        username: 'farmer',
        farm_name: 'Green Valley Farm'
    };

    // Auto-login for demo
    switchToDashboard();
    loadFields();
}

// ==================== Initialization ====================

// Initialize robot updates
setInterval(updateRobotState, 5000);
