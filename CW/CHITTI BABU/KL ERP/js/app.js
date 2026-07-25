// ==========================================
// MAIN APPLICATION ROUTER & LAYOUT
// ==========================================

let currentRole = null; // 'student', 'parent', 'councillor', 'admin'
let currentUser = null; // Logged-in person: MOCK_DATA.student/parent or ROLE_DATA.councillor/principal
let collapsedSidebar = sessionStorage.getItem('sidebarCollapsed') === 'true';
let currentTheme = localStorage.getItem('theme') || 'light';

// Apply theme on load
if (currentTheme === 'dark') {
  document.documentElement.setAttribute('data-theme', 'dark');
}

function initApp() {
  // Bug fix: ensure parent wardId is set
  if (!MOCK_DATA.parent.wardId) {
    MOCK_DATA.parent.wardId = MOCK_DATA.student.id;
  }

  renderLoginPage();
}

// ==========================================
// LOGIN PAGE
// ==========================================

function renderLoginPage() {
  document.body.innerHTML = `
    <div class="login-container">
      <div class="login-bg"></div>
      <div class="login-card">
        <div class="login-logo">
          <div class="logo-text">KL <span class="logo-highlight">Connect</span></div>
          <div class="logo-subtitle">Student Welfare Portal · KL University</div>
        </div>

        <div class="role-tabs">
          <button class="role-tab active" data-role="student">🎓 Student</button>
          <button class="role-tab" data-role="parent">👨‍👩‍👦 Parent</button>
          <button class="role-tab" data-role="councillor">📋 Councillor</button>
          <button class="role-tab" data-role="admin">⭐ Principal</button>
        </div>

        <div class="login-content">
          <!-- Student Form -->
          <form class="login-form active" id="student-form" data-role="student">
            <input type="text" placeholder="e.g. 2500031378" class="login-input" required>
            <input type="password" placeholder="ERP password" class="login-input" required>
            <button type="submit" class="login-btn">Sign In →</button>
          </form>

          <!-- Parent Form -->
          <div class="login-form" id="parent-form" data-role="parent">
            <div class="parent-step" id="parent-step-1">
              <div style="display: flex; gap: 8px;">
                <input type="tel" placeholder="Mobile number" class="login-input" style="flex: 1;" required>
                <button type="button" class="login-btn" style="flex: 0 0 auto;">Send OTP</button>
              </div>
              <div class="login-hint">Demo: Enter any mobile number</div>
            </div>
            <div class="parent-step hidden" id="parent-step-2">
              <input type="text" placeholder="000000" class="otp-input" maxlength="6" style="font-size: 1.5rem; letter-spacing: 4px; text-align: center;" required>
              <button type="submit" class="login-btn">Verify & Sign In →</button>
              <div class="login-hint">Demo OTP: 123456</div>
            </div>
          </div>

          <!-- Councillor Form -->
          <form class="login-form" id="councillor-form" data-role="councillor">
            <input type="text" placeholder="e.g. EMP-CSE-042" class="login-input" required>
            <input type="password" placeholder="Faculty portal password" class="login-input" required>
            <button type="submit" class="login-btn">Sign In →</button>
          </form>

          <!-- Principal Form -->
          <div class="login-form" id="principal-form" data-role="admin">
            <div class="principal-step" id="principal-step-1">
              <input type="text" placeholder="Principal ID" class="login-input" required>
              <input type="password" placeholder="Password" class="login-input" required>
              <button type="button" class="login-btn">Continue to 2FA →</button>
            </div>
            <div class="principal-step hidden" id="principal-step-2">
              <input type="text" placeholder="Email OTP" class="login-input" required>
              <button type="submit" class="login-btn">Verify & Sign In →</button>
              <div class="login-hint">Check principal@kluniversity.in</div>
            </div>
          </div>
        </div>
      </div>
    </div>
  `;

  setupLoginHandlers();
}

