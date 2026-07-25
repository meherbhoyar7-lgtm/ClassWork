// ==========================================
// PAGES 1 — Dashboard, Attendance, Marks, Fees
// ==========================================

// ==========================================
// STUDENT DASHBOARD
// ==========================================

function renderStudentDashboard(el) {
  const att = MOCK_DATA.attendance;
  const marks = MOCK_DATA.marks;
  const hasBelowMinAttendance = att.data.some(s => s.percentage < 75);

  let alertBanner = '';
  if (hasBelowMinAttendance) {
    const below = att.data.filter(s => s.percentage < 75);
    alertBanner = `
      <div class="alert-banner alert-danger slide-in">
        <span>⚠️ Attendance Alert: ${below.length} subject(s) below 75% minimum</span>
      </div>
    `;
  }

  const kpiCards = `
    <div class="kpi-grid">
      <div class="kpi-card cursor-pointer" onclick="navigateTo('attendance')">
        <div class="kpi-top">
          <div class="kpi-sparkline">${sparklineChart(att.data.map(s => s.percentage))}</div>
        </div>
        <div class="kpi-value" style="color: ${att.overall >= 75 ? '#059669' : att.overall >= 65 ? '#d97706' : '#dc2626'}">
          ${att.overall}%
        </div>
        <div class="kpi-delta ${att.overall >= 75 ? 'delta-success' : 'delta-danger'}">
          ${att.overall >= 75 ? '✓ Above min' : '⚠ Below 75%'}
        </div>
        <div class="kpi-label">Overall Attendance</div>
        <div class="kpi-sub">${att.data.filter(s => s.percentage < 75).length} subject(s) need attention</div>
      </div>

      <div class="kpi-card cursor-pointer" onclick="navigateTo('marks')">
        <div class="kpi-top">
          <div class="kpi-sparkline">${sparklineChart(MOCK_DATA.marks.data.map(s => s.mid1))}</div>
        </div>
        <div class="kpi-value" style="color: ${marks.mid1Avg >= 70 ? '#059669' : '#d97706'}">
          ${marks.mid1Avg}%
        </div>
        <div class="kpi-delta ${marks.mid1Avg >= 70 ? 'delta-success' : 'delta-warning'}">
          ${marks.mid1Avg >= 70 ? '↑ Good' : '↓ Needs work'}
        </div>
        <div class="kpi-label">Mid-1 Average</div>
        <div class="kpi-sub">Class avg: ${marks.classAvg}%</div>
      </div>

      <div class="kpi-card cursor-pointer" onclick="navigateTo('fees')">
        <div class="kpi-value" style="color: ${calculateTotalDue() === 0 ? '#059669' : calculateTotalDue() > 20000 ? '#dc2626' : '#d97706'}">
          ₹${calculateTotalDue()}
        </div>
        <div class="kpi-delta ${calculateTotalDue() === 0 ? 'delta-success' : 'delta-danger'}">
          ${calculateTotalDue() === 0 ? '✓ Paid' : '⚠ Due'}
        </div>
        <div class="kpi-label">Tuition Balance</div>
        <div class="kpi-sub">Due ${MOCK_DATA.fees[0].due}</div>
      </div>

      <div class="kpi-card cursor-pointer" onclick="navigateTo('wallet')">
        <div class="kpi-value" style="color: #059669">Paid ✓</div>
        <div class="kpi-delta delta-success">✓ Clear</div>
        <div class="kpi-label">Hostel Fee</div>
        <div class="kpi-sub">No outstanding dues</div>
      </div>
    </div>
  `;

  const attendanceCard = `
    <div class="card">
      <h3>📋 Attendance Overview</h3>
      <div class="attendance-overview">
        <div class="ring-chart-container">
          ${ringChart(att.overall, 90)}
          <div class="ring-legend">
            ${att.data.filter(s => s.percentage < 75).length} subject(s) below 75%<br>
            ${att.data.filter(s => s.percentage < 75).map(s => s.code).join(', ')}
          </div>
        </div>
        <div class="attendance-subjects">
          ${att.data.map(s => `
            <div class="attendance-row">
              <div class="subject-info">
                <div class="subject-name">${s.name}</div>
                <div class="subject-code">${s.code}</div>
              </div>
              <div class="attendance-stats">
                <span>${s.attended}/${s.total}</span>
                <span class="pill ${s.percentage >= 75 ? 'pill-success' : s.percentage >= 65 ? 'pill-warning' : 'pill-danger'}">${s.percentage}%</span>
              </div>
              <div class="progress-bar">
                <div class="progress" style="width: ${s.percentage}%; background: linear-gradient(90deg, #6366f1, #8b5cf6);"></div>
              </div>
              ${s.percentage < 75 ? '<span class="alert-icon">⚠</span>' : ''}
            </div>
          `).join('')}
        </div>
      </div>
    </div>
  `;

  const marksCard = `
    <div class="card">
      <h3>📊 Mid-1 Marks</h3>
      <div class="marks-overview">
        <div class="ring-chart-container">
          ${ringChart(marks.mid1Avg, 72)}
        </div>
        <div class="marks-list">
          ${marks.data.map(s => `
            <div class="marks-row">
              <div class="subject-info">
                <div class="subject-name">${s.name}</div>
                <div class="subject-code">${s.code}</div>
              </div>
              <div class="marks-value" style="color: ${s.mid1 >= 21 ? '#059669' : s.mid1 >= 15 ? '#d97706' : '#dc2626'}">
                <span class="marks-main">${s.mid1}</span><span class="marks-max">/30</span>
              </div>
              <div class="progress-bar">
                <div class="progress" style="width: ${(s.mid1/30)*100}%; background: linear-gradient(90deg, #6366f1, #8b5cf6);"></div>
              </div>
            </div>
          `).join('')}
        </div>
      </div>
    </div>
  `;

  const bottomGrid = `
    <div class="grid-2">
      <div class="card">
        <div class="card-header">
          <h3>🔔 Notifications</h3>
          <button class="link-btn" onclick="navigateTo('notifications')">All</button>
        </div>
        <div class="notifications-preview">
          ${MOCK_DATA.notifications.slice(0, 4).map(n => `
            <div class="notif-item ${n.read ? '' : 'unread'}">
              <span class="notif-dot" style="background: ${getNotifColor(n.type)};"></span>
              <div>
                <div class="notif-title">${n.title}</div>
                <div class="notif-message">${n.message.substring(0, 100)}...</div>
                <div class="notif-meta">${n.time} · ${n.category}</div>
              </div>
            </div>
          `).join('')}
        </div>
      </div>

      <div class="card">
        <h3>⚡ Quick Access</h3>
        <div class="quick-access-grid">
          <button class="quick-btn" onclick="navigateTo('chat')">
            <span class="quick-icon">💬</span><span>Chat</span>
          </button>
          <button class="quick-btn" onclick="navigateTo('wallet')">
            <span class="quick-icon">👛</span><span>Wallet</span>
          </button>
          <button class="quick-btn" onclick="navigateTo('leave')">
            <span class="quick-icon">📄</span><span>Leave</span>
          </button>
          <button class="quick-btn" onclick="navigateTo('grievance')">
            <span class="quick-icon">⚠️</span><span>Grievance</span>
          </button>
          <button class="quick-btn" onclick="navigateTo('remarks')">
            <span class="quick-icon">📝</span><span>Remarks</span>
          </button>
          <button class="quick-btn" onclick="navigateTo('profile')">
            <span class="quick-icon">👤</span><span>Profile</span>
          </button>
        </div>
      </div>
    </div>
  `;

  el.innerHTML = `
    ${alertBanner}
    <div class="page-header">
      <h2>Welcome back, ${MOCK_DATA.student.name.split(' ')[0]} 👋</h2>
      <p>${MOCK_DATA.student.branch} · Sem ${MOCK_DATA.student.semester} · Section ${MOCK_DATA.student.section} · Roll ${MOCK_DATA.student.rollNumber}</p>
    </div>
    ${kpiCards}
    <div class="grid-2">
      ${attendanceCard}
      ${marksCard}
    </div>
    ${bottomGrid}
  `;
}

