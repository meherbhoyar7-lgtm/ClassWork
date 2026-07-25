// ==========================================
// PAGES 2 — Chat, Notifications, Remarks, Leave, Grievance, Profile
// ==========================================

// ==========================================
// CHAT PAGE
// ==========================================

function renderChatPage(el) {
  const messagesHtml = MOCK_DATA.chatMessages.map((msg, idx) => {
    const isStudent = msg.sender === 'student';
    const isCouncillor = msg.sender === 'councillor';
    
    return `
      <div class="message ${msg.sender}" style="display: flex; gap: 8px; margin-bottom: 16px; ${isStudent ? 'justify-content: flex-end; flex-direction: row-reverse;' : ''}">
        <div class="message-avatar" style="
          width: 32px; height: 32px; border-radius: 50%; 
          background: ${isCouncillor ? 'linear-gradient(135deg, #6366f1, #8b5cf6)' : isStudent ? 'linear-gradient(135deg, #06b6d4, #0891b2)' : 'linear-gradient(135deg, #14b8a6, #0d9488)'}; 
          display: flex; align-items: center; justify-content: center; 
          color: white; font-size: 0.75rem; font-weight: 600;
          flex-shrink: 0;
        ">
          ${msg.name[0]}
        </div>
        <div>
          ${msg.tag ? `<div style="font-size: 0.75rem; font-weight: 600; margin-bottom: 4px; padding: 2px 6px; background: ${msg.tag === 'Important' ? '#fcd34d' : '#fca5a5'}; color: ${msg.tag === 'Important' ? '#92400e' : '#7f1d1d'}; border-radius: 3px; display: inline-block;">${msg.tag}</div>` : ''}
          <div class="message-bubble" style="
            background: ${isStudent ? 'var(--brand)' : 'var(--surf-2)'};
            color: ${isStudent ? 'white' : 'var(--txt-1)'};
            padding: 10px 12px; border-radius: 12px;
            max-width: 320px; word-wrap: break-word;
            ${isStudent ? 'border-top-right-radius: 3px;' : 'border-top-left-radius: 3px;'}
          ">
            ${msg.message}
          </div>
          <div style="font-size: 0.75rem; color: var(--txt-3); margin-top: 4px; ${isStudent ? 'text-align: right;' : ''}">${msg.time}</div>
        </div>
      </div>
    `;
  }).join('');

  el.innerHTML = `
    <div class="chat-container" style="display: flex; flex-direction: column; height: calc(100vh - 180px); gap: 0;">
      <div class="chat-header" style="padding: 16px 20px; border-bottom: 1px solid var(--border); display: flex; align-items: center; gap: 12px;">
        <div class="avatar" style="width: 42px; height: 42px; background: linear-gradient(135deg, #6366f1, #8b5cf6); border-radius: 50%; display: flex; align-items: center; justify-content: center; color: white; font-weight: bold;">
          SR
        </div>
        <div>
          <div style="font-weight: 600;">${ROLE_DATA.councillor.name}</div>
          <div style="font-size: 0.875rem; color: var(--txt-2);">${ROLE_DATA.councillor.department}</div>
          <div style="font-size: 0.75rem; color: #059669;">🟢 Online now</div>
        </div>
      </div>

      <div class="chat-messages" style="flex: 1; overflow-y: auto; padding: 20px; display: flex; flex-direction: column;">
        ${messagesHtml}
      </div>

      <div class="chat-input-bar" style="padding: 16px 20px; border-top: 1px solid var(--border); display: flex; gap: 8px;">
        <input type="text" id="chat-input" placeholder="Type your message..." class="form-input" style="flex: 1; border-radius: 9999px;">
        <button class="btn-icon" onclick="sendChatMessage()" style="width: 40px; height: 40px; border-radius: 50%; background: var(--brand); color: white; border: none; cursor: pointer; display: flex; align-items: center; justify-content: center;">
          ✉️
        </button>
      </div>
    </div>
  `;

  // Auto-scroll to bottom
  setTimeout(() => {
    document.querySelector('.chat-messages').scrollTop = document.querySelector('.chat-messages').scrollHeight;
  }, 100);
}

