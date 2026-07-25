// User storage
let users = JSON.parse(localStorage.getItem('users')) || [];
let currentUser = null;

// Internship data
const internships = [
    { id: 1, title: "Front-End Developer (React)", company: "TechNova Solutions", location: "Bangalore", stipend: 18000, duration: "medium", category: "Software", remote: false, description: "Build responsive web apps using React, TypeScript, and modern UI libraries." },
    { id: 2, title: "Digital Marketing Intern", company: "Marketing Mavericks", location: "Remote", stipend: 10000, duration: "short", category: "Marketing", remote: true, description: "Manage social media campaigns, SEO, and Google Ads." },
    { id: 3, title: "Financial Analyst Intern", company: "Global Finance", location: "Mumbai", stipend: 25000, duration: "medium", category: "Finance", remote: false, description: "Analyze financial statements and assist investment research." },
    { id: 4, title: "Content Writer Internship", company: "Creative Hub", location: "Remote", stipend: 0, duration: "short", category: "Content", remote: true, description: "Write blogs, social posts, and SEO content. PPO available." },
    { id: 5, title: "UI/UX Designer Intern", company: "Design First Studio", location: "Pune", stipend: 12000, duration: "medium", category: "Design", remote: false, description: "Design interfaces using Figma for web/mobile apps." },
    { id: 6, title: "Backend Developer (Node.js)", company: "CodeCrafters", location: "Delhi", stipend: 22000, duration: "medium", category: "Software", remote: false, description: "Build REST APIs with Node.js, Express, and MongoDB." },
    { id: 7, title: "Data Analyst Intern", company: "Insight Analytics", location: "Remote", stipend: 15000, duration: "long", category: "Finance", remote: true, description: "Analyze data using Python, SQL, and Tableau." },

    { id: 8, title: "Software Engineer Intern", company: "Google India", location: "Bengaluru", stipend: 80000, duration: "medium", category: "Software", remote: false, description: "Contribute to large-scale systems and tools with mentorship from senior engineers." },
    { id: 9, title: "SDE Intern (Cloud)", company: "Microsoft India", location: "Hyderabad", stipend: 70000, duration: "medium", category: "Software", remote: false, description: "Build cloud services on Azure and work with distributed systems." },
    { id: 10, title: "Data Science Intern", company: "Amazon India", location: "Bengaluru", stipend: 55000, duration: "short", category: "Software", remote: false, description: "Apply ML models to real business problems using large-scale datasets." },
    { id: 11, title: "Smart Hiring Intern", company: "TCS", location: "PAN India", stipend: 20000, duration: "medium", category: "Software", remote: true, description: "Work on enterprise applications, modernization projects, and cloud migrations." },
    { id: 12, title: "InStep Global Intern", company: "Infosys", location: "Bengaluru", stipend: 40000, duration: "short", category: "Software", remote: false, description: "Collaborate on innovation projects in digital, AI, and cybersecurity domains." },
    { id: 13, title: "Consulting Intern", company: "Deloitte India", location: "Gurgaon", stipend: 30000, duration: "medium", category: "Finance", remote: false, description: "Support client teams in financial analysis, research, and presentations." },
    { id: 14, title: "Digital Platforms Intern", company: "Reliance Jio", location: "Mumbai", stipend: 25000, duration: "short", category: "Software", remote: false, description: "Contribute to scalable consumer apps and telecom product platforms." },
    { id: 15, title: "Cybersecurity Intern", company: "Wipro", location: "Chennai", stipend: 18000, duration: "medium", category: "Software", remote: true, description: "Assist in security monitoring, vulnerability analysis, and incident response." },
    { id: 16, title: "Product Management Intern", company: "Flipkart", location: "Bengaluru", stipend: 45000, duration: "medium", category: "Marketing", remote: false, description: "Work with cross-functional teams to ship new e-commerce features." },
    { id: 17, title: "Civil Engineering Intern", company: "L&T Construction", location: "PAN India", stipend: 22000, duration: "short", category: "Design", remote: false, description: "Support project execution, drawings, and on-site coordination for infra projects." },

    // New extra internships to reach 30
    { id: 18, title: "Android Developer Intern", company: "AppWorks Labs", location: "Remote", stipend: 12000, duration: "short", category: "Software", remote: true, description: "Build and maintain Android apps using Kotlin and modern Android libraries." },
    { id: 19, title: "Full Stack Intern (MERN)", company: "StackForge", location: "Bangalore", stipend: 20000, duration: "medium", category: "Software", remote: false, description: "Develop MERN stack applications with focus on performance and scalability." },
    { id: 20, title: "Machine Learning Intern", company: "AI Vision Labs", location: "Hyderabad", stipend: 18000, duration: "medium", category: "Software", remote: true, description: "Train and evaluate ML models for computer vision and NLP tasks." },
    { id: 21, title: "Cloud DevOps Intern", company: "CloudBridge", location: "Pune", stipend: 15000, duration: "medium", category: "Software", remote: true, description: "Work on CI/CD pipelines, Docker, Kubernetes, and cloud infra automation." },
    { id: 22, title: "Business Analyst Intern", company: "GrowthSphere", location: "Delhi", stipend: 10000, duration: "short", category: "Finance", remote: false, description: "Analyze business metrics and build dashboards for leadership teams." },
    { id: 23, title: "Social Media & Brand Intern", company: "ViralBoost Media", location: "Mumbai", stipend: 8000, duration: "short", category: "Marketing", remote: true, description: "Plan content calendars and optimize campaigns for Instagram and LinkedIn." },
    { id: 24, title: "Graphic Design Intern", company: "PixelCraft Studio", location: "Remote", stipend: 7000, duration: "short", category: "Design", remote: true, description: "Design creatives, banners, and social media visuals using Figma and Photoshop." },
    { id: 25, title: "Operations Intern", company: "QuickKart Logistics", location: "Delhi", stipend: 9000, duration: "medium", category: "Finance", remote: false, description: "Support daily operations, vendor coordination, and shipment tracking." },
    { id: 26, title: "Data Engineering Intern", company: "DataPipeline Co.", location: "Bangalore", stipend: 22000, duration: "long", category: "Software", remote: false, description: "Build ETL workflows, manage data pipelines, and work with big data tools." },
    { id: 27, title: "QA & Automation Intern", company: "TestMatrix", location: "Chennai", stipend: 14000, duration: "medium", category: "Software", remote: true, description: "Create automation scripts, write test cases, and improve product quality." },
    { id: 28, title: "Product Design Intern", company: "BrightUI Labs", location: "Bengaluru", stipend: 16000, duration: "medium", category: "Design", remote: false, description: "Craft user flows, wireframes, and prototypes for web and mobile products." },
    { id: 29, title: "HR & Talent Intern", company: "PeopleFirst HR", location: "Pune", stipend: 6000, duration: "short", category: "Marketing", remote: true, description: "Assist in hiring, screening candidates, and managing internship programs." },
    { id: 30, title: "Blockchain Developer Intern", company: "ChainX Innovations", location: "Remote", stipend: 20000, duration: "long", category: "Software", remote: true, description: "Develop smart contracts and DApps using Solidity and Ethereum tools." }
];