// ==========================================
// PARENT DASHBOARD
// ==========================================

function renderParentDashboard(el) {
  const att = MOCK_DATA.attendance;
  const marks = MOCK_DATA.marks;
  const student = MOCK_DATA.student;
  const hasBelowMinAttendance = att.data.some(s => s.percentage < 75);

  let alertBanner = '';
  if (hasBelowMinAttendance) {
    alertBanner = `
      <div class="alert-banner alert-danger slide-in">
        <span>⚠️ Attendance Alert: Ward's attendance below 75% in some subjects</span>
        <a href="#" onclick="event.preventDefault(); navigateTo('p-chat')" style="color: #fff; text-decoration: underline; margin-left: 8px;">[Contact councillor →]</a>
      </div>
    `;
  }

  const wardBanner = `
    <div class="ward-banner">
      <div class="ward-avatar" style="background: linear-gradient(135deg, #6366f1, #8b5cf6); width: 52px; height: 52px; border-radius: 50%; display: flex; align-items: center; justify-content: center; color: white; font-weight: bold; font-size: 1.25rem;">
        ${student.name.split(' ').map(n => n[0]).join('')}
      </div>
      <div class="ward-info">
        <div class="ward-name">${student.name}</div>
        <div class="ward-meta">${student.branch} · Sem ${student.semester} · Sec ${student.section} · Roll ${student.rollNumber}</div>
      </div>
      <div class="ward-stats">
        <div class="stat-chip">
          <div class="stat-label">CGPA</div>
          <div class="stat-value">${student.cgpa}</div>
        </div>
        <div class="stat-chip">
          <div class="stat-label">Next Exam</div>
          <div class="stat-value">21d</div>
        </div>
        <div class="stat-chip" style="cursor: pointer;" onclick="navigateTo('p-chat')">
          <div class="stat-label">Councillor</div>
          <div class="stat-value">🟢 Online</div>
        </div>
      </div>
    </div>
  `;

  const kpiCards = `
    <div class="kpi-grid">
      <div class="kpi-card cursor-pointer" onclick="navigateTo('p-attendance')">
        <div class="kpi-top">
          <div style="width: 46px; height: 46px; margin-left: auto;">
            ${ringChart(att.overall, 46)}
          </div>
        </div>
        <div class="kpi-value" style="color: ${att.overall >= 75 ? '#0284c7' : '#dc2626'}">
          ${att.overall}%
        </div>
        <div class="kpi-delta ${att.overall >= 75 ? 'delta-success' : 'delta-danger'}">
          ${att.overall >= 75 ? 'Safe' : '⚠ Risk'}
        </div>
        <div class="kpi-label">Ward's Attendance</div>
        <div class="kpi-sub">${att.data.filter(s => s.percentage < 75).length} subject(s) below min</div>
      </div>

      <div class="kpi-card cursor-pointer" onclick="navigateTo('p-marks')">
        <div class="kpi-top">
          <div style="width: 46px; height: 46px; margin-left: auto;">
            ${ringChart(marks.mid1Avg, 46)}
          </div>
        </div>
        <div class="kpi-value" style="color: ${marks.mid1Avg >= 70 ? '#059669' : '#d97706'}">
          ${marks.mid1Avg}%
        </div>
        <div class="kpi-delta ${marks.mid1Avg >= 70 ? 'delta-success' : 'delta-warning'}">
          ${marks.mid1Avg >= 70 ? '↑ Good' : '↓ Watch'}
        </div>
        <div class="kpi-label">Mid-1 Performance</div>
        <div class="kpi-sub">Class avg: ${marks.classAvg}%</div>
      </div>

      <div class="kpi-card cursor-pointer" onclick="navigateTo('p-fees')">
        <div class="kpi-value" style="color: ${calculateTotalDue() === 0 ? '#059669' : '#dc2626'}">
          ₹${calculateTotalDue()}
        </div>
        <div class="kpi-delta ${calculateTotalDue() === 0 ? 'delta-success' : 'delta-danger'}">
          ${calculateTotalDue() === 0 ? 'Paid' : 'Pending'}
        </div>
        <div class="kpi-label">Tuition Due</div>
        <div class="kpi-sub">Due ${MOCK_DATA.fees[0].due}</div>
      </div>

      <div class="kpi-card cursor-pointer" onclick="navigateTo('wallet')">
        <div class="kpi-value" style="color: #0284c7">
          ₹${MOCK_DATA.wallet.tuition.saved + MOCK_DATA.wallet.hostel.saved}
        </div>
        <div class="kpi-delta delta-info">↑ Active</div>
        <div class="kpi-label">Sem 5 Savings</div>
        <div class="kpi-sub">Wallet installments</div>
      </div>
    </div>
  `;

  const feeWalletCard = `
    <div class="card">
      <div class="card-header">
        <h3>💰 Fee & Wallet Status</h3>
        <button class="link-btn" onclick="navigateTo('p-fees')">Details</button>
      </div>
      
      <div class="fee-section">
        <div class="fee-section-header">Tuition Fee (Sem 4)</div>
        <div class="fee-progress">
          <div class="fee-bar">
            <div class="fee-paid" style="width: 59%; background: linear-gradient(90deg, #059669, #10b981);"></div>
            <div class="fee-pending" style="width: 41%; background: linear-gradient(90deg, #dc2626, #ef4444);"></div>
          </div>
          <div class="fee-labels">
            <span style="color: #059669;">₹32,600 paid</span>
            <span style="color: #dc2626;">₹22,400 remaining</span>
          </div>
        </div>
      </div>

      <div class="fee-section" style="background: var(--surf-2); padding: 16px; border-radius: 8px; margin-top: 12px;">
        <div class="fee-section-header">👛 KL Wallet — Sem 5 Savings</div>
        
        <div class="wallet-mini">
          <div class="wallet-row">
            <span>Tuition</span>
            <span>₹${MOCK_DATA.wallet.tuition.saved} / ₹${MOCK_DATA.wallet.tuition.target}</span>
          </div>
          <div class="progress-bar" style="height: 7px;">
            <div class="progress" style="width: ${(MOCK_DATA.wallet.tuition.saved/MOCK_DATA.wallet.tuition.target)*100}%; background: linear-gradient(90deg, #0284c7, #06b6d4);"></div>
          </div>
        </div>

        <div class="wallet-mini" style="margin-top: 8px;">
          <div class="wallet-row">
            <span>Hostel</span>
            <span>₹${MOCK_DATA.wallet.hostel.saved} / ₹${MOCK_DATA.wallet.hostel.target}</span>
          </div>
          <div class="progress-bar" style="height: 7px;">
            <div class="progress" style="width: ${(MOCK_DATA.wallet.hostel.saved/MOCK_DATA.wallet.hostel.target)*100}%; background: linear-gradient(90deg, #14b8a6, #2dd4bf);"></div>
          </div>
        </div>

        <button class="btn-outline" style="width: 100%; margin-top: 12px;" onclick="navigateTo('wallet')">+ Add money to wallet</button>
      </div>
    </div>
  `;

  const subjectAttendanceCard = `
    <div class="card">
      <div class="card-header">
        <h3>📋 Subject Attendance</h3>
        <button class="link-btn" onclick="navigateTo('p-attendance')">Full Report</button>
      </div>
      ${att.data.map(s => `
        <div class="attendance-row">
          <div class="subject-info">
            <div class="subject-name">${s.name}</div>
            <div class="subject-code">${s.code}</div>
          </div>
          <div class="attendance-stats">
            <span>${s.attended}/${s.total}</span>
            <span class="pill ${s.percentage >= 75 ? 'pill-success' : s.percentage >= 65 ? 'pill-warning' : 'pill-danger'}">${s.percentage}%</span>
          </div>
          <div class="progress-bar">
            <div class="progress" style="width: ${s.percentage}%; background: linear-gradient(90deg, #6366f1, #8b5cf6);"></div>
          </div>
          ${s.percentage < 75 ? `<div class="hint" style="color: #d97706; font-size: 0.75rem; margin-top: 4px;">Need ${Math.ceil((0.75 * s.total - s.attended) / 0.25)} more classes to reach 75%</div>` : ''}
        </div>
      `).join('')}
    </div>
  `;

  const bottomGrid = `
    <div class="grid-2">
      <div class="card">
        <div class="card-header">
          <h3>👨‍🏫 Assigned Councillor</h3>
          <button class="btn-primary" style="padding: 6px 12px; font-size: 0.875rem;" onclick="navigateTo('p-chat')">Open Chat →</button>
        </div>
        <div style="display: flex; gap: 12px; align-items: center; margin-bottom: 12px;">
          <div class="avatar" style="width: 46px; height: 46px; background: linear-gradient(135deg, #6366f1, #8b5cf6); border-radius: 50%; display: flex; align-items: center; justify-content: center; color: white; font-weight: bold;">SR</div>
          <div>
            <div style="font-weight: 600;">${ROLE_DATA.councillor.name}</div>
            <div style="font-size: 0.875rem; color: var(--txt-2);">${ROLE_DATA.councillor.department}</div>
            <div style="font-size: 0.75rem; color: var(--txt-3);">🟢 Online now · ${ROLE_DATA.councillor.cabin}</div>
          </div>
        </div>
        <div style="display: grid; grid-template-columns: 1fr 1fr; gap: 8px; margin-bottom: 12px;">
          <a href="tel:${ROLE_DATA.councillor.phone}" class="contact-tile">📞 Call</a>
          <a href="mailto:${ROLE_DATA.councillor.email}" class="contact-tile">📧 Email</a>
        </div>
        <div style="border-top: 1px solid var(--border); padding-top: 12px;">
          <div style="font-size: 0.75rem; font-weight: 600; color: var(--txt-3); text-transform: uppercase; margin-bottom: 6px;">Recent message</div>
          <div style="background: var(--surf-2); padding: 8px; border-radius: 8px; font-size: 0.875rem;">
            <div style="font-weight: 600; margin-bottom: 4px;">Dr. Ramesh</div>
            <div style="color: var(--txt-2);">"Excellent progress on assignments. Keep it up!"</div>
          </div>
        </div>
      </div>

      <div class="card">
        <div class="card-header">
          <h3>📢 University Updates</h3>
          <button class="link-btn" onclick="navigateTo('p-notifications')">All</button>
        </div>
        ${MOCK_DATA.notifications.slice(0, 5).map(n => `
          <div class="notif-item" style="padding: 8px 0; border-bottom: 1px solid var(--border);">
            <span class="notif-dot" style="background: ${getNotifColor(n.type)};"></span>
            <div>
              <div class="notif-title">${n.title}</div>
              <div class="notif-message" style="font-size: 0.875rem;">${n.message.substring(0, 80)}...</div>
            </div>
          </div>
        `).join('')}
        <button class="btn-outline" style="width: 100%; margin-top: 12px;">📄 Submit leave request for your ward</button>
      </div>
    </div>
  `;

  el.innerHTML = `
    ${alertBanner}
    ${wardBanner}
    ${kpiCards}
    <div class="grid-2">
      ${feeWalletCard}
      ${subjectAttendanceCard}
    </div>
    ${bottomGrid}
  `;
}