function sendChatMessage() {
  const input = document.getElementById('chat-input');
  const message = input.value.trim();
  if (!message) return;

  const newMsg = {
    id: MOCK_DATA.chatMessages.length + 1,
    sender: 'student',
    name: 'Arjun',
    message: message,
    tag: null,
    time: 'now'
  };
  MOCK_DATA.chatMessages.push(newMsg);
  input.value = '';

  renderChatPage(document.getElementById('page-content'));
}

// ==========================================
// NOTIFICATIONS PAGE
// ==========================================

function renderNotificationsPage(el) {
  const filterTabs = `
    <div class="filter-tabs" style="display: flex; gap: 8px; margin-bottom: 16px;">
      <button class="tab-btn active" onclick="filterNotifications('all')">All</button>
      <button class="tab-btn" onclick="filterNotifications('unread')">Unread</button>
      <button class="tab-btn" onclick="filterNotifications('academic')">Academic</button>
      <button class="tab-btn" onclick="filterNotifications('finance')">Finance</button>
      <button class="tab-btn" onclick="filterNotifications('general')">General</button>
    </div>
  `;

  const notificationsHtml = MOCK_DATA.notifications.map(n => `
    <div class="card" style="margin-bottom: 12px; cursor: pointer; opacity: ${n.read ? '0.7' : '1'};" onclick="markNotificationRead(${n.id})">
      <div style="display: flex; gap: 12px;">
        <span class="notif-dot" style="background: ${getNotifColor(n.type)}; width: 12px; height: 12px; border-radius: 50%; margin-top: 4px; flex-shrink: 0;"></span>
        <div style="flex: 1;">
          <div style="display: flex; justify-content: space-between; align-items: start; margin-bottom: 4px;">
            <div style="font-weight: 600; color: var(--txt-1);">${n.title}</div>
            ${!n.read ? '<span style="background: var(--brand); color: white; padding: 2px 6px; border-radius: 3px; font-size: 0.75rem;">New</span>' : ''}
          </div>
          <div style="color: var(--txt-2); margin-bottom: 4px;">${n.message}</div>
          <div style="font-size: 0.75rem; color: var(--txt-3);">${n.time} · ${n.category}</div>
        </div>
      </div>
    </div>
  `).join('');

  el.innerHTML = `
    <div class="page-header">
      <h2>🔔 Notifications</h2>
    </div>
    ${filterTabs}
    ${notificationsHtml}
  `;
}

function markNotificationRead(id) {
  const notif = MOCK_DATA.notifications.find(n => n.id === id);
  if (notif) {
    notif.read = true;
    updateNotificationBadge();
    renderNotificationsPage(document.getElementById('page-content'));
  }
}

function filterNotifications(filter) {
  // Logic for filtering notifications
  renderNotificationsPage(document.getElementById('page-content'));
}

// ==========================================
// REMARKS PAGE (Student)
// ==========================================

function renderRemarksPage(el) {
  const remarksHtml = MOCK_DATA.remarks.map(r => {
    const isLocked = r.locked;
    const daysPassed = Math.floor((new Date() - new Date(r.date)) / (1000 * 60 * 60 * 24));

    return `
      <div class="card" style="margin-bottom: 12px;">
        <div style="display: flex; justify-content: space-between; align-items: center; margin-bottom: 12px;">
          <span class="pill ${r.type === 'Academic' ? 'pill-info' : r.type === 'Attendance' ? 'pill-danger' : r.type === 'Financial' ? 'pill-warning' : 'pill-muted'}" style="text-transform: capitalize;">
            ${r.type}
          </span>
          <div style="font-size: 0.875rem; color: var(--txt-3);">${r.date}</div>
        </div>
        <p style="line-height: 1.6; color: var(--txt-1); margin-bottom: 12px;">${r.content}</p>
        <div style="display: flex; justify-content: space-between; align-items: center; padding-top: 12px; border-top: 1px solid var(--border);">
          <div style="font-size: 0.875rem; color: var(--txt-2);">📝 ${r.councillor} · ${r.date}</div>
          ${isLocked ? '<span style="background: #e5e7eb; color: #374151; padding: 4px 8px; border-radius: 4px; font-size: 0.75rem; font-weight: 600;">🔒 Locked</span>' : '<span style="background: #dcfce7; color: #166534; padding: 4px 8px; border-radius: 4px; font-size: 0.75rem; font-weight: 600;">✏️ Editable</span>'}
        </div>
      </div>
    `;
  }).join('');

  el.innerHTML = `
    <div class="page-header">
      <h2>📝 Digital Remarks</h2>
      <p>All remarks from your councillor</p>
    </div>
    ${remarksHtml}
  `;
}