// DOM
const splash = document.getElementById("splash");
const dashboard = document.getElementById("dashboard");
const btnStart = document.getElementById("btnStart");

const internshipList = document.getElementById("internshipList");
const resultsCount = document.getElementById("resultsCount");
const authModal = document.getElementById("authModal");
const profileModal = document.getElementById("profileModal");
const detailsModal = document.getElementById("detailsModal");
const applyModal = document.getElementById("applyModal");

// Auth elements
const btnLogin = document.getElementById("btnLogin");
const btnRegister = document.getElementById("btnRegister");
const profileBtn = document.getElementById("profileBtn");
const loginForm = document.getElementById("loginForm");
const registerForm = document.getElementById("registerForm");
const loginMessage = document.getElementById("loginMessage");
const registerMessage = document.getElementById("registerMessage");

// Search & filter
const keywordInput = document.getElementById("keyword");
const locationInput = document.getElementById("location");
const btnSearch = document.getElementById("btnSearch");
const btnClearFilters = document.getElementById("btnClearFilters");

const filters = {
    remote: document.getElementById("filterRemote"),
    bangalore: document.getElementById("filterBangalore"),
    mumbai: document.getElementById("filterMumbai"),
    delhi: document.getElementById("filterDelhi"),
    stipend10k: document.getElementById("filterStipend10k"),
    stipend20k: document.getElementById("filterStipend20k"),
    unpaid: document.getElementById("filterUnpaid"),
    software: document.getElementById("filterSoftware"),
    marketing: document.getElementById("filterMarketing"),
    finance: document.getElementById("filterFinance"),
    design: document.getElementById("filterDesign"),
    durationShort: document.getElementById("durationShort"),
    durationMedium: document.getElementById("durationMedium"),
    durationLong: document.getElementById("durationLong")
};