function setupLoginHandlers() {
  // Role tab switching
  document.querySelectorAll('.role-tab').forEach(tab => {
    tab.addEventListener('click', () => {
      document.querySelectorAll('.role-tab').forEach(t => t.classList.remove('active'));
      document.querySelectorAll('.login-form').forEach(f => f.classList.remove('active'));
      
      tab.classList.add('active');
      const role = tab.dataset.role;
      
      // Fix: admin role maps to principal-form
      let formId = role === 'admin' ? 'principal-form' : role + '-form';
      const form = document.getElementById(formId);
      if (form) {
        form.classList.add('active');
      }
      
      currentRole = role;
    });
  });

  // Student login
  document.getElementById('student-form').addEventListener('submit', (e) => {
    e.preventDefault();
    currentRole = 'student';
    currentUser = MOCK_DATA.student;
    initializeDashboard();
  });

  // Parent OTP flow
  const parentForm = document.getElementById('parent-form');
  const parentSendBtn = parentForm.querySelector('button[type="button"]');
  const parentStep1 = document.getElementById('parent-step-1');
  const parentStep2 = document.getElementById('parent-step-2');
  
  parentSendBtn.addEventListener('click', () => {
    parentStep1.classList.add('hidden');
    parentStep2.classList.remove('hidden');
  });

  parentStep2.querySelector('button[type="submit"]').addEventListener('click', (e) => {
    e.preventDefault();
    currentRole = 'parent';
    currentUser = MOCK_DATA.parent;
    initializeDashboard();
  });

  // Councillor login
  document.getElementById('councillor-form').addEventListener('submit', (e) => {
    e.preventDefault();
    currentRole = 'councillor';
    currentUser = ROLE_DATA.councillor;
    initializeDashboard();
  });

  // Principal 2FA flow
  const principalForm = document.getElementById('principal-form');
  const principal2faBtn = principalForm.querySelector('button[type="button"]');
  const principalStep1 = document.getElementById('principal-step-1');
  const principalStep2 = document.getElementById('principal-step-2');
  
  principal2faBtn.addEventListener('click', () => {
    principalStep1.classList.add('hidden');
    principalStep2.classList.remove('hidden');
  });

  principalStep2.querySelector('button[type="submit"]').addEventListener('click', (e) => {
    e.preventDefault();
    currentRole = 'admin';
    currentUser = ROLE_DATA.principal;
    initializeDashboard();
  });
}

// ==========================================
// DASHBOARD INITIALIZATION
// ==========================================

function initializeDashboard() {
  document.body.innerHTML = `
    <div class="app-container">
      <aside class="sidebar" id="sidebar"></aside>
      <div class="main-content">
        <header class="topbar" id="topbar"></header>
        <main class="page-content" id="page-content"></main>
      </div>
    </div>
  `;

  // Ensure page-content element exists before rendering
  setTimeout(() => {
    renderSidebar();
    renderTopbar();
    const contentEl = document.getElementById('page-content');
    if (contentEl) {
      renderDashboard(contentEl);
    }
  }, 0);
}

// ==========================================
// TOPBAR
// ==========================================

function renderTopbar() {
  const topbar = document.getElementById('topbar');
  const userInfo = getRoleDisplayInfo();
  const unreadCount = MOCK_DATA.notifications.filter(n => !n.read).length;

  topbar.innerHTML = `
    <div class="topbar-left">
      <button class="hamburger" id="menu-toggle">☰</button>
      <div class="breadcrumb">KL Connect / <span id="page-name">Dashboard</span></div>
    </div>
    <div class="topbar-right">
      <button class="theme-toggle" id="theme-toggle">🌙</button>
      <button class="notification-bell" id="notif-bell">
        🔔
        ${unreadCount > 0 ? `<span class="badge">${unreadCount}</span>` : ''}
      </button>
      <div class="topbar-profile">
        <div class="avatar-small" style="background: linear-gradient(135deg, #6366f1, #8b5cf6);">
          ${userInfo.initials}
        </div>
        <div class="profile-info">
          <div class="profile-name">${userInfo.name}</div>
          ${userInfo.sub ? `<div class="profile-sub">${userInfo.sub}</div>` : ''}
        </div>
      </div>
    </div>
  `;

  // Event handlers
  document.getElementById('menu-toggle').addEventListener('click', toggleSidebar);
  document.getElementById('theme-toggle').addEventListener('click', toggleTheme);
  const notifPage = currentRole === 'parent' ? 'p-notifications' : 'notifications';
  document.getElementById('notif-bell').addEventListener('click', () => navigateTo(notifPage));
}