// ==========================================
// ATTENDANCE PAGE (Student & Parent)
// ==========================================

function renderAttendancePage(el, role) {
  const att = MOCK_DATA.attendance;
  const rolePrefix = role === 'parent' ? 'p-' : '';

  el.innerHTML = `
    <div class="page-header">
      <h2>📋 Subject-wise Attendance</h2>
      <p>Semester ${MOCK_DATA.student.semester}</p>
    </div>

    <div style="display: flex; justify-content: space-between; align-items: center; margin-bottom: 20px;">
      <select class="form-input" style="max-width: 200px;">
        <option>Overall</option>
        <option>March 2026</option>
        <option>Feb 2026</option>
        <option>Jan 2026</option>
      </select>
      <div style="display: flex; align-items: center; gap: 20px;">
        <div style="width: 60px; height: 60px;">
          ${ringChart(att.overall, 60)}
        </div>
        <div>
          <div style="font-size: 1.5rem; font-weight: 700;">${att.overall}%</div>
          <div style="font-size: 0.875rem; color: var(--txt-2);">Min: 75%</div>
        </div>
      </div>
    </div>

    <div class="card">
      ${att.data.map(s => `
        <div class="attendance-row" style="border-bottom: 1px solid var(--border); padding: 16px 0;">
          <div class="subject-info">
            <div class="subject-name">${s.name}</div>
            <div class="subject-code">${s.code}</div>
          </div>
          <div class="attendance-stats">
            <span>${s.attended}/${s.total}</span>
            <span class="pill ${s.percentage >= 75 ? 'pill-success' : s.percentage >= 65 ? 'pill-warning' : 'pill-danger'}">${s.percentage}%</span>
          </div>
          <div class="progress-bar">
            <div class="progress" style="width: ${s.percentage}%; background: linear-gradient(90deg, #6366f1, #8b5cf6);"></div>
          </div>
          ${s.percentage < 75 ? `<div style="font-size: 0.75rem; color: #d97706; text-align: right;">Need ${Math.ceil((0.75 * s.total - s.attended) / 0.25)} more consecutive classes to reach 75%</div>` : '<div style="font-size: 0.75rem; color: #059669;">✓ Safe</div>'}
        </div>
      `).join('')}
    </div>
  `;
}

