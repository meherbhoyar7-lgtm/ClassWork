// ==========================================
// PRINCIPAL/ADMIN PAGES
// ==========================================

// ==========================================
// PRINCIPAL — UNIVERSITY OVERVIEW
// ==========================================

function renderPrincipalOverview(el) {
  const stats = ROLE_DATA.principal.stats;
  const collections = ROLE_DATA.principal.collections;
  const branches = ROLE_DATA.principal.branches;

  const kpiCards = `
    <div class="kpi-grid">
      <div class="kpi-card">
        <div class="kpi-value" style="color: #0284c7;">${stats.totalStudents}</div>
        <div class="kpi-label">Total Students</div>
      </div>
      <div class="kpi-card">
        <div class="kpi-value" style="color: #d97706;">${stats.attendanceAlerts}</div>
        <div class="kpi-delta delta-warning">Alerts</div>
        <div class="kpi-label">Attendance Alerts</div>
      </div>
      <div class="kpi-card cursor-pointer" onclick="navigateTo('pr-grievances')">
        <div class="kpi-value" style="color: #dc2626;">${stats.openGrievances}</div>
        <div class="kpi-delta delta-danger">Open</div>
        <div class="kpi-label">Grievances</div>
      </div>
      <div class="kpi-card">
        <div class="kpi-value" style="color: #059669;">₹${(collections.walletTotal / 1000000).toFixed(1)}M</div>
        <div class="kpi-delta delta-success">Active</div>
        <div class="kpi-label">Wallet Savings</div>
      </div>
    </div>
  `;

  const feeCollectionSection = `
    <div class="card">
      <h3>💰 Fee Collection Overview</h3>
      
      ${collections.categories.map(cat => `
        <div style="margin-bottom: 20px;">
          <div style="display: flex; justify-content: space-between; margin-bottom: 8px;">
            <span style="font-weight: 600;">${cat.name}</span>
            <span style="color: var(--txt-2);">₹${cat.collected} of ₹${cat.collected + cat.outstanding}</span>
          </div>
          <div class="progress-bar" style="height: 11px;">
            <div class="progress" style="width: ${cat.rate}%; background: ${cat.rate >= 80 ? '#059669' : cat.rate >= 60 ? '#d97706' : '#dc2626'};"></div>
          </div>
          <div style="display: flex; justify-content: space-between; margin-top: 4px; font-size: 0.875rem; color: var(--txt-2);">
            <span>₹${cat.collected} collected (${cat.rate}%)</span>
            <span>₹${cat.outstanding} outstanding (${100 - cat.rate}%)</span>
          </div>
        </div>
      `).join('')}

      <div style="display: grid; grid-template-columns: repeat(auto-fit, minmax(180px, 1fr)); gap: 12px; margin-top: 20px; padding-top: 20px; border-top: 1px solid var(--border);">
        <div style="text-align: center;">
          <div style="font-size: 0.875rem; color: var(--txt-3); margin-bottom: 4px;">Total Collected</div>
          <div style="font-size: 1.5rem; font-weight: 700; color: #059669;">₹${(collections.totalCollected / 1000000).toFixed(1)}M</div>
        </div>
        <div style="text-align: center;">
          <div style="font-size: 0.875rem; color: var(--txt-3); margin-bottom: 4px;">Total Outstanding</div>
          <div style="font-size: 1.5rem; font-weight: 700; color: #dc2626;">₹${(collections.totalOutstanding / 1000000).toFixed(1)}M</div>
        </div>
        <div style="text-align: center;">
          <div style="font-size: 0.875rem; color: var(--txt-3); margin-bottom: 4px;">KL Wallet Total</div>
          <div style="font-size: 1.5rem; font-weight: 700; color: #0284c7;">₹${(collections.walletTotal / 1000000).toFixed(2)}M</div>
        </div>
        <div style="text-align: center;">
          <div style="font-size: 0.875rem; color: var(--txt-3); margin-bottom: 4px;">Students with Dues</div>
          <div style="font-size: 1.5rem; font-weight: 700; color: #d97706;">1,245</div>
        </div>
      </div>
    </div>
  `;

  const branchTable = `
    <div class="card">
      <h3>🏢 Branch-wise Fee Collection</h3>
      <table class="data-table">
        <thead>
          <tr>
            <th>Branch</th>
            <th>Students</th>
            <th>Attendance %</th>
            <th>Collection Rate</th>
            <th>Status</th>
          </tr>
        </thead>
        <tbody>
          ${branches.map(b => `
            <tr>
              <td style="font-weight: 600;">${b.name}</td>
              <td>${b.students}</td>
              <td>
                <span class="pill ${b.attendance >= 80 ? 'pill-success' : b.attendance >= 70 ? 'pill-warning' : 'pill-danger'}">
                  ${b.attendance}%
                </span>
              </td>
              <td>
                <div style="display: flex; align-items: center; gap: 8px;">
                  <div class="progress-bar" style="flex: 1; min-width: 80px;">
                    <div class="progress" style="width: ${b.feeCollection}%;"></div>
                  </div>
                  <span style="font-size: 0.875rem; font-weight: 600;">${b.feeCollection}%</span>
                </div>
              </td>
              <td>
                <span class="pill ${b.feeCollection >= 85 ? 'pill-success' : b.feeCollection >= 70 ? 'pill-warning' : 'pill-danger'}">
                  ${b.feeCollection >= 85 ? '✓ Good' : b.feeCollection >= 70 ? '⚠ Watch' : '✗ Low'}
                </span>
              </td>
            </tr>
          `).join('')}
        </tbody>
      </table>
    </div>
  `;

  el.innerHTML = `
    <div class="page-header">
      <h2>📊 University Overview</h2>
      <p>${ROLE_DATA.principal.name} · ${ROLE_DATA.principal.title}</p>
    </div>
    ${kpiCards}
    ${feeCollectionSection}
    ${branchTable}
  `;
}