// Init
document.addEventListener('DOMContentLoaded', () => {
    btnStart.addEventListener("click", startApp);
    setupEventListeners();
    checkAuthState();
    // Render initial (when directly on dashboard after reload)
    renderInternships(internships);
});

function startApp() {
    splash.classList.remove("active");
    dashboard.classList.add("active");
    renderInternships(internships);
}

function setupEventListeners() {
    // Search
    btnSearch.addEventListener("click", filterInternships);
    keywordInput.addEventListener("input", filterInternships);
    locationInput.addEventListener("input", filterInternships);

    // Filter change
    Object.values(filters).forEach(f => {
        if (f) f.addEventListener("change", filterInternships);
    });

    btnClearFilters.addEventListener("click", clearFilters);

    // Auth
    btnLogin.addEventListener("click", () => openAuthModal('login'));
    btnRegister.addEventListener("click", () => openAuthModal('register'));
    profileBtn.addEventListener("click", openProfileModal);

    loginForm.addEventListener('submit', handleLogin);
    registerForm.addEventListener('submit', handleRegister);

    // Tabs
    document.querySelectorAll('.tab-btn').forEach(btn => {
        btn.addEventListener('click', (e) => {
            const tab = e.target.dataset.tab;
            switchTab(tab);
        });
    });

    // Close modals
    document.getElementById("modalClose").addEventListener("click", () => closeModal('authModal'));
    document.getElementById("profileClose").addEventListener("click", () => closeModal('profileModal'));
    document.getElementById("profileCloseBtn").addEventListener("click", () => closeModal('profileModal'));
    document.getElementById("detailsClose").addEventListener("click", () => closeModal('detailsModal'));
    document.getElementById("applyClose").addEventListener("click", () => closeModal('applyModal'));

    authModal.addEventListener("click", e => { if (e.target === authModal) closeModal('authModal'); });
    profileModal.addEventListener("click", e => { if (e.target === profileModal) closeModal('profileModal'); });
    detailsModal.addEventListener("click", e => { if (e.target === detailsModal) closeModal('detailsModal'); });
    applyModal.addEventListener("click", e => { if (e.target === applyModal) closeModal('applyModal'); });

    // Apply form
    document.getElementById("applyForm").addEventListener("submit", handleApply);
}