function getRoleDisplayInfo() {
  if (!currentUser) return { name: 'User', initials: 'U', sub: null };
  
  const fullName = currentUser.name || '';
  const nameClean = fullName.split('(')[0].trim();
  const nameParts = nameClean.split(' ').filter(p => p.length > 0);
  
  // Extract first and last names
  const firstName = nameParts[0] || '';
  const lastName = nameParts[nameParts.length - 1] || '';
  
  // Build initials: first letter of first word + first letter of last word
  const firstInitial = firstName.charAt(0).toUpperCase();
  const lastInitial = lastName.charAt(0).toUpperCase();
  const initials = (firstInitial + lastInitial).toUpperCase();
  
  // Display name: first word only (remove titles like "Prof.", "Dr.")
  let displayName = firstName;
  if (firstName.toLowerCase() === 'prof.' || firstName.toLowerCase() === 'dr.' || firstName.toLowerCase() === 'mrs.' || firstName.toLowerCase() === 'mr.') {
    displayName = nameParts[1] || firstName;
  }
  
  let sub = null;
  if (currentRole === 'parent') {
    sub = `Ward: ${MOCK_DATA.student.id}`;
  }
  
  return {
    name: displayName,
    initials: initials,
    sub: sub
  };
}

// ==========================================
// SIDEBAR
// ==========================================

