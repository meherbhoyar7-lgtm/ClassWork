// ==========================================
// COUNCILLOR PAGES
// ==========================================

// ==========================================
// COUNCILLOR DASHBOARD
// ==========================================

function renderCouncillorDashboard(el) {
  const stats = ROLE_DATA.councillor.stats;

  const kpiCards = `
    <div class="kpi-grid">
      <div class="kpi-card cursor-pointer" onclick="navigateTo('c-queries')">
        <div class="kpi-value" style="color: ${stats.attendanceAlerts > 5 ? '#dc2626' : '#d97706'};">
          ${stats.attendanceAlerts}
        </div>
        <div class="kpi-delta ${stats.attendanceAlerts > 5 ? 'delta-danger' : 'delta-warning'}">
          ⚠ Alerts
        </div>
        <div class="kpi-label">Attendance Alerts</div>
        <div class="kpi-sub">Students <75%</div>
      </div>

      <div class="kpi-card cursor-pointer" onclick="navigateTo('c-queries')">
        <div class="kpi-value" style="color: ${stats.feeDues > 0 ? '#d97706' : '#059669'};">
          ${stats.feeDues}
        </div>
        <div class="kpi-delta ${stats.feeDues > 0 ? 'delta-warning' : 'delta-success'}">
          ${stats.feeDues > 0 ? '💰 Due' : '✓ Clear'}
        </div>
        <div class="kpi-label">Fee Dues</div>
        <div class="kpi-sub">Students with balance</div>
      </div>

      <div class="kpi-card cursor-pointer" onclick="navigateTo('c-queries')">
        <div class="kpi-value" style="color: #0284c7;">
          ${stats.openQueries}
        </div>
        <div class="kpi-delta delta-info">💬 Open</div>
        <div class="kpi-label">Open Queries</div>
        <div class="kpi-sub">Messages to respond</div>
      </div>

      <div class="kpi-card cursor-pointer" onclick="navigateTo('c-leaves')">
        <div class="kpi-value" style="color: #d97706;">
          ${stats.pendingLeaves}
        </div>
        <div class="kpi-delta delta-warning">⏳ Pending</div>
        <div class="kpi-label">Pending Leaves</div>
        <div class="kpi-sub">Awaiting approval</div>
      </div>
    </div>
  `;

  const needsAttention = `
    <div class="grid-2">
      <div class="card">
        <div class="card-header">
          <h3>👥 Students Needing Attention</h3>
          <button class="link-btn" onclick="navigateTo('c-students')">View All</button>
        </div>
        ${ROLE_DATA.councillor.studentsAlert.map(s => `
          <div class="student-alert" style="padding: 12px 0; border-bottom: 1px solid var(--border); cursor: pointer;" onclick="navigateTo('c-students')">
            <div style="display: flex; align-items: center; gap: 8px; margin-bottom: 4px;">
              <span style="width: 8px; height: 8px; background: #dc2626; border-radius: 50%;"></span>
              <div style="font-weight: 600;">${s.name}</div>
              <span style="font-size: 0.75rem; color: var(--txt-3); font-family: var(--font-mono);">${s.id}</span>
            </div>
            <div style="font-size: 0.875rem; color: var(--txt-2); margin-left: 16px;">
              ${s.alerts.map(a => `<span class="pill pill-small" style="margin-right: 4px;">${a}</span>`).join('')}
            </div>
          </div>
        `).join('')}
      </div>

      <div class="card">
        <div class="card-header">
          <h3>💬 Recent Queries</h3>
          <button class="link-btn" onclick="navigateTo('c-queries')">View All</button>
        </div>
        ${ROLE_DATA.councillor.queries.slice(0, 3).map(q => `
          <div style="padding: 12px 0; border-bottom: 1px solid var(--border);">
            <div style="display: flex; align-items: center; gap: 8px; margin-bottom: 4px;">
              <span style="width: 8px; height: 8px; background: ${q.type === 'Alert' ? '#dc2626' : '#0284c7'}; border-radius: 50%;"></span>
              <span class="pill ${q.type === 'Alert' ? 'pill-danger' : 'pill-info'}" style="font-size: 0.75rem;">
                ${q.type}
              </span>
            </div>
            <div style="font-size: 0.875rem; color: var(--txt-1);">${q.message || ('From: ' + q.from)}</div>
            <div style="font-size: 0.75rem; color: var(--txt-3);">${ q.time}</div>
          </div>
        `).join('')}
      </div>
    </div>
  `;

  el.innerHTML = `
    <div class="page-header">
      <h2>Councillor Dashboard</h2>
      <p>${ROLE_DATA.councillor.name} · ${ROLE_DATA.councillor.department} · 30 students assigned</p>
    </div>
    ${kpiCards}
    ${needsAttention}
  `;
}