/* Filtering */
function filterInternships() {
    const keyword = keywordInput.value.toLowerCase().trim();
    const locationFilter = locationInput.value.toLowerCase().trim();

    const list = internships.filter(intern => {
        const matchesKeyword =
            !keyword ||
            intern.title.toLowerCase().includes(keyword) ||
            intern.company.toLowerCase().includes(keyword);

        const matchesLocation =
            !locationFilter ||
            intern.location.toLowerCase().includes(locationFilter) ||
            (locationFilter === 'remote' && intern.remote);

        const isRemote = filters.remote.checked ? intern.remote : true;
        const isBangalore = filters.bangalore.checked ? intern.location === 'Bangalore' : true;
        const isMumbai = filters.mumbai.checked ? intern.location === 'Mumbai' : true;
        const isDelhi = filters.delhi.checked ? intern.location === 'Delhi' : true;

        const stipend10k = filters.stipend10k.checked ? intern.stipend >= 10000 : true;
        const stipend20k = filters.stipend20k.checked ? intern.stipend >= 20000 : true;
        const unpaid = filters.unpaid.checked ? intern.stipend === 0 : true;

        const categorySoftware = filters.software.checked ? intern.category === 'Software' : true;
        const categoryMarketing = filters.marketing.checked ? intern.category === 'Marketing' : true;
        const categoryFinance = filters.finance.checked ? intern.category === 'Finance' : true;
        const categoryDesign = filters.design.checked ? intern.category === 'Design' : true;

        // Duration (radio: if any is checked, require match)
        let durationMatch = true;
        if (filters.durationShort.checked || filters.durationMedium.checked || filters.durationLong.checked) {
            durationMatch = false;
            if (filters.durationShort.checked && intern.duration === 'short') durationMatch = true;
            if (filters.durationMedium.checked && intern.duration === 'medium') durationMatch = true;
            if (filters.durationLong.checked && intern.duration === 'long') durationMatch = true;
        }

        return (
            matchesKeyword &&
            matchesLocation &&
            isRemote && isBangalore && isMumbai && isDelhi &&
            stipend10k && stipend20k && unpaid &&
            categorySoftware && categoryMarketing && categoryFinance && categoryDesign &&
            durationMatch
        );
    });

    renderInternships(list);
}

function clearFilters() {
    keywordInput.value = '';
    locationInput.value = '';
    Object.values(filters).forEach(f => {
        if (!f) return;
        if (f.type === 'checkbox' || f.type === 'radio') f.checked = false;
    });
    renderInternships(internships);
}

/* Rendering */
function renderInternships(list) {
    internshipList.innerHTML = '';
    if (!list || list.length === 0) {
        resultsCount.textContent = 'Found 0 internships';
        internshipList.innerHTML = '<p style="text-align:center; padding:2rem; color:#9ca3af;">No internships match your filters.</p>';
        return;
    }

    resultsCount.textContent = `Found ${list.length} internship${list.length !== 1 ? 's' : ''}`;

    list.forEach(intern => {
        const card = document.createElement('div');
        card.className = 'internship-card';
        card.innerHTML = `
            <h3>${intern.title}</h3>
            <div class="company">${intern.company}</div>
            <div class="location">📍 ${intern.location}${intern.remote ? ' (Remote)' : ''}</div>
            <div class="stipend">💰 ₹${intern.stipend === 0 ? 'Unpaid (PPO)' : intern.stipend.toLocaleString()}</div>
        `;
        card.addEventListener('click', () => openDetails(intern));
        internshipList.appendChild(card);
    });
}

/* Details & Apply */
function openDetails(intern) {
    document.getElementById('modalBody').innerHTML = `
        <h3>${intern.title}</h3>
        <div style="display:grid;grid-template-columns:1fr 1fr;gap:1rem;margin:1rem 0;">
            <div>
                <p><strong>Company:</strong> ${intern.company}</p>
                <p><strong>Location:</strong> ${intern.location}${intern.remote ? ' (Remote)' : ''}</p>
                <p><strong>Stipend:</strong> ₹${intern.stipend === 0 ? 'Unpaid (PPO)' : intern.stipend.toLocaleString()}</p>
            </div>
            <div>
                <p><strong>Duration:</strong> ${intern.duration === 'short' ? '1-3' : intern.duration === 'medium' ? '4-6' : '7+'} months</p>
                <p><strong>Category:</strong> ${intern.category}</p>
            </div>
        </div>
        <p style="background:#020617;padding:1rem;border-radius:12px;border-left:4px solid #6366f1;">${intern.description}</p>
        <div style="display:flex;gap:0.75rem;margin-top:1.4rem;">
            <button class="btn-primary" id="detailsApplyBtn">✅ Apply Now</button>
        </div>
    `;
    detailsModal.classList.add('active');

    document.getElementById('detailsApplyBtn').onclick = () => {
        openApplyModal(intern);
    };
}