// ==========================================
// MARKS PAGE (Student & Parent)
// ==========================================

function renderMarksPage(el, role) {
  const marks = MOCK_DATA.marks;

  let kpiCards = `
    <div class="kpi-grid">
      <div class="kpi-card">
        <div class="kpi-value" style="color: #059669;">${marks.mid1Avg}%</div>
        <div class="kpi-label">Mid-1 Average</div>
      </div>
      <div class="kpi-card">
        <div class="kpi-value" style="color: #0284c7;">${marks.cgpa}</div>
        <div class="kpi-label">Current CGPA</div>
      </div>
      <div class="kpi-card">
        <div class="kpi-value" style="color: #059669;">OS — 23/30</div>
        <div class="kpi-label">Best Subject</div>
      </div>
      <div class="kpi-card">
        <div class="kpi-value" style="color: #d97706;">CN — 17/30</div>
        <div class="kpi-label">Needs Focus</div>
      </div>
    </div>
  `;

  const scoreTable = `
    <div class="card">
      <table class="data-table">
        <thead>
          <tr>
            <th>Subject</th>
            <th>Mid-1 (/30)</th>
            <th>Mid-2 (/30)</th>
            <th>Internal (/40)</th>
            <th>Final (/100)</th>
            <th>Grade</th>
          </tr>
        </thead>
        <tbody>
          ${marks.data.map(s => `
            <tr>
              <td>
                <div style="font-weight: 600;">${s.name}</div>
                <div style="font-size: 0.75rem; color: var(--txt-3); font-family: var(--font-mono);">${s.code}</div>
              </td>
              <td>
                <span style="color: ${s.mid1 >= 21 ? '#059669' : s.mid1 >= 15 ? '#d97706' : '#dc2626'}; font-weight: 600;">${s.mid1}</span>
                <span style="color: var(--txt-3); font-size: 0.875rem;">/30</span>
              </td>
              <td>—</td>
              <td>
                <span style="color: ${s.internal >= 28 ? '#059669' : s.internal >= 20 ? '#d97706' : '#dc2626'}; font-weight: 600;">${s.internal}</span>
                <span style="color: var(--txt-3); font-size: 0.875rem;">/40</span>
              </td>
              <td>—</td>
              <td>
                <span class="pill pill-grade" style="background: ${getGradeColor(s.grade)}; color: white;">${s.grade}</span>
              </td>
            </tr>
          `).join('')}
        </tbody>
      </table>
    </div>
  `;

  const upcomingExams = `
    <div class="card">
      <h3>📅 Upcoming Exams</h3>
      <div style="display: grid; grid-template-columns: repeat(auto-fit, minmax(200px, 1fr)); gap: 16px;">
        ${MOCK_DATA.exams.map(e => `
          <div style="border: 1px solid var(--border); border-radius: 8px; padding: 12px;">
            <div style="text-align: center; margin-bottom: 8px;">
              <div style="display: inline-block; background: var(--brand); color: white; padding: 8px 12px; border-radius: 6px; font-weight: 600;">
                ${new Date(e.startDate).toLocaleDateString('en-US', {month: 'short', day: '2-digit'})}
              </div>
            </div>
            <div style="font-weight: 600; text-align: center; margin-bottom: 4px;">${e.name}</div>
            <div style="font-size: 0.875rem; color: var(--txt-2); text-align: center;">${e.startDate} to ${e.endDate}</div>
            <div style="text-align: center; margin-top: 8px;">
              <span class="pill pill-info" style="background: #0284c7; color: white;">${e.status}</span>
            </div>
          </div>
        `).join('')}
      </div>
    </div>
  `;

  el.innerHTML = `
    <div class="page-header">
      <h2>📈 Marks & Performance</h2>
    </div>
    ${kpiCards}
    ${scoreTable}
    ${upcomingExams}
  `;
}