function renderSidebar() {
  const sidebar = document.getElementById('sidebar');
  
  let nav = '';
  if (currentRole === 'student') {
    nav = `
      <div class="sidebar-brand">
        KL<br>Connect
        <button class="sidebar-collapse-toggle">«</button>
      </div>
      <nav class="sidebar-nav">
        <div class="nav-section">
          <div class="nav-section-title">ACADEMIC</div>
          <a href="#" class="nav-item active" data-page="dashboard">📊 Dashboard</a>
          <a href="#" class="nav-item" data-page="attendance">📋 Attendance</a>
          <a href="#" class="nav-item" data-page="marks">📈 Marks</a>
        </div>
        <div class="nav-section">
          <div class="nav-section-title">FINANCE</div>
          <a href="#" class="nav-item" data-page="fees">💳 Fee Status</a>
          <a href="#" class="nav-item" data-page="wallet">👛 KL Wallet</a>
        </div>
        <div class="nav-section">
          <div class="nav-section-title">COMMUNICATION</div>
          <a href="#" class="nav-item" data-page="chat">💬 Chat Councillor</a>
          <a href="#" class="nav-item" data-page="notifications">🔔 Notifications
            <span class="badge" id="notif-badge"></span>
          </a>
        </div>
        <div class="nav-section">
          <div class="nav-section-title">OTHER</div>
          <a href="#" class="nav-item" data-page="remarks">📝 Remarks</a>
          <a href="#" class="nav-item" data-page="leave">📄 Leave Request</a>
          <a href="#" class="nav-item" data-page="grievance">⚠️ Grievance</a>
          <a href="#" class="nav-item" data-page="profile">👤 Profile</a>
        </div>
      </nav>
    `;
  } else if (currentRole === 'parent') {
    nav = `
      <div class="sidebar-brand">
        KL<br>Connect
        <button class="sidebar-collapse-toggle">«</button>
      </div>
      <nav class="sidebar-nav">
        <div class="nav-section">
          <div class="nav-section-title">WARD OVERVIEW</div>
          <a href="#" class="nav-item active" data-page="p-dashboard">📊 Dashboard</a>
          <a href="#" class="nav-item" data-page="p-attendance">📋 Attendance</a>
          <a href="#" class="nav-item" data-page="p-marks">📈 Marks</a>
        </div>
        <div class="nav-section">
          <div class="nav-section-title">FINANCE</div>
          <a href="#" class="nav-item" data-page="p-fees">💳 Fee Status</a>
          <a href="#" class="nav-item" data-page="wallet">👛 KL Wallet</a>
        </div>
        <div class="nav-section">
          <div class="nav-section-title">COMMUNICATION</div>
          <a href="#" class="nav-item" data-page="p-chat">💬 Chat Councillor</a>
          <a href="#" class="nav-item" data-page="p-notifications">🔔 Notifications
            <span class="badge" id="notif-badge"></span>
          </a>
          <a href="#" class="nav-item" data-page="p-leave">📄 Leave Request</a>
        </div>
        <div class="nav-section">
          <div class="nav-section-title">OTHER</div>
          <a href="#" class="nav-item" data-page="p-profile">👤 Profile</a>
        </div>
      </nav>
    `;
  } else if (currentRole === 'councillor') {
    nav = `
      <div class="sidebar-brand">
        KL<br>Connect
        <button class="sidebar-collapse-toggle">«</button>
      </div>
      <nav class="sidebar-nav">
        <div class="nav-section">
          <div class="nav-section-title">MANAGE</div>
          <a href="#" class="nav-item active" data-page="c-dashboard">📊 Dashboard</a>
          <a href="#" class="nav-item" data-page="c-students">👥 My 30 Students</a>
          <a href="#" class="nav-item" data-page="c-queries">🔔 Queries & Alerts
            <span class="badge" id="queries-badge">3</span>
          </a>
        </div>
        <div class="nav-section">
          <div class="nav-section-title">ACTIONS</div>
          <a href="#" class="nav-item" data-page="c-remarks">📝 Remarks Register</a>
          <a href="#" class="nav-item" data-page="c-send">📤 Send Message</a>
          <a href="#" class="nav-item" data-page="c-leaves">✓ Leave Approvals
            <span class="badge" id="leaves-badge">2</span>
          </a>
        </div>
      </nav>
    `;
  } else if (currentRole === 'admin') {
    nav = `
      <div class="sidebar-brand">
        KL<br>Connect
        <button class="sidebar-collapse-toggle">«</button>
      </div>
      <nav class="sidebar-nav">
        <div class="nav-section">
          <div class="nav-section-title">UNIVERSITY</div>
          <a href="#" class="nav-item active" data-page="a-overview">📊 Overview</a>
          <a href="#" class="nav-item" data-page="a-broadcast">📢 Broadcast</a>
          <a href="#" class="nav-item" data-page="a-councillors">👨‍🏫 Councillor Activity</a>
        </div>
        <div class="nav-section">
          <div class="nav-section-title">MANAGEMENT</div>
          <a href="#" class="nav-item" data-page="a-grievances">⚠️ Grievances</a>
          <a href="#" class="nav-item" data-page="a-fee">💰 Fee Collections</a>
        </div>
      </nav>
    `;
  }

  sidebar.innerHTML = nav;
  updateNotificationBadge();

  // Sidebar collapse toggle
  document.querySelector('.sidebar-collapse-toggle').addEventListener('click', toggleSidebar);

  // Navigation links
  document.querySelectorAll('.nav-item').forEach(link => {
    link.addEventListener('click', (e) => {
      e.preventDefault();
      document.querySelectorAll('.nav-item').forEach(l => l.classList.remove('active'));
      link.classList.add('active');
      navigateTo(link.dataset.page);
    });
  });
}

function updateNotificationBadge() {
  const badge = document.getElementById('notif-badge');
  const unread = MOCK_DATA.notifications.filter(n => !n.read).length;
  badge.textContent = unread;
  badge.style.display = unread > 0 ? 'inline-block' : 'none';
}

function toggleSidebar() {
  collapsedSidebar = !collapsedSidebar;
  sessionStorage.setItem('sidebarCollapsed', collapsedSidebar);
  document.getElementById('sidebar').classList.toggle('collapsed', collapsedSidebar);
}

