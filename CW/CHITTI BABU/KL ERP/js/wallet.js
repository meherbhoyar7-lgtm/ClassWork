// ==========================================
// KL WALLET PAGE
// ==========================================

function renderWalletPage(el) {
  const wallet = MOCK_DATA.wallet;
  const tuitionPercent = (wallet.tuition.saved / wallet.tuition.target) * 100;
  const hostelPercent = (wallet.hostel.saved / wallet.hostel.target) * 100;
  const depositFormOpen = sessionStorage.getItem('walletDepositOpen') === 'true';
  const depositWalletType = sessionStorage.getItem('walletDepositType') || 'tuition';

  // Success toast if needed
  const lastDeposit = sessionStorage.getItem('lastDepositAmount');
  let toast = '';
  if (lastDeposit) {
    toast = `
      <div class="alert-banner alert-success slide-in" style="margin-bottom: 20px;">
        ✅ Deposit successful! Amount: ₹${lastDeposit} · Receipt sent to email
      </div>
    `;
    sessionStorage.removeItem('lastDepositAmount');
  }

  // Low balance warning
  let warning = '';
  const tuitionDaysLeft = Math.floor((new Date(wallet.tuition.due) - new Date()) / (1000 * 60 * 60 * 24));
  if (wallet.tuition.saved < (wallet.tuition.target * 0.8) && tuitionDaysLeft <= 7) {
    warning = `
      <div class="alert-banner alert-warning slide-in" style="margin-bottom: 20px;">
        ⚠️ Low Balance Alert: Tuition wallet below 80% with ${tuitionDaysLeft} days left
      </div>
    `;
  }

  const walletCards = `
    <div class="grid-2">
      <div class="card wallet-card">
        <div class="wallet-header" style="background: linear-gradient(135deg, #4338ca, #6366f1); color: white; padding: 16px; margin: -20px -20px 16px -20px; border-radius: 12px 12px 0 0;">
          <h3 style="margin: 0; color: white;">🎓 Tuition Fee Wallet</h3>
          <div style="font-size: 0.875rem; opacity: 0.9;">Semester 5 · Due: ${wallet.tuition.due}</div>
        </div>
        <div style="text-align: center; margin-bottom: 16px;">
          <div style="width: 96px; height: 96px; margin: 0 auto;">
            ${walletRingChart(tuitionPercent, 96)}
          </div>
        </div>
        <div class="wallet-stats">
          <div class="wallet-stat">
            <span class="stat-label">Target Amount</span>
            <span class="stat-value" style="color: #4338ca;">₹${wallet.tuition.target}</span>
          </div>
          <div class="wallet-stat">
            <span class="stat-label">Saved So Far</span>
            <span class="stat-value" style="color: #059669;">₹${wallet.tuition.saved}</span>
          </div>
          <div class="wallet-stat">
            <span class="stat-label">Remaining</span>
            <span class="stat-value" style="color: #d97706;">₹${wallet.tuition.remaining}</span>
          </div>
        </div>
        <button class="btn-primary" style="width: 100%; margin-top: 16px;" onclick="toggleDepositForm('tuition')">
          💳 Deposit to Tuition Wallet
        </button>
      </div>

      <div class="card wallet-card">
        <div class="wallet-header" style="background: linear-gradient(135deg, #14b8a6, #0d9488); color: white; padding: 16px; margin: -20px -20px 16px -20px; border-radius: 12px 12px 0 0;">
          <h3 style="margin: 0; color: white;">🏠 Hostel Fee Wallet</h3>
          <div style="font-size: 0.875rem; opacity: 0.9;">Semester 5 · Due: ${wallet.hostel.due}</div>
        </div>
        <div style="text-align: center; margin-bottom: 16px;">
          <div style="width: 96px; height: 96px; margin: 0 auto;">
            ${walletRingChart(hostelPercent, 96)}
          </div>
        </div>
        <div class="wallet-stats">
          <div class="wallet-stat">
            <span class="stat-label">Target Amount</span>
            <span class="stat-value" style="color: #14b8a6;">₹${wallet.hostel.target}</span>
          </div>
          <div class="wallet-stat">
            <span class="stat-label">Saved So Far</span>
            <span class="stat-value" style="color: #059669;">₹${wallet.hostel.saved}</span>
          </div>
          <div class="wallet-stat">
            <span class="stat-label">Remaining</span>
            <span class="stat-value" style="color: #d97706;">₹${wallet.hostel.remaining}</span>
          </div>
        </div>
        <button class="btn-primary" style="width: 100%; margin-top: 16px;" onclick="toggleDepositForm('hostel')">
          💳 Deposit to Hostel Wallet
        </button>
      </div>
    </div>
  `;

  const depositForm = depositFormOpen ? `
    <div class="card" style="background: var(--surf-2); margin: 20px 0;">
      <h3 style="margin-top: 0;">💳 Deposit to ${depositWalletType === 'tuition' ? 'Tuition' : 'Hostel'} Wallet</h3>
      <p style="color: var(--txt-2); margin-bottom: 16px;">Minimum ₹100. Money transfers instantly to KL University escrow account.</p>
      
      <div style="margin-bottom: 16px;">
        <label style="display: block; font-size: 0.875rem; font-weight: 600; margin-bottom: 8px; color: var(--txt-3);">AMOUNT</label>
        <div style="display: flex; align-items: center; gap: 8px;">
          <span style="font-size: 1rem; color: var(--txt-2);">₹</span>
          <input type="number" id="deposit-amount" placeholder="0" class="form-input" style="font-size: 1.25rem; font-weight: 600; border: 2px solid var(--brand);" min="100" oninput="updateDepositPreview()">
        </div>
      </div>

      <div style="margin-bottom: 16px;">
        <label style="display: block; font-size: 0.875rem; font-weight: 600; margin-bottom: 8px; color: var(--txt-3);">QUICK SELECT</label>
        <div style="display: flex; gap: 8px; flex-wrap: wrap;">
          <button class="quick-amount-btn" onclick="setDepositAmount(500)">₹500</button>
          <button class="quick-amount-btn" onclick="setDepositAmount(1000)">₹1,000</button>
          <button class="quick-amount-btn" onclick="setDepositAmount(2000)">₹2,000</button>
          <button class="quick-amount-btn" onclick="setDepositAmount(5000)">₹5,000</button>
          <button class="quick-amount-btn" onclick="setDepositAmount(10000)">₹10,000</button>
        </div>
      </div>

      <div style="margin-bottom: 16px;">
        <label style="display: block; font-size: 0.875rem; font-weight: 600; margin-bottom: 8px; color: var(--txt-3);">PAYMENT METHOD</label>
        <div style="display: grid; grid-template-columns: repeat(2, 1fr); gap: 8px;">
          <button class="payment-method active" onclick="selectPaymentMethod(this)">📱 UPI</button>
          <button class="payment-method" onclick="selectPaymentMethod(this)">🏦 Net Banking</button>
          <button class="payment-method" onclick="selectPaymentMethod(this)">💳 Debit Card</button>
          <button class="payment-method" onclick="selectPaymentMethod(this)">💎 Credit Card</button>
        </div>
      </div>

      <div id="deposit-preview" style="background: var(--surf); padding: 16px; border-radius: 8px; margin-bottom: 16px; display: none;">
        <div style="font-size: 0.875rem; color: var(--txt-2); margin-bottom: 8px;">PREVIEW</div>
        <div style="display: flex; justify-content: space-between; margin-bottom: 8px;">
          <span>New Balance:</span>
          <span style="font-weight: 600; color: var(--brand);" id="preview-balance">₹0</span>
        </div>
        <div style="display: flex; justify-content: space-between; margin-bottom: 8px;">
          <span>New Progress:</span>
          <span style="font-weight: 600;" id="preview-progress">0%</span>
        </div>
        <div id="preview-message" style="margin-top: 12px; padding: 8px; background: #dcfce7; border-radius: 6px; color: #166534; display: none;">
          🎉 This deposit will complete the wallet! Fee auto-confirmed.
        </div>
      </div>

      <div style="display: flex; gap: 8px;">
        <button class="btn-primary" style="flex: 1;" onclick="confirmDeposit()">Confirm Deposit</button>
        <button class="btn-outline" onclick="toggleDepositForm()">Cancel</button>
      </div>
    </div>
  ` : '';

  const transactionHistory = `
    <div class="card">
      <div class="card-header">
        <h3>📜 Deposit History</h3>
      </div>
      <div style="display: flex; gap: 8px; margin-bottom: 16px;">
        <button class="tab-btn active" onclick="filterTransactions('all')">All</button>
        <button class="tab-btn" onclick="filterTransactions('tuition')">Tuition</button>
        <button class="tab-btn" onclick="filterTransactions('hostel')">Hostel</button>
      </div>
      <table class="data-table">
        <thead>
          <tr>
            <th>Date</th>
            <th>Wallet</th>
            <th>Amount</th>
            <th>Method</th>
            <th>Ref#</th>
            <th>Status</th>
          </tr>
        </thead>
        <tbody>
          ${wallet.transactions.map(t => `
            <tr>
              <td>${t.date}</td>
              <td><span class="pill" style="background: ${t.type === 'Tuition' ? '#dbeafe' : '#ccfbf1'}; color: ${t.type === 'Tuition' ? '#0c4a6e' : '#134e4a'};">${t.type}</span></td>
              <td style="color: #059669; font-weight: 600;">₹${t.amount}</td>
              <td>${t.method}</td>
              <td><span style="font-family: var(--font-mono); background: var(--surf-2); padding: 2px 6px; border-radius: 4px; font-size: 0.75rem;">${t.id}</span></td>
              <td><span class="pill pill-success">Success</span></td>
            </tr>
          `).join('')}
        </tbody>
      </table>
    </div>
  `;

  const autoPaySettings = `
    <div class="card">
      <h3>⚙️ Auto-Pay Settings</h3>
      <div style="display: flex; flex-direction: column; gap: 12px;">
        <div style="display: flex; justify-content: space-between; align-items: center;">
          <span>Auto-confirm when tuition wallet is full</span>
          <input type="checkbox" checked>
        </div>
        <div style="display: flex; justify-content: space-between; align-items: center;">
          <span>Auto-confirm when hostel wallet is full</span>
          <input type="checkbox" checked>
        </div>
        <div style="display: flex; justify-content: space-between; align-items: center;">
          <span>Low balance reminder 7 days before due date</span>
          <input type="checkbox" checked>
        </div>
        <div style="display: flex; justify-content: space-between; align-items: center;">
          <span>WhatsApp deposit receipts</span>
          <input type="checkbox">
        </div>
      </div>
    </div>
  `;

  const howItWorks = `
    <div class="card">
      <h3>ℹ️ How It Works</h3>
      <div style="display: grid; grid-template-columns: repeat(auto-fit, minmax(200px, 1fr)); gap: 16px;">
        <div style="border-left: 3px solid var(--brand); padding-left: 12px;">
          <div style="font-weight: 600; margin-bottom: 4px;">1. Add Money Anytime</div>
          <div style="font-size: 0.875rem; color: var(--txt-2);">₹100 minimum via UPI, net banking, or card</div>
        </div>
        <div style="border-left: 3px solid var(--brand); padding-left: 12px;">
          <div style="font-weight: 600; margin-bottom: 4px;">2. Direct Transfer</div>
          <div style="font-size: 0.875rem; color: var(--txt-2);">Money goes to KL University escrow account</div>
        </div>
        <div style="border-left: 3px solid var(--brand); padding-left: 12px;">
          <div style="font-weight: 600; margin-bottom: 4px;">3. Auto-Confirmation</div>
          <div style="font-size: 0.875rem; color: var(--txt-2);">Fee marked "Paid" when wallet reaches 100%</div>
        </div>
        <div style="border-left: 3px solid var(--brand); padding-left: 12px;">
          <div style="font-weight: 600; margin-bottom: 4px;">4. Instant Notify</div>
          <div style="font-size: 0.875rem; color: var(--txt-2);">All parties notified instantly of balance</div>
        </div>
      </div>
      <div style="background: var(--surf-2); padding: 12px; border-radius: 8px; margin-top: 16px; font-size: 0.875rem; color: var(--txt-2);">
        <strong>Wallet Rules:</strong> Non-refundable once semester begins. Excess amounts apply to next semester. Multiple bank accounts & UPI IDs allowed. PCI-DSS compliant.
      </div>
    </div>
  `;

  el.innerHTML = `
    <div class="page-header">
      <h2>👛 KL Wallet</h2>
      <p>Save semester fees online. Every deposit secured in university escrow account.</p>
    </div>
    ${toast}
    ${warning}
    ${walletCards}
    ${depositForm}
    ${transactionHistory}
    ${autoPaySettings}
    ${howItWorks}
  `;
}