// ==========================================
// FEE STATUS PAGE (Student & Parent)
// ==========================================

function renderFeeStatusPage(el, role) {
  const fees = MOCK_DATA.fees;
  const totalPaid = fees.reduce((sum, f) => sum + f.paid, 0);
  const totalBalance = fees.reduce((sum, f) => sum + f.balance, 0);
  const tuitionFee = fees[0];

  const kpiCards = `
    <div class="kpi-grid">
      <div class="kpi-card">
        <div class="kpi-value" style="color: #059669;">₹${totalPaid}</div>
        <div class="kpi-label">Total Paid</div>
      </div>
      <div class="kpi-card">
        <div class="kpi-value" style="color: ${totalBalance > 0 ? '#dc2626' : '#059669'};">₹${totalBalance}</div>
        <div class="kpi-label">Total Balance</div>
      </div>
      <div class="kpi-card">
        <div class="kpi-value">${tuitionFee.due}</div>
        <div class="kpi-label">Next Due Date</div>
      </div>
    </div>
  `;

  const feeTable = `
    <div class="card">
      <table class="data-table">
        <thead>
          <tr>
            <th>Fee Type</th>
            <th>Total</th>
            <th>Paid</th>
            <th>Balance</th>
            <th>Progress</th>
            <th>Due Date</th>
            <th>Status</th>
          </tr>
        </thead>
        <tbody>
          ${fees.map(f => {
            const percent = Math.round((f.paid / f.total) * 100);
            return `
              <tr>
                <td>${f.type}</td>
                <td>₹${f.total}</td>
                <td style="color: #059669; font-weight: 600;">₹${f.paid}</td>
                <td style="color: ${f.balance > 0 ? '#dc2626' : 'var(--txt-3)'};">${f.balance > 0 ? '₹' + f.balance : '—'}</td>
                <td>
                  <div class="progress-bar" style="width: 80px;">
                    <div class="progress" style="width: ${percent}%;"></div>
                  </div>
                  <div style="font-size: 0.75rem; margin-top: 4px;">${percent}% paid</div>
                </td>
                <td>${f.due}</td>
                <td><span class="pill ${f.status === 'Paid' ? 'pill-success' : f.status === 'Partially Paid' ? 'pill-warning' : 'pill-danger'}">${f.status}</span></td>
              </tr>
            `;
          }).join('')}
        </tbody>
      </table>
    </div>
  `;

  const paymentHistory = `
    <div class="card">
      <h3>📜 Payment History</h3>
      ${MOCK_DATA.paymentHistory.map(p => `
        <div style="display: flex; justify-content: space-between; align-items: center; padding: 12px 0; border-bottom: 1px solid var(--border);">
          <div>
            <div style="font-weight: 600;">${p.description}</div>
            <div style="font-size: 0.875rem; color: var(--txt-2);">${p.date} · ${p.mode} · <span style="font-family: var(--font-mono);">${p.receiptNo}</span></div>
          </div>
          <div style="color: #059669; font-weight: 600; text-align: right;">₹${p.amount}</div>
        </div>
      `).join('')}
    </div>
  `;

  el.innerHTML = `
    <div class="page-header">
      <h2>💳 Fee Status & Payment History</h2>
    </div>
    ${kpiCards}
    ${feeTable}
    ${paymentHistory}
  `;
}