function toggleTheme() {
  currentTheme = currentTheme === 'light' ? 'dark' : 'light';
  localStorage.setItem('theme', currentTheme);
  document.documentElement.setAttribute('data-theme', currentTheme);
}

// ==========================================
// PAGE RENDERING & ROUTING
// ==========================================

function renderDashboard(el) {
  if (!el) {
    console.error('renderDashboard: page-content element not found');
    return;
  }
  
  try {
    if (currentRole === 'parent') {
      if (typeof renderParentDashboard === 'function') renderParentDashboard(el);
    } else if (currentRole === 'student') {
      if (typeof renderStudentDashboard === 'function') renderStudentDashboard(el);
    } else if (currentRole === 'councillor') {
      if (typeof renderCouncillorDashboard === 'function') renderCouncillorDashboard(el);
    } else if (currentRole === 'admin') {
      if (typeof renderPrincipalOverview === 'function') renderPrincipalOverview(el);
    }
  } catch (error) {
    console.error('renderDashboard error:', error);
    el.innerHTML = `<div style="padding: 20px; color: red;">Error rendering dashboard: ${error.message}</div>`;
  }
}

function navigateTo(page) {
  // Log navigation attempt
  console.log('[NAVIGATE] Page:', page, '| Role:', currentRole, '| Title:', getPageTitle(page));
  
  const content = document.getElementById('page-content');
  if (!content) {
    console.error('[NAVIGATE] ❌ CRITICAL: #page-content element NOT FOUND in DOM');
    return;
  }
  console.log('[NAVIGATE] ✓ Content container found');
  
  // Update sidebar FIRST before rendering content (so badges refresh)
  renderSidebar();
  console.log('[NAVIGATE] ✓ Sidebar updated');
  
  // Update breadcrumb
  const pageNameEl = document.getElementById('page-name');
  if (pageNameEl) {
    pageNameEl.textContent = getPageTitle(page);
  }
  
  // Add page transition animation
  content.style.opacity = '0';
  content.style.transform = 'translateY(8px)';
  
  setTimeout(() => {
    try {
      console.log('[RENDER] Calling renderPage("' + page + '")...');
      renderPage(page, content);
      console.log('[RENDER] ✅ Success | Content innerHTML length:', content.innerHTML.length);
      
      content.style.transition = 'all 320ms cubic-bezier(.4, 0, .2, 1)';
      content.style.opacity = '1';
      content.style.transform = 'translateY(0)';
    } catch (error) {
      console.error('[RENDER] ❌ Exception caught:', error.message);
      console.error('[RENDER] Stack:', error.stack);
      
      // Display error on page
      content.innerHTML = `<div style="padding: 24px; background: #fef2f2; border-left: 4px solid #dc2626; border-radius: 4px;">
        <h2 style="color: #dc2626; margin: 0 0 8px 0;">❌ Render Error</h2>
        <p style="margin: 0 0 4px 0; color: #666;"><strong>Page:</strong> <code>${page}</code></p>
        <p style="margin: 0 0 4px 0; color: #666;"><strong>Role:</strong> <code>${currentRole}</code></p>
        <p style="margin: 0 0 12px 0; color: #666;"><strong>Error Message:</strong></p>
        <div style="background: white; padding: 12px; border-radius: 4px; font-family: monospace; font-size: 0.85rem; color: #dc2626; overflow-x: auto; margin-bottom: 12px;">
          ${error.message}
        </div>
        <p style="margin: 0 0 8px 0; color: #666; font-size: 0.875rem;"><strong>Check browser console (F12) for full stack trace.</strong></p>
        <p style="margin: 0; font-size: 0.875rem; color: #999;">Available routes for <strong>${currentRole}</strong>: ${getAvailableRoutes(currentRole).join(', ')}</p>
      </div>`;
      
      content.style.transition = 'all 320ms';
      content.style.opacity = '1';
      content.style.transform = 'translateY(0)';
    }
  }, 50);
}