function toggleDepositForm(type = null) {
  if (type) {
    sessionStorage.setItem('walletDepositOpen', 'true');
    sessionStorage.setItem('walletDepositType', type);
  } else {
    sessionStorage.removeItem('walletDepositOpen');
  }
  renderWalletPage(document.getElementById('page-content'));
}

function setDepositAmount(amount) {
  document.getElementById('deposit-amount').value = amount;
  updateDepositPreview();
}

function selectPaymentMethod(btn) {
  document.querySelectorAll('.payment-method').forEach(b => b.classList.remove('active'));
  btn.classList.add('active');
}

function updateDepositPreview() {
  const amount = parseInt(document.getElementById('deposit-amount').value) || 0;
  const wallet = MOCK_DATA.wallet;
  const depositType = sessionStorage.getItem('walletDepositType');
  const walletData = depositType === 'tuition' ? wallet.tuition : wallet.hostel;

  const preview = document.getElementById('deposit-preview');
  if (amount >= 100) {
    const newBalance = walletData.saved + amount;
    const newPercent = Math.round((newBalance / walletData.target) * 100);
    const isComplete = newBalance >= walletData.target;

    document.getElementById('preview-balance').textContent = `₹${newBalance}`;
    document.getElementById('preview-progress').textContent = `${newPercent}%`;

    const message = document.getElementById('preview-message');
    if (isComplete) {
      message.textContent = `🎉 This deposit will complete the wallet! Fee auto-confirmed. ${newBalance > walletData.target ? 'Excess ₹' + (newBalance - walletData.target) + ' applied to next semester' : ''}`;
      message.style.display = 'block';
    } else {
      message.style.display = 'none';
    }

    preview.style.display = 'block';
  } else {
    preview.style.display = 'none';
  }
}