// ==========================================
// COUNCILLOR — MY 30 STUDENTS
// ==========================================

function renderCouncillorStudents(el) {
  const students = ROLE_DATA.councillor.students;

  el.innerHTML = `
    <div class="page-header">
      <h2>👥 My 30 Students</h2>
    </div>

    <div style="display: flex; gap: 12px; margin-bottom: 16px; flex-wrap: wrap;">
      <input type="text" id="student-search" placeholder="Search by name or ID..." class="form-input" style="flex: 1; min-width: 200px;" oninput="filterStudentTable()">
      <div class="filter-tabs">
        <button class="tab-btn active" onclick="filterStudentTable('all')">All</button>
        <button class="tab-btn" onclick="filterStudentTable('alerts')">Alerts</button>
        <button class="tab-btn" onclick="filterStudentTable('attendance')">Attendance</button>
        <button class="tab-btn" onclick="filterStudentTable('fee')">Fee</button>
      </div>
    </div>

    <div class="card">
      <table class="data-table">
        <thead>
          <tr>
            <th>Student</th>
            <th>Attendance</th>
            <th>Mid-1 Avg</th>
            <th>Fee Status</th>
            <th>Alerts</th>
            <th>Action</th>
          </tr>
        </thead>
        <tbody>
          ${students.map(s => `
            <tr>
              <td>
                <div style="font-weight: 600;">${s.name}</div>
                <div style="font-size: 0.75rem; color: var(--txt-3); font-family: var(--font-mono);">${s.id}</div>
              </td>
              <td><span class="pill ${s.attendance >= 75 ? 'pill-success' : s.attendance >= 65 ? 'pill-warning' : 'pill-danger'}">${s.attendance}%</span></td>
              <td>${s.mid1}%</td>
              <td><span class="pill ${s.fee === 'Paid' ? 'pill-success' : s.fee === 'Partially Paid' ? 'pill-warning' : 'pill-danger'}">${s.fee}</span></td>
              <td>
                ${s.alerts > 0 ? `<span class="badge" style="background: #dc2626; color: white; padding: 4px 8px; border-radius: 3px; font-size: 0.75rem;">${s.alerts}</span>` : '-'}
              </td>
              <td><button class="link-btn" onclick="viewStudentDetail('${s.id}')">View</button></td>
            </tr>
          `).join('')}
        </tbody>
      </table>
    </div>
  `;
}

function filterStudentTable(filter = null) {
  // Implement filtering logic
  renderCouncillorStudents(document.getElementById('page-content'));
}

function viewStudentDetail(studentId) {
  const student = ROLE_DATA.councillor.students.find(s => s.id === studentId);
  const content = document.getElementById('page-content');

  const detailView = `
    <div style="margin-bottom: 20px;">
      <button class="btn-outline" onclick="navigateTo('c-students')" style="margin-bottom: 16px;">← Back</button>
      <div style="margin-bottom: 16px;">
        <h2>${student.name}</h2>
        <div style="color: var(--txt-2);">${student.id} · B.Tech CSE · Sem 4</div>
      </div>
    </div>

    <div class="kpi-grid">
      <div class="kpi-card">
        <div class="kpi-value" style="color: ${student.attendance >= 75 ? '#059669' : '#dc2626'};">${student.attendance}%</div>
        <div class="kpi-label">Attendance</div>
      </div>
      <div class="kpi-card">
        <div class="kpi-value" style="color: #059669;">${student.mid1}%</div>
        <div class="kpi-label">Mid-1 Avg</div>
      </div>
      <div class="kpi-card">
        <div class="kpi-value" style="color: ${student.fee === 'Paid' ? '#059669' : '#dc2626'};">₹22,400</div>
        <div class="kpi-label">Fee Due</div>
      </div>
    </div>

    <div class="card">
      <h3>📝 Add Remark</h3>
      <div style="display: flex; flex-direction: column; gap: 12px;">
        <select class="form-input" id="remark-type">
          <option value="Academic">Academic</option>
          <option value="Attendance">Attendance</option>
          <option value="Behavioral">Behavioral</option>
          <option value="Financial">Financial</option>
          <option value="General">General</option>
        </select>
        <textarea placeholder="Enter remark..." class="form-input" id="remark-text" style="min-height: 100px;"></textarea>
        <button class="btn-primary" onclick="addRemark('${student.id}')">Add Remark</button>
      </div>
    </div>
  `;

  content.innerHTML = detailView;
}