// ==========================================
// HELPER FUNCTIONS
// ==========================================

function calculateTotalDue() {
  return MOCK_DATA.fees.reduce((sum, f) => sum + f.balance, 0);
}

function getNotifColor(type) {
  const colors = {
    'urgent': '#dc2626',
    'fee': '#d97706',
    'marks': '#059669',
    'general': '#0284c7'
  };
  return colors[type] || '#0284c7';
}

function getGradeColor(grade) {
  const colors = {
    'A+': '#059669',
    'A': '#059669',
    'B+': '#14b8a6',
    'B': '#0284c7',
    'C': '#d97706',
    'D': '#dc2626',
    'F': '#dc2626'
  };
  return colors[grade] || '#94a3b8';
}

function sparklineChart(data) {
  if (!data || data.length === 0) return '';
  
  const width = 80, height = 34;
  const padding = 4;
  const innerWidth = width - padding * 2;
  const innerHeight = height - padding * 2;

  const min = Math.min(...data);
  const max = Math.max(...data);
  const range = max - min || 1;

  const points = data.map((d, i) => {
    const x = (i / (data.length - 1 || 1)) * innerWidth + padding;
    const y = height - ((d - min) / range * innerHeight + padding);
    return `${x},${y}`;
  }).join(' ');

  const fillPoints = `${padding},${height} ${points} ${width - padding},${height}`;

  return `<svg width="${width}" height="${height}" viewBox="0 0 ${width} ${height}" style="overflow: visible;">
    <polyline points="${fillPoints}" fill="url(#sparkGradient)" stroke="none" />
    <polyline points="${points}" stroke="#6366f1" stroke-width="2" fill="none" stroke-linecap="round" stroke-linejoin="round" />
    <circle cx="${parseFloat(points.split(' ').pop().split(',')[0])}" cy="${parseFloat(points.split(' ').pop().split(',')[1])}" r="2" fill="#6366f1" />
    <defs>
      <linearGradient id="sparkGradient" x1="0%" y1="0%" x2="0%" y2="100%">
        <stop offset="0%" style="stop-color:#6366f1;stop-opacity:0.3" />
        <stop offset="100%" style="stop-color:#6366f1;stop-opacity:0" />
      </linearGradient>
    </defs>
  </svg>`;
}

function ringChart(percentage, size = 90) {
  const circumference = 2 * Math.PI * (size / 2 - 4);
  const offset = circumference * (1 - percentage / 100);

  return `<svg width="${size}" height="${size}" viewBox="0 0 ${size} ${size}" style="transform: rotate(-90deg);">
    <circle cx="${size/2}" cy="${size/2}" r="${size/2 - 4}" fill="none" stroke="var(--border)" stroke-width="4" />
    <circle cx="${size/2}" cy="${size/2}" r="${size/2 - 4}" fill="none" stroke="#6366f1" stroke-width="4"
      stroke-dasharray="${circumference}" stroke-dashoffset="${offset}"
      style="transition: stroke-dashoffset 0.8s ease; stroke-linecap: round;" />
    <text x="${size/2}" y="${size/2}" text-anchor="middle" dy="0.3em" font-size="${size/3}" font-weight="700" fill="var(--txt-1)" style="transform: rotate(90deg); transform-origin: ${size/2}px ${size/2}px;">
      ${percentage}%
    </text>
  </svg>`;
}