function confirmDeposit() {
  const amount = parseInt(document.getElementById('deposit-amount').value) || 0;
  if (amount < 100) {
    alert('Minimum deposit is ₹100');
    return;
  }

  const wallet = MOCK_DATA.wallet;
  const depositType = sessionStorage.getItem('walletDepositType');
  const walletData = depositType === 'tuition' ? wallet.tuition : wallet.hostel;

  walletData.saved += amount;
  walletData.remaining = Math.max(0, walletData.target - walletData.saved);

  // Add transaction
  const newTransaction = {
    id: `KLW${Math.floor(Math.random() * 100000)}`,
    date: new Date().toISOString().split('T')[0],
    type: depositType === 'tuition' ? 'Tuition' : 'Hostel',
    amount: amount,
    method: document.querySelector('.payment-method.active').textContent.trim(),
    status: 'Success'
  };
  wallet.transactions.unshift(newTransaction);

  // Show success toast
  sessionStorage.setItem('lastDepositAmount', amount);
  sessionStorage.removeItem('walletDepositOpen');

  renderWalletPage(document.getElementById('page-content'));
}

function filterTransactions(filter) {
  // Filter logic
  renderWalletPage(document.getElementById('page-content'));
}

function walletRingChart(percentage, size = 96) {
  const circumference = 2 * Math.PI * (size / 2 - 6);
  const offset = circumference * (1 - percentage / 100);
  
  let ringColor = '#0284c7';
  if (percentage >= 100) ringColor = '#059669';
  else if (percentage >= 60) ringColor = '#d97706';

  return `<svg width="${size}" height="${size}" viewBox="0 0 ${size} ${size}" style="transform: rotate(-90deg);">
    <circle cx="${size/2}" cy="${size/2}" r="${size/2 - 6}" fill="none" stroke="var(--border)" stroke-width="6" />
    <circle cx="${size/2}" cy="${size/2}" r="${size/2 - 6}" fill="none" stroke="${ringColor}" stroke-width="6"
      stroke-dasharray="${circumference}" stroke-dashoffset="${offset}"
      style="transition: stroke-dashoffset 0.8s ease; stroke-linecap: round;" />
    <text x="${size/2}" y="${size/2}" text-anchor="middle" dy="0.3em" font-size="${size/2.5}" font-weight="700" fill="var(--txt-1)" style="transform: rotate(90deg); transform-origin: ${size/2}px ${size/2}px;">
      ${Math.round(percentage)}%
    </text>
  </svg>`;
}