function addRemark(studentId) {
  const type = document.getElementById('remark-type').value;
  const text = document.getElementById('remark-text').value;
  
  if (!text) {
    alert('Please enter a remark');
    return;
  }

  const newRemark = {
    id: MOCK_DATA.remarks.length + 1,
    type: type,
    content: text,
    date: new Date().toISOString().split('T')[0],
    councillor: 'Dr. S. Ramesh',
    locked: false
  };

  MOCK_DATA.remarks.push(newRemark);
  alert('Remark added successfully');
  viewStudentDetail(studentId);
}

// ==========================================
// COUNCILLOR — QUERIES & ALERTS
// ==========================================

function renderCouncillorQueries(el) {
  const queries = ROLE_DATA.councillor.queries;

  el.innerHTML = `
    <div class="page-header">
      <h2>🔔 Queries & Alerts</h2>
    </div>

    <div class="filter-tabs" style="margin-bottom: 16px;">
      <button class="tab-btn active" onclick="filterQueries('all')">All</button>
      <button class="tab-btn" onclick="filterQueries('open')">Open</button>
      <button class="tab-btn" onclick="filterQueries('alerts')">Alerts</button>
      <button class="tab-btn" onclick="filterQueries('messages')">Messages</button>
    </div>

    ${queries.map(q => `
      <div class="card" style="margin-bottom: 12px;">
        <div style="display: flex; justify-content: space-between; align-items: start; margin-bottom: 12px;">
          <div>
            <div style="display: flex; gap: 8px; margin-bottom: 4px;">
              <span class="pill ${q.type === 'Alert' ? 'pill-danger' : 'pill-info'}">
                ${q.type === 'Alert' ? '⚠ Alert' : '💬 Query'}
              </span>
              <span class="pill ${q.status === 'Open' ? 'pill-warning' : 'pill-success'}">${q.status}</span>
            </div>
            <div style="font-size: 0.875rem; color: var(--txt-2);">
              ${q.from ? 'From: ' + q.from : 'System Alert'} · ${q.student ? q.student : ''} · ${q.time}
            </div>
          </div>
        </div>
        <p style="color: var(--txt-1); line-height: 1.5; margin-bottom: 12px;">${q.message}</p>
        ${q.status === 'Open' ? `
          <div style="display: flex; gap: 8px;">
            <button class="btn-outline" style="flex: 0 0 auto;">Mark Resolved</button>
            <button class="btn-outline" style="flex: 0 0 auto;">View Student</button>
          </div>
        ` : ''}
      </div>
    `).join('')}
  `;
}

function filterQueries(filter) {
  renderCouncillorQueries(document.getElementById('page-content'));
}

// ==========================================
// COUNCILLOR — REMARKS REGISTER
// ==========================================

function renderCouncillorRemarks(el) {
  const remarks = MOCK_DATA.remarks;

  el.innerHTML = `
    <div class="page-header">
      <h2>📝 Remarks Register</h2>
    </div>

    ${remarks.map(r => `
      <div class="card" style="margin-bottom: 12px;">
        <div style="display: flex; justify-content: space-between; align-items: center; margin-bottom: 8px;">
          <span class="pill ${r.type === 'Academic' ? 'pill-info' : r.type === 'Attendance' ? 'pill-danger' : r.type === 'Financial' ? 'pill-warning' : 'pill-muted'}">
            ${r.type}
          </span>
          <div style="font-size: 0.875rem; color: var(--txt-3);">${r.date}</div>
        </div>
        <p style="color: var(--txt-1); line-height: 1.5; margin: 8px 0;">${r.content}</p>
        <div style="font-size: 0.875rem; color: var(--txt-2);">
          📝 ${r.councillor} · ${r.date} · ID: 2500031378
        </div>
      </div>
    `).join('')}
  `;
}

// ==========================================
// COUNCILLOR — SEND MESSAGE
// ==========================================