// ==========================================
// PRINCIPAL — BROADCAST MESSAGE
// ==========================================

function renderBroadcastMessage(el) {
  el.innerHTML = `
    <div class="page-header">
      <h2>📢 Broadcast Message</h2>
    </div>

    <div class="card">
      <form onsubmit="sendBroadcast(event)">
        <div style="margin-bottom: 16px;">
          <label style="display: block; font-size: 0.75rem; font-weight: 600; text-transform: uppercase; color: var(--txt-3); margin-bottom: 8px;">Target Audience</label>
          <select class="form-input" required>
            <option>All Students + Parents (4,200)</option>
            <option>CSE Branch</option>
            <option>ECE Branch</option>
            <option>EEE Branch</option>
            <option>MECH Branch</option>
            <option>CIVIL Branch</option>
            <option>IT Branch</option>
            <option>All Councillors (140)</option>
            <option>Hostel Students</option>
          </select>
        </div>

        <div style="margin-bottom: 16px;">
          <label style="display: block; font-size: 0.75rem; font-weight: 600; text-transform: uppercase; color: var(--txt-3); margin-bottom: 8px;">Send Via</label>
          <div style="display: grid; grid-template-columns: repeat(4, 1fr); gap: 8px; margin-bottom: 12px;">
            <button type="button" class="send-method active" data-method="portal">🌐 Portal</button>
            <button type="button" class="send-method" data-method="whatsapp">📱 WhatsApp</button>
            <button type="button" class="send-method" data-method="email">📧 Email</button>
            <button type="button" class="send-method-all">🚀 Send via ALL</button>
          </div>
        </div>

        <div style="margin-bottom: 16px;">
          <label style="display: block; font-size: 0.75rem; font-weight: 600; text-transform: uppercase; color: var(--txt-3); margin-bottom: 8px;">Message</label>
          <textarea placeholder="Type your broadcast message..." class="form-input" style="min-height: 160px;" required></textarea>
        </div>

        <div style="background: var(--surf-2); padding: 12px; border-radius: 8px; margin-bottom: 16px; font-size: 0.875rem; color: var(--txt-2);">
          💡 WhatsApp messages include student name, ID, and portal link. Email from noreply@kluniversity.in with your name in footer.
        </div>

        <button type="submit" class="btn-primary">📡 Broadcast Message</button>
      </form>
    </div>

    <div class="card" style="margin-top: 20px;">
      <h3>📜 Broadcast Log</h3>
      <table class="data-table" style="font-size: 0.875rem;">
        <thead>
          <tr>
            <th>Time</th>
            <th>Sender</th>
            <th>Channel</th>
            <th>Audience</th>
            <th>Count</th>
            <th>Message</th>
            <th>Status</th>
          </tr>
        </thead>
        <tbody>
          <tr>
            <td>2026-03-15 09:00</td>
            <td>Prof. K. V. Rao</td>
            <td>Portal + Email</td>
            <td>All Students</td>
            <td>4,200</td>
            <td>Mid-2 exam schedule released...</td>
            <td><span class="pill pill-success">Sent</span></td>
          </tr>
        </tbody>
      </table>
    </div>
  `;

  // Method selection
  document.querySelectorAll('.send-method').forEach(btn => {
    btn.addEventListener('click', (e) => {
      e.preventDefault();
      document.querySelectorAll('.send-method').forEach(b => b.classList.remove('active'));
      btn.classList.add('active');
    });
  });

  document.querySelector('.send-method-all').addEventListener('click', (e) => {
    e.preventDefault();
    document.querySelectorAll('.send-method').forEach(b => b.classList.add('active'));
  });
}