// ==========================================
// LEAVE REQUEST PAGE
// ==========================================

function renderLeavePage(el) {
  const formVisible = sessionStorage.getItem('leaveFormOpen') === 'true';

  const leaveForm = formVisible ? `
    <div class="card" style="background: var(--surf-2); margin-bottom: 20px;">
      <h3>+ Submit New Leave Request</h3>
      <div style="display: flex; flex-direction: column; gap: 12px;">
        <input type="text" placeholder="Date(s) of absence (e.g., 2026-03-10 to 2026-03-12)" class="form-input">
        <textarea placeholder="Reason for absence" class="form-input" style="min-height: 80px;"></textarea>
        <input type="file" class="form-input">
        <div style="display: flex; gap: 8px;">
          <button class="btn-primary" onclick="submitLeave()">Submit</button>
          <button class="btn-outline" onclick="toggleLeaveForm()">Cancel</button>
        </div>
      </div>
    </div>
  ` : `
    <button class="btn-primary" style="margin-bottom: 20px;" onclick="toggleLeaveForm()">+ Submit New Request</button>
  `;

  const leavesList = MOCK_DATA.leaves.map(l => `
    <div class="card" style="margin-bottom: 12px;">
      <div style="display: flex; justify-content: space-between; align-items: center; margin-bottom: 12px;">
        <div style="font-weight: 600; color: var(--txt-1);">${l.reason}</div>
        <span class="pill ${l.status === 'Approved' ? 'pill-success' : l.status === 'Pending' ? 'pill-warning' : 'pill-danger'}">${l.status}</span>
      </div>
      <div style="font-size: 0.875rem; color: var(--txt-2); margin-bottom: 8px;">Submitted: ${l.submittedOn}</div>
      <div style="color: var(--txt-1); margin-bottom: 8px;"><strong>Dates:</strong> ${l.dates}</div>
      ${l.attachment ? `<div style="color: var(--txt-2); margin-bottom: 8px;"><strong>Attachment:</strong> ${l.attachment}</div>` : ''}
      ${l.note ? `<div style="background: var(--surf-2); padding: 8px; border-radius: 6px; margin-top: 8px; font-size: 0.875rem;"><strong>Councillor Note:</strong> ${l.note}</div>` : ''}
    </div>
  `).join('');

  el.innerHTML = `
    <div class="page-header">
      <h2>📄 Leave Request</h2>
    </div>
    ${leaveForm}
    ${leavesList}
  `;
}

function toggleLeaveForm() {
  sessionStorage.setItem('leaveFormOpen', sessionStorage.getItem('leaveFormOpen') === 'true' ? 'false' : 'true');
  renderLeavePage(document.getElementById('page-content'));
}

function submitLeave() {
  toggleLeaveForm();
}

// ==========================================
// GRIEVANCE PAGE
// ==========================================

function renderGrievancePage(el) {
  const formVisible = sessionStorage.getItem('grievanceFormOpen') === 'true';

  const grievanceForm = formVisible ? `
    <div class="card" style="background: var(--surf-2); margin-bottom: 20px;">
      <h3>+ Raise New Grievance</h3>
      <div style="display: flex; flex-direction: column; gap: 12px;">
        <select class="form-input" id="grievance-category">
          <option value="">Select Category</option>
          <option>Academic</option>
          <option>Financial</option>
          <option>Infrastructure</option>
          <option>Other</option>
        </select>
        <input type="text" placeholder="Subject" class="form-input">
        <textarea placeholder="Describe your issue in detail" class="form-input" style="min-height: 100px;"></textarea>
        <div style="display: flex; gap: 8px;">
          <button class="btn-primary" onclick="submitGrievance()">Submit</button>
          <button class="btn-outline" onclick="toggleGrievanceForm()">Cancel</button>
        </div>
      </div>
    </div>
  ` : `
    <button class="btn-primary" style="margin-bottom: 20px;" onclick="toggleGrievanceForm()">+ Raise New Grievance</button>
  `;

  const grievancesList = MOCK_DATA.grievances.map(g => `
    <div class="card" style="margin-bottom: 12px;">
      <div style="display: flex; justify-content: space-between; align-items: start; margin-bottom: 12px;">
        <div>
          <div style="font-weight: 600; color: var(--txt-1); margin-bottom: 4px;">${g.subject}</div>
          <div style="font-size: 0.875rem; color: var(--txt-2);">${g.id} · ${g.category} · ${g.date}</div>
        </div>
        <span class="pill ${g.status === 'Open' ? 'pill-info' : g.status === 'In Progress' ? 'pill-warning' : 'pill-success'}">${g.status}</span>
      </div>
      <p style="color: var(--txt-1); margin-bottom: 12px; line-height: 1.5;">${g.description}</p>
      <div style="display: flex; justify-content: space-between; font-size: 0.875rem; color: var(--txt-2);">
        <div><strong>Assigned to:</strong> ${g.assignedTo}</div>
        <div><strong>Priority:</strong> <span class="pill ${g.priority === 'High' ? 'pill-danger' : g.priority === 'Medium' ? 'pill-warning' : 'pill-info'}">${g.priority}</span></div>
      </div>
    </div>
  `).join('');

  el.innerHTML = `
    <div class="page-header">
      <h2>⚠️ Grievance & Support</h2>
    </div>
    ${grievanceForm}
    ${grievancesList}
  `;
}