function getPageTitle(page) {
  const titles = {
    'dashboard': 'Dashboard',
    'p-dashboard': 'Ward Dashboard',
    'attendance': 'Attendance',
    'p-attendance': 'Ward Attendance',
    'marks': 'Marks',
    'p-marks': 'Ward Marks',
    'fees': 'Fee Status',
    'p-fees': 'Fee Status',
    'wallet': 'KL Wallet',
    'chat': 'Chat Councillor',
    'p-chat': 'Chat Councillor',
    'notifications': 'Notifications',
    'p-notifications': 'Notifications',
    'remarks': 'Remarks',
    'leave': 'Leave Request',
    'p-leave': 'Leave Request',
    'grievance': 'Grievance',
    'profile': 'Profile',
    'p-profile': 'Profile',
    'c-dashboard': 'Councillor Dashboard',
    'c-students': 'My 30 Students',
    'c-queries': 'Queries & Alerts',
    'c-remarks': 'Remarks Register',
    'c-send': 'Send Message',
    'c-leaves': 'Leave Approvals',
    'a-overview': 'University Overview',
    'a-broadcast': 'Broadcast Message',
    'a-councillors': 'Councillor Activity',
    'a-grievances': 'Grievances',
    'a-fee': 'Fee Collections'
  };
  return titles[page] || 'KL Connect';
}