function renderCouncillorMessage(el) {
  el.innerHTML = `
    <div class="page-header">
      <h2>📤 Send Message</h2>
    </div>

    <div class="card">
      <div style="display: flex; flex-direction: column; gap: 16px;">
        <div>
          <label style="display: block; font-size: 0.75rem; font-weight: 600; text-transform: uppercase; color: var(--txt-3); margin-bottom: 8px;">Recipients</label>
          <select class="form-input">
            <option>All 30 students + parents</option>
            <option>Individual student</option>
          </select>
        </div>

        <div>
          <label style="display: block; font-size: 0.75rem; font-weight: 600; text-transform: uppercase; color: var(--txt-3); margin-bottom: 8px;">Channel</label>
          <div style="display: grid; grid-template-columns: repeat(3, 1fr); gap: 8px;">
            <button class="channel-btn active" data-channel="portal">🌐 Portal</button>
            <button class="channel-btn" data-channel="whatsapp">📱 WhatsApp</button>
            <button class="channel-btn" data-channel="email">📧 Email</button>
          </div>
        </div>

        <div>
          <label style="display: block; font-size: 0.75rem; font-weight: 600; text-transform: uppercase; color: var(--txt-3); margin-bottom: 8px;">Message</label>
          <textarea placeholder="Type your message..." class="form-input" style="min-height: 120px;"></textarea>
        </div>

        <button class="btn-primary" onclick="sendBroadcastMessage()">📤 Send Message</button>
      </div>
    </div>

    <div class="card" style="margin-top: 20px;">
      <h3>📜 Sent Messages Log</h3>
      <table class="data-table" style="font-size: 0.875rem;">
        <thead>
          <tr>
            <th>Time</th>
            <th>Channel</th>
            <th>Recipients</th>
            <th>Count</th>
            <th>Message</th>
            <th>Status</th>
          </tr>
        </thead>
        <tbody>
          <tr>
            <td>2026-03-15 10:30</td>
            <td>Portal</td>
            <td>All 30 students</td>
            <td>30</td>
            <td>Mid-2 exam schedule released...</td>
            <td><span class="pill pill-success">Sent</span></td>
          </tr>
        </tbody>
      </table>
    </div>
  `;

  // Channel selection
  document.querySelectorAll('.channel-btn').forEach(btn => {
    btn.addEventListener('click', () => {
      document.querySelectorAll('.channel-btn').forEach(b => b.classList.remove('active'));
      btn.classList.add('active');
    });
  });
}

function sendBroadcastMessage() {
  alert('Message sent successfully');
}

// ==========================================
// COUNCILLOR — LEAVE APPROVALS
// ==========================================

function renderCouncillorLeaves(el) {
  const leaves = ROLE_DATA.councillor.leavePending;

  el.innerHTML = `
    <div class="page-header">
      <h2>✓ Leave Approvals</h2>
    </div>

    ${leaves.map((l, idx) => `
      <div class="card" style="margin-bottom: 12px;">
        <div style="display: flex; justify-content: space-between; align-items: center; margin-bottom: 12px;">
          <div>
            <div style="font-weight: 600;">${l.student}</div>
            <div style="font-size: 0.875rem; color: var(--txt-2);">Submitted: ${l.submitted}</div>
          </div>
          <span class="pill pill-warning">${l.status}</span>
        </div>
        <div style="background: var(--surf-2); padding: 12px; border-radius: 8px; margin-bottom: 12px;">
          <div style="font-size: 0.875rem;"><strong>Dates:</strong> ${l.dates}</div>
          <div style="font-size: 0.875rem;"><strong>Reason:</strong> ${l.reason}</div>
        </div>
        <div style="display: flex; flex-direction: column; gap: 12px;">
          <div>
            <label style="display: block; font-size: 0.75rem; font-weight: 600; color: var(--txt-3); margin-bottom: 4px;">Optional Note</label>
            <textarea placeholder="Add a note..." class="form-input" style="min-height: 60px; font-size: 0.875rem;"></textarea>
          </div>
          <div style="display: flex; gap: 8px;">
            <button class="btn-outline" style="color: #059669; border-color: #059669;" onclick="approveLeave('${l.id}')">✓ Approve</button>
            <button class="btn-outline" style="color: #dc2626; border-color: #dc2626;" onclick="rejectLeave('${l.id}')">✗ Reject</button>
          </div>
        </div>
      </div>
    `).join('')}
  `;
}

function approveLeave(leafId) {
  alert('Leave approved');
}

function rejectLeave(leafId) {
  alert('Leave rejected');
}