function toggleGrievanceForm() {
  sessionStorage.setItem('grievanceFormOpen', sessionStorage.getItem('grievanceFormOpen') === 'true' ? 'false' : 'true');
  renderGrievancePage(document.getElementById('page-content'));
}

function submitGrievance() {
  toggleGrievanceForm();
}

// ==========================================
// PROFILE PAGE
// ==========================================

function renderProfilePage(el) {
  const student = MOCK_DATA.student;
  const parent = MOCK_DATA.parent;
  const councillor = ROLE_DATA.councillor;

  const profileContent = `
    <div class="grid-2">
      <div class="card">
        <h3>👤 Student Profile</h3>
        <div style="text-align: center; margin-bottom: 20px;">
          <div class="avatar" style="width: 60px; height: 60px; margin: 0 auto 12px; background: linear-gradient(135deg, #6366f1, #8b5cf6); border-radius: 50%; display: flex; align-items: center; justify-content: center; color: white; font-weight: bold; font-size: 1.5rem;">
            ${student.name.split(' ').map(n => n[0]).join('')}
          </div>
          <div style="font-weight: 600; font-size: 1.1rem;">${student.name}</div>
          <div style="font-size: 0.875rem; color: var(--txt-2);">${student.branch} · Sem ${student.semester}</div>
        </div>
        
        <div style="display: flex; flex-direction: column; gap: 12px;">
          <div>
            <div style="font-size: 0.75rem; text-transform: uppercase; color: var(--txt-3); font-weight: 600; margin-bottom: 4px;">Roll Number</div>
            <div style="font-weight: 600;">${student.rollNumber}</div>
          </div>
          <div>
            <div style="font-size: 0.75rem; text-transform: uppercase; color: var(--txt-3); font-weight: 600; margin-bottom: 4px;">Email</div>
            <div><a href="mailto:${student.email}" style="color: var(--brand); text-decoration: none;">${student.email}</a></div>
          </div>
          <div>
            <div style="font-size: 0.75rem; text-transform: uppercase; color: var(--txt-3); font-weight: 600; margin-bottom: 4px;">Phone</div>
            <div><a href="tel:${student.phone}" style="color: var(--brand); text-decoration: none;">${student.phone}</a></div>
          </div>
          <div>
            <div style="font-size: 0.75rem; text-transform: uppercase; color: var(--txt-3); font-weight: 600; margin-bottom: 4px;">Date of Birth</div>
            <div>${student.dob}</div>
          </div>
          <div>
            <div style="font-size: 0.75rem; text-transform: uppercase; color: var(--txt-3); font-weight: 600; margin-bottom: 4px;">Address</div>
            <div>${student.address}</div>
          </div>
          <div>
            <div style="font-size: 0.75rem; text-transform: uppercase; color: var(--txt-3); font-weight: 600; margin-bottom: 4px;">CGPA</div>
            <div style="font-weight: 600; color: #059669;">${student.cgpa}</div>
          </div>
        </div>
      </div>

      <div style="display: flex; flex-direction: column; gap: 12px;">
        <div class="card">
          <h3>👨‍👩‍👧 Parent Details</h3>
          <div style="display: flex; flex-direction: column; gap: 12px;">
            <div>
              <div style="font-size: 0.75rem; text-transform: uppercase; color: var(--txt-3); font-weight: 600; margin-bottom: 4px;">Father's Name</div>
              <div style="font-weight: 600;">${parent.name}</div>
            </div>
            <div>
              <div style="font-size: 0.75rem; text-transform: uppercase; color: var(--txt-3); font-weight: 600; margin-bottom: 4px;">Father's Phone</div>
              <div><a href="tel:${parent.phone}" style="color: var(--brand); text-decoration: none;">${parent.phone}</a></div>
            </div>
            <div>
              <div style="font-size: 0.75rem; text-transform: uppercase; color: var(--txt-3); font-weight: 600; margin-bottom: 4px;">Father's Email</div>
              <div><a href="mailto:${parent.email}" style="color: var(--brand); text-decoration: none;">${parent.email}</a></div>
            </div>
            <div>
              <div style="font-size: 0.75rem; text-transform: uppercase; color: var(--txt-3); font-weight: 600; margin-bottom: 4px;">Mother's Name</div>
              <div style="font-weight: 600;">${parent.motherName}</div>
            </div>
            <div>
              <div style="font-size: 0.75rem; text-transform: uppercase; color: var(--txt-3); font-weight: 600; margin-bottom: 4px;">Mother's Phone</div>
              <div><a href="tel:${parent.motherPhone}" style="color: var(--brand); text-decoration: none;">${parent.motherPhone}</a></div>
            </div>
          </div>
        </div>

        <div class="card">
          <h3>👨‍🏫 Councillor Details</h3>
          <div style="display: flex; flex-direction: column; gap: 12px;">
            <div>
              <div style="font-size: 0.75rem; text-transform: uppercase; color: var(--txt-3); font-weight: 600; margin-bottom: 4px;">Name</div>
              <div style="font-weight: 600;">${councillor.name}</div>
            </div>
            <div>
              <div style="font-size: 0.75rem; text-transform: uppercase; color: var(--txt-3); font-weight: 600; margin-bottom: 4px;">Department</div>
              <div>${councillor.department}</div>
            </div>
            <div>
              <div style="font-size: 0.75rem; text-transform: uppercase; color: var(--txt-3); font-weight: 600; margin-bottom: 4px;">Cabin</div>
              <div>${councillor.cabin}</div>
            </div>
            <div>
              <div style="font-size: 0.75rem; text-transform: uppercase; color: var(--txt-3); font-weight: 600; margin-bottom: 4px;">Email</div>
              <div><a href="mailto:${councillor.email}" style="color: var(--brand); text-decoration: none;">${councillor.email}</a></div>
            </div>
            <div>
              <div style="font-size: 0.75rem; text-transform: uppercase; color: var(--txt-3); font-weight: 600; margin-bottom: 4px;">Phone</div>
              <div><a href="tel:${councillor.phone}" style="color: var(--brand); text-decoration: none;">${councillor.phone}</a></div>
            </div>
          </div>
        </div>
      </div>
    </div>

    <div class="card" style="margin-top: 20px;">
      <h3>🔔 Notification Preferences</h3>
      <table class="data-table" style="font-size: 0.875rem;">
        <thead>
          <tr>
            <th>Category</th>
            <th>In-App</th>
            <th>Email</th>
            <th>SMS</th>
          </tr>
        </thead>
        <tbody>
          <tr>
            <td>Academic Alerts</td>
            <td><input type="checkbox" checked></td>
            <td><input type="checkbox" checked></td>
            <td><input type="checkbox"></td>
          </tr>
          <tr>
            <td>Fee Reminders</td>
            <td><input type="checkbox" checked></td>
            <td><input type="checkbox" checked></td>
            <td><input type="checkbox"></td>
          </tr>
          <tr>
            <td>Exam Updates</td>
            <td><input type="checkbox" checked></td>
            <td><input type="checkbox"></td>
            <td><input type="checkbox"></td>
          </tr>
          <tr>
            <td>General Notices</td>
            <td><input type="checkbox" checked></td>
            <td><input type="checkbox"></td>
            <td><input type="checkbox"></td>
          </tr>
        </tbody>
      </table>
    </div>
  `;

  el.innerHTML = `
    <div class="page-header">
      <h2>👤 Profile</h2>
    </div>
    ${profileContent}
  `;
}