function renderPage(page, el) {
  try {
    console.log('[renderPage] Route:', page, '| Functions check: isCouncillorReady=', typeof renderCouncillorDashboard === 'function', 'isPrincipalReady=', typeof renderPrincipalOverview === 'function');
    
    switch (page) {
    // Student pages
    case 'dashboard': renderStudentDashboard(el); break;
    case 'attendance': renderAttendancePage(el, 'student'); break;
    case 'marks': renderMarksPage(el, 'student'); break;
    case 'fees': renderFeeStatusPage(el, 'student'); break;
    case 'wallet': renderWalletPage(el); break;
    case 'chat': renderChatPage(el); break;
    case 'notifications': renderNotificationsPage(el); break;
    case 'remarks': renderRemarksPage(el); break;
    case 'leave': renderLeavePage(el); break;
    case 'grievance': renderGrievancePage(el); break;
    case 'profile': renderProfilePage(el); break;
    
    // Parent pages
    case 'p-dashboard': renderParentDashboard(el); break;
    case 'p-attendance': renderAttendancePage(el, 'parent'); break;
    case 'p-marks': renderMarksPage(el, 'parent'); break;
    case 'p-fees': renderFeeStatusPage(el, 'parent'); break;
    case 'p-chat': renderChatPage(el); break;
    case 'p-notifications': renderNotificationsPage(el); break;
    case 'p-leave': renderLeavePage(el); break;
    case 'p-profile': renderProfilePage(el); break;
    
    // Councillor pages
    case 'c-dashboard':
      if (typeof renderCouncillorDashboard !== 'function') throw new Error('renderCouncillorDashboard not loaded');
      renderCouncillorDashboard(el);
      break;
    case 'c-students':
      if (typeof renderCouncillorStudents !== 'function') throw new Error('renderCouncillorStudents not loaded');
      renderCouncillorStudents(el);
      break;
    case 'c-queries':
      if (typeof renderCouncillorQueries !== 'function') throw new Error('renderCouncillorQueries not loaded');
      renderCouncillorQueries(el);
      break;
    case 'c-remarks':
      if (typeof renderCouncillorRemarks !== 'function') throw new Error('renderCouncillorRemarks not loaded');
      renderCouncillorRemarks(el);
      break;
    case 'c-send':
      if (typeof renderCouncillorMessage !== 'function') throw new Error('renderCouncillorMessage not loaded');
      renderCouncillorMessage(el);
      break;
    case 'c-leaves':
      if (typeof renderCouncillorLeaves !== 'function') throw new Error('renderCouncillorLeaves not loaded');
      renderCouncillorLeaves(el);
      break;
    
    // Admin/Principal pages (a-* prefix)
    case 'a-overview':
      if (typeof renderPrincipalOverview !== 'function') throw new Error('renderPrincipalOverview not loaded');
      renderPrincipalOverview(el);
      break;
    case 'a-broadcast':
      if (typeof renderBroadcastMessage !== 'function') throw new Error('renderBroadcastMessage not loaded');
      renderBroadcastMessage(el);
      break;
    case 'a-councillors':
      if (typeof renderCouncillorActivityPrincipal !== 'function') throw new Error('renderCouncillorActivityPrincipal not loaded');
      renderCouncillorActivityPrincipal(el);
      break;
    case 'a-grievances':
      if (typeof renderGrievancesPrincipal !== 'function') throw new Error('renderGrievancesPrincipal not loaded');
      renderGrievancesPrincipal(el);
      break;
    case 'a-fee':
      if (typeof renderFeeCollectionsPrincipal !== 'function') throw new Error('renderFeeCollectionsPrincipal not loaded');
      renderFeeCollectionsPrincipal(el);
      break;
    
    default:
      console.warn('[Router] Unknown route:', page, '| Available:', getAvailableRoutes(currentRole));
      el.innerHTML = `<div style="padding: 24px; background: #fef2f2; border-left: 4px solid #dc2626; border-radius: 4px;">
        <h2 style="color: #dc2626; margin: 0 0 8px 0;">❌ Unknown Route</h2>
        <p style="margin: 0 0 12px 0; color: #666;"><strong>Route ID:</strong> <code style="background: #fff; padding: 2px 6px; border-radius: 3px;">${page}</code></p>
        <p style="margin: 0 0 12px 0; color: #666;"><strong>Role:</strong> ${currentRole}</p>
        <div style="background: white; padding: 12px; border-radius: 4px; font-family: monospace; font-size: 0.85rem; color: #333;">
          <strong>Available routes for ${currentRole}:</strong><br>
          ${getAvailableRoutes(currentRole).map(r => `• ${r}`).join('<br>')}
        </div>
      </div>`;
  }
  } catch (error) {
    console.error('[renderPage] ❌ Unexpected error during routing:', error.message);
    console.error('[renderPage] Stack:', error.stack);
    el.innerHTML = `<div style="padding: 24px; background: #fee2e2; border-left: 4px solid #991b1b; border-radius: 4px;">
      <h2 style="color: #991b1b; margin: 0 0 8px 0;">❌ Critical Error</h2>
      <p style="margin: 0 0 4px 0; color: #7f1d1d;"><strong>Error:</strong> ${error.message}</p>
      <p style="margin: 0 0 12px 0; color: #7f1d1d;"><strong>Check browser console (F12) for details.</strong></p>
      <div style="background: white; padding: 12px; border-radius: 4px; font-family: monospace; font-size: 0.75rem; color: #dc2626; overflow-x: auto;">
        ${error.stack.split('\\n').slice(0, 3).map(line => `<div>${line.trim()}</div>`).join('')}
      </div>
    </div>`;
  }
}

// Helper: Get available routes for a role
function getAvailableRoutes(role) {
  const routes = {
    'student': ['dashboard', 'attendance', 'marks', 'fees', 'wallet', 'chat', 'notifications', 'remarks', 'leave', 'grievance', 'profile'],
    'parent': ['p-dashboard', 'p-attendance', 'p-marks', 'p-fees', 'wallet', 'p-chat', 'p-notifications', 'p-leave', 'p-profile'],
    'councillor': ['c-dashboard', 'c-students', 'c-queries', 'c-remarks', 'c-send', 'c-leaves'],
    'admin': ['a-overview', 'a-broadcast', 'a-councillors', 'a-grievances', 'a-fee']
  };
  return routes[role] || [];
}

// Logout function
function logout() {
  currentRole = null;
  collapsedSidebar = false;
  sessionStorage.removeItem('sidebarCollapsed');
  renderLoginPage();
}