function sendBroadcast(e) {
  e.preventDefault();
  alert('Broadcast message sent successfully');
}

// ==========================================
// PRINCIPAL — COUNCILLOR ACTIVITY
// ==========================================

function renderCouncillorActivityPrincipal(el) {
  const councillors = ROLE_DATA.principal.councillors;

  const summaryCards = `
    <div class="kpi-grid">
      <div class="kpi-card">
        <div class="kpi-value" style="color: #059669;">${councillors.filter(c => c.status === 'Active').length}</div>
        <div class="kpi-label">Active Councillors</div>
      </div>
      <div class="kpi-card">
        <div class="kpi-value" style="color: #dc2626;">${councillors.filter(c => c.status === 'Inactive').length}</div>
        <div class="kpi-delta delta-danger">Inactive</div>
        <div class="kpi-label">Inactive (7+ days)</div>
      </div>
      <div class="kpi-card">
        <div class="kpi-value">${councillors.length}</div>
        <div class="kpi-label">Total Councillors</div>
      </div>
    </div>
  `;

  const table = `
    <div class="card">
      <table class="data-table">
        <thead>
          <tr>
            <th>Councillor</th>
            <th>Department</th>
            <th>Students</th>
            <th>Remarks</th>
            <th>Meetings</th>
            <th>Messages</th>
            <th>Last Active</th>
            <th>Status</th>
          </tr>
        </thead>
        <tbody>
          ${councillors.map(c => `
            <tr>
              <td style="font-weight: 600;">${c.name}</td>
              <td>${c.department}</td>
              <td>${c.students}</td>
              <td>${c.remarks}</td>
              <td>${c.meetings}</td>
              <td>${c.messages}</td>
              <td style="font-size: 0.875rem; color: var(--txt-2);">${c.lastActive}</td>
              <td><span class="pill ${c.status === 'Active' ? 'pill-success' : 'pill-danger'}">${c.status}</span></td>
            </tr>
          `).join('')}
        </tbody>
      </table>
    </div>
  `;

  el.innerHTML = `
    <div class="page-header">
      <h2>👨‍🏫 Councillor Activity</h2>
    </div>
    ${summaryCards}
    ${table}
  `;
}

// ==========================================
// PRINCIPAL — GRIEVANCES
// ==========================================

