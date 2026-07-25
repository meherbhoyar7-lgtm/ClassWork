// ==========================================
// ROLE-SPECIFIC DATA — Councillor & Principal
// ==========================================

const ROLE_DATA = {
  councillor: {
    name: 'Dr. S. Ramesh',
    department: 'CSE Department',
    cabin: 'C-Block, Room 304',
    email: 's.ramesh@kluniversity.in',
    phone: '+91 87654 32109',
    online: true,
    assignedStudents: 30,
    
    // Summary stats
    stats: {
      attendanceAlerts: 5,
      feeDues: 8,
      openQueries: 3,
      pendingLeaves: 2
    },

    // Students needing attention
    studentsAlert: [
      { id: '2500031378', name: 'Arjun Kumar', alerts: ['attendance: CN <65%', 'marks: SE low'] },
      { id: '2500031379', name: 'Bharati Singh', alerts: ['fee: due'] },
      { id: '2500031380', name: 'Chirag Patel', alerts: ['attendance: DBMS <65%'] }
    ],

    // Queries & Alerts
    queries: [
      { id: 'Q-001', from: 'Ravi Kumar (Parent)', student: 'Arjun Kumar (2500031378)', message: 'Why is attendance low in CN?', type: 'Query', status: 'Open', time: '2 hours ago' },
      { id: 'Q-002', message: 'Student Arjun Kumar attendance in CN < 65%', type: 'Alert', status: 'Open', time: '5 hours ago' },
      { id: 'Q-003', from: 'Sunita Bhoyar (Parent)', student: 'Bharati Singh (2500031379)', message: 'Can we discuss exam preparation?', type: 'Query', status: 'Open', time: '1 day ago' }
    ],

    // All 30 student roster
    students: [
      { id: '2500031378', name: 'Arjun Kumar', attendance: 73, mid1: 20.2, fee: 'Partially Paid', alerts: 2 },
      { id: '2500031379', name: 'Bharati Singh', attendance: 68, mid1: 18.5, fee: 'Due', alerts: 1 },
      { id: '2500031380', name: 'Chirag Patel', attendance: 71, mid1: 21, fee: 'Paid', alerts: 1 },
      { id: '2500031381', name: 'Disha Reddy', attendance: 85, mid1: 24, fee: 'Paid', alerts: 0 },
      { id: '2500031382', name: 'Eshwar Kumar', attendance: 62, mid1: 16, fee: 'Partially Paid', alerts: 2 }
    ],

    leavePending: [
      { id: 'L-001', student: 'Arjun Kumar', dates: '2026-03-25', reason: 'Family event', submitted: '2026-03-20', status: 'Pending', note: '' },
      { id: 'L-002', student: 'Chirag Patel', dates: '2026-03-22 to 2026-03-24', reason: 'Medical', submitted: '2026-03-21', status: 'Pending', note: '' }
    ]
  },

  principal: {
    name: 'Prof. K. Venkat Rao',
    title: 'Principal, KL University',
    email: 'principal@kluniversity.in',
    id: 'PRIN-KLU-001',

    stats: {
      totalStudents: 4200,
      totalFaculty: 320,
      totalCouncillors: 140,
      attendanceAlerts: 312,
      openGrievances: 47
    },

    collections: {
      totalCollected: 18450000,
      totalOutstanding: 4830000,
      walletTotal: 1250000,
      categories: [
        { name: 'Tuition Fee', collected: 12500000, outstanding: 3200000, rate: 80 },
        { name: 'Hostel Fee', collected: 3800000, outstanding: 950000, rate: 80 },
        { name: 'Exam Fee', collected: 1400000, outstanding: 180000, rate: 89 },
        { name: 'Bus Fee', collected: 650000, outstanding: 350000, rate: 65 },
        { name: 'Library Fee', collected: 100000, outstanding: 150000, rate: 40 }
      ]
    },

    branches: [
      { name: 'CSE', students: 1200, attendance: 79, feeCollection: 86 },
      { name: 'ECE', students: 800, attendance: 81, feeCollection: 87 },
      { name: 'EEE', students: 500, attendance: 77, feeCollection: 79 },
      { name: 'MECH', students: 600, attendance: 75, feeCollection: 85 },
      { name: 'CIVIL', students: 400, attendance: 82, feeCollection: 90 },
      { name: 'IT', students: 700, attendance: 80, feeCollection: 86 }
    ],

    councillors: [
      { name: 'Dr. S. Ramesh', department: 'CSE', students: 30, remarks: 156, meetings: 42, messages: 238, lastActive: '10 mins ago', status: 'Active' },
      { name: 'Dr. Priya Sharma', department: 'ECE', students: 28, remarks: 142, meetings: 38, messages: 205, lastActive: '2 hours ago', status: 'Active' },
      { name: 'Prof. Rajesh Gupta', department: 'EEE', students: 25, remarks: 118, meetings: 31, messages: 156, lastActive: '5 days ago', status: 'Inactive' }
    ],

    grievances: [
      { id: 'GRV-0001', subject: 'Lab access timing', student: 'Arjun Kumar', category: 'Infrastructure', status: 'Open', priority: 'Medium', date: '2026-03-18' },
      { id: 'GRV-0002', subject: 'Exam schedule conflict', student: 'Bharati Singh', category: 'Academic', status: 'In Progress', priority: 'High', date: '2026-03-10' },
      { id: 'GRV-0003', subject: 'Hostel wifi issue', student: 'Chirag Patel', category: 'Infrastructure', status: 'Open', priority: 'High', date: '2026-03-08' }
    ]
  }
};