function openApplyModal(intern) {
    document.getElementById('applyRole').value = `${intern.title} @ ${intern.company}`;
    if (currentUser) {
        document.getElementById('applyName').value = currentUser.name;
        document.getElementById('applyEmail').value = currentUser.email;
    }
    applyModal.classList.add('active');
}

function handleApply(e) {
    e.preventDefault();
    const resumeFile = document.getElementById('applyResume').files[0];
    const msg = document.getElementById('applyMessage');

    if (!resumeFile || !resumeFile.name.toLowerCase().endsWith('.pdf')) {
        msg.textContent = '❌ Please upload a PDF resume.';
        msg.className = 'auth-message error';
        return;
    }

    msg.textContent = '✅ Application submitted successfully!';
    msg.className = 'auth-message success';
    e.target.reset();
    setTimeout(() => {
        msg.textContent = '';
        closeModal('applyModal');
    }, 1500);
}

/* Auth */
function openAuthModal(defaultTab = 'login') {
    switchTab(defaultTab);
    authModal.classList.add('active');
}

function switchTab(tab) {
    document.querySelectorAll('.tab-btn').forEach(b => b.classList.remove('active'));
    document.querySelectorAll('.tab-content').forEach(c => c.classList.remove('active'));

    document.querySelector(`.tab-btn[data-tab="${tab}"]`).classList.add('active');
    document.getElementById(tab + 'Tab').classList.add('active');

    loginMessage.textContent = '';
    registerMessage.textContent = '';
}

function handleLogin(e) {
    e.preventDefault();
    const email = document.getElementById('loginEmail').value.trim();
    const password = document.getElementById('loginPassword').value;

    const user = users.find(u => u.email === email && u.password === password);
    if (user) {
        currentUser = user;
        localStorage.setItem('currentUser', JSON.stringify(user));
        loginMessage.textContent = '✅ Login successful!';
        loginMessage.className = 'auth-message success';
        setTimeout(() => {
            closeModal('authModal');
            checkAuthState();
        }, 1000);
    } else {
        loginMessage.textContent = '❌ Invalid email or password';
        loginMessage.className = 'auth-message error';
    }
}

function handleRegister(e) {
    e.preventDefault();
    const name = document.getElementById('regName').value.trim();
    const email = document.getElementById('regEmail').value.trim();
    const password = document.getElementById('regPassword').value;
    const phone = document.getElementById('regPhone').value.trim();

    if (users.find(u => u.email === email)) {
        registerMessage.textContent = '❌ Email already registered';
        registerMessage.className = 'auth-message error';
        return;
    }

    const newUser = {
        id: Date.now(),
        name,
        email,
        password,
        phone,
        joined: new Date().toLocaleDateString()
    };
    users.push(newUser);
    localStorage.setItem('users', JSON.stringify(users));

    registerMessage.textContent = '✅ Registration successful! You can now login.';
    registerMessage.className = 'auth-message success';
    setTimeout(() => switchTab('login'), 1000);
}

function checkAuthState() {
    const saved = localStorage.getItem('currentUser');
    if (saved) {
        currentUser = JSON.parse(saved);
        profileBtn.textContent = `👤 ${currentUser.name}`;
        document.getElementById('profileInfo').innerHTML = `
            <strong>${currentUser.name}</strong><br>
            Email: ${currentUser.email}<br>
            Joined: ${currentUser.joined}
        `;
    }
}

function openProfileModal() {
    if (!currentUser) {
        openAuthModal('login');
        return;
    }
    profileModal.classList.add('active');
}

/* Utility */
function closeModal(id) {
    document.getElementById(id).classList.remove('active');
}