function renderGrievancesPrincipal(el) {
  const grievances = ROLE_DATA.principal.grievances;

  const summaryCards = `
    <div class="kpi-grid">
      <div class="kpi-card">
        <div class="kpi-value" style="color: #0284c7;">${grievances.filter(g => g.status === 'Open').length}</div>
        <div class="kpi-label">Open</div>
      </div>
      <div class="kpi-card">
        <div class="kpi-value" style="color: #d97706;">${grievances.filter(g => g.status === 'In Progress').length}</div>
        <div class="kpi-label">In Progress</div>
      </div>
      <div class="kpi-card">
        <div class="kpi-value" style="color: #059669;">${grievances.filter(g => g.status === 'Resolved').length}</div>
        <div class="kpi-label">Resolved</div>
      </div>
    </div>
  `;

  const grievanceCards = grievances.map(g => `
    <div class="card" style="margin-bottom: 12px;">
      <div style="display: flex; justify-content: space-between; align-items: start; margin-bottom: 12px;">
        <div>
          <div style="font-weight: 600; font-size: 1rem; margin-bottom: 4px;">${g.subject}</div>
          <div style="font-size: 0.875rem; color: var(--txt-2);">${g.id} · ${g.category} · ${g.date}</div>
        </div>
        <div style="display: flex; gap: 8px;">
          <span class="pill ${g.priority === 'High' ? 'pill-danger' : g.priority === 'Medium' ? 'pill-warning' : 'pill-info'}">${g.priority}</span>
          <span class="pill ${g.status === 'Open' ? 'pill-info' : g.status === 'In Progress' ? 'pill-warning' : 'pill-success'}">${g.status}</span>
        </div>
      </div>
      <div style="background: var(--surf-2); padding: 12px; border-radius: 8px; margin-bottom: 12px; font-size: 0.875rem; line-height: 1.5;">
        <div style="margin-bottom: 8px;"><strong>Student:</strong> ${g.student}</div>
        <div><strong>Assigned to:</strong> ${g.assignedTo}</div>
      </div>
      ${g.status !== 'Resolved' ? `
        <div style="display: flex; gap: 8px;">
          <button class="btn-outline" style="flex: 0 0 auto;">✓ Mark Resolved</button>
          <button class="btn-outline" style="flex: 0 0 auto;">♻️ Reassign</button>
        </div>
      ` : ''}
    </div>
  `).join('');

  el.innerHTML = `
    <div class="page-header">
      <h2>⚠️ Grievances</h2>
    </div>
    ${summaryCards}
    ${grievanceCards}
  `;
}

// ==========================================
// PRINCIPAL — FEE COLLECTIONS
// ==========================================

function renderFeeCollectionsPrincipal(el) {
  const collections = ROLE_DATA.principal.collections;

  const kpiCards = `
    <div class="kpi-grid">
      <div class="kpi-card">
        <div class="kpi-value" style="color: #059669;">₹${(collections.totalCollected / 1000000).toFixed(1)}M</div>
        <div class="kpi-label">Total Collected</div>
      </div>
      <div class="kpi-card">
        <div class="kpi-value" style="color: #dc2626;">₹${(collections.totalOutstanding / 1000000).toFixed(1)}M</div>
        <div class="kpi-label">Outstanding</div>
      </div>
      <div class="kpi-card">
        <div class="kpi-value" style="color: #0284c7;">₹${(collections.walletTotal / 1000000).toFixed(2)}M</div>
        <div class="kpi-label">KL Wallet Total</div>
      </div>
    </div>
  `;

  const categoryTable = `
    <div class="card">
      <h3>📊 Collection by Category</h3>
      <table class="data-table">
        <thead>
          <tr>
            <th>Fee Type</th>
            <th>Collected</th>
            <th>Outstanding</th>
            <th>Collection Rate</th>
          </tr>
        </thead>
        <tbody>
          ${collections.categories.map(cat => `
            <tr>
              <td style="font-weight: 600;">${cat.name}</td>
              <td style="color: #059669; font-weight: 600;">₹${(cat.collected / 1000000).toFixed(1)}M</td>
              <td style="color: #dc2626; font-weight: 600;">₹${(cat.outstanding / 1000000).toFixed(2)}M</td>
              <td>
                <div style="display: flex; align-items: center; gap: 8px;">
                  <div class="progress-bar" style="flex: 1; min-width: 100px;">
                    <div class="progress" style="width: ${cat.rate}%; background: ${cat.rate >= 80 ? '#059669' : cat.rate >= 60 ? '#d97706' : '#dc2626'};"></div>
                  </div>
                  <span class="pill ${cat.rate >= 80 ? 'pill-success' : cat.rate >= 60 ? 'pill-warning' : 'pill-danger'}" style="min-width: 50px;">
                    ${cat.rate}%
                  </span>
                </div>
              </td>
            </tr>
          `).join('')}
        </tbody>
      </table>
    </div>
  `;

  el.innerHTML = `
    <div class="page-header">
      <h2>💰 Fee Collections</h2>
    </div>
    ${kpiCards}
    ${categoryTable}
  `;
}
