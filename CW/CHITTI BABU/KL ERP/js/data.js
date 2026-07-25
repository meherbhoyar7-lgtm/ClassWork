// ==========================================
// MOCK DATA — Student & Core University Data
// ==========================================

const MOCK_DATA = {
  student: {
    id: '2500031378',
    name: 'Arjun Kumar',
    branch: 'B.Tech CSE',
    semester: 4,
    section: 'A',
    dob: '2005-06-15',
    address: 'H.No 12-3-456, Green Park Colony, Vijayawada, AP 520001',
    email: '2500031378@kluniversity.in',
    phone: '+91 98765 43210',
    cgpa: 8.42,
    rollNumber: '2500031378'
  },

  parent: {
    name: 'Ravi Kumar',
    wardId: null, // SET BY BUG FIX IN APP.JS
    phone: '+91 90123 45678',
    email: 'ravi.kumar@gmail.com',
    motherName: 'Sunita Bhoyar',
    motherPhone: '+91 91234 56789'
  },

  subjects: [
    { code: 'CS2401', name: 'Data Structures', credits: 4 },
    { code: 'CS2402', name: 'DBMS', credits: 4 },
    { code: 'CS2403', name: 'Computer Networks', credits: 3 },
    { code: 'CS2404', name: 'Operating Systems', credits: 4 },
    { code: 'CS2405', name: 'Software Engineering', credits: 3 }
  ],

  attendance: {
    overall: 73.6, // overall semester attendance
    data: [
      { code: 'CS2401', name: 'Data Structures', attended: 37, total: 45, percentage: 82 },
      { code: 'CS2402', name: 'DBMS', attended: 32, total: 45, percentage: 71 },
      { code: 'CS2403', name: 'Computer Networks', attended: 26, total: 40, percentage: 65 },
      { code: 'CS2404', name: 'Operating Systems', attended: 35, total: 45, percentage: 78 },
      { code: 'CS2405', name: 'Software Engineering', attended: 24, total: 40, percentage: 60 }
    ]
  },

  marks: {
    cgpa: 8.42,
    mid1Avg: 20.2,
    classAvg: 61,
    data: [
      { code: 'CS2401', name: 'Data Structures', mid1: 22, mid2: null, internal: 34, final: null, grade: 'A' },
      { code: 'CS2402', name: 'DBMS', mid1: 20, mid2: null, internal: 30, final: null, grade: 'B+' },
      { code: 'CS2403', name: 'Computer Networks', mid1: 17, mid2: null, internal: 28, final: null, grade: 'B' },
      { code: 'CS2404', name: 'Operating Systems', mid1: 23, mid2: null, internal: 36, final: null, grade: 'A+' },
      { code: 'CS2405', name: 'Software Engineering', mid1: 19, mid2: null, internal: 29, final: null, grade: 'B' }
    ]
  },

  exams: [
    { name: 'Mid-2', startDate: '2026-04-07', endDate: '2026-04-12', status: 'Upcoming' },
    { name: 'Final', startDate: '2026-05-15', endDate: '2026-05-28', status: 'Upcoming' }
  ],

  fees: [
    { type: 'Tuition', total: 55000, paid: 32600, balance: 22400, due: '2026-04-30', status: 'Partially Paid' },
    { type: 'Hostel', total: 28000, paid: 28000, balance: 0, due: '2026-01-15', status: 'Paid' },
    { type: 'Exam Fee', total: 3500, paid: 3500, balance: 0, due: '2026-03-01', status: 'Paid' },
    { type: 'Library', total: 350, paid: 0, balance: 350, due: '2026-03-20', status: 'Due' },
    { type: 'Bus Fee', total: 18000, paid: 18000, balance: 0, due: '2026-02-01', status: 'Paid' }
  ],

  paymentHistory: [
    { date: '2026-02-15', description: 'Tuition Installment 2', amount: 15000, mode: 'UPI', receiptNo: 'REC-2026-0215' },
    { date: '2026-01-10', description: 'Hostel Full Payment', amount: 28000, mode: 'NEFT', receiptNo: 'REC-2026-0110' },
    { date: '2026-01-05', description: 'Tuition Installment 1', amount: 17600, mode: 'UPI', receiptNo: 'REC-2026-0105' }
  ],

  remarks: [
    { id: 1, type: 'Academic', content: 'Excellent performance in Data Structures. Keep up the good work!', date: '2026-03-20', councillor: 'Dr. S. Ramesh', locked: false },
    { id: 2, type: 'Attendance', content: 'Attendance in CS2403 dropped below 65%. Attend upcoming classes regularly.', date: '2026-03-15', councillor: 'Dr. S. Ramesh', locked: false },
    { id: 3, type: 'General', content: 'Complete profile information. Excellent engagement in class.', date: '2026-03-01', councillor: 'Dr. S. Ramesh', locked: true }
  ],

  leaves: [
    { id: 1, dates: '2026-03-10 to 2026-03-12', reason: 'Medical emergency', status: 'Approved', submittedOn: '2026-03-09', note: 'Approved with medical certificate', attachment: 'medical.pdf' },
    { id: 2, dates: '2026-03-25', reason: 'Family event', status: 'Pending', submittedOn: '2026-03-20', note: '', attachment: null }
  ],

  grievances: [
    { id: 'GRV-001', subject: 'Lab access timing issue', description: 'Computer lab closing time is too early for evening batch students.', category: 'Infrastructure', status: 'Open', date: '2026-03-18', assignedTo: 'Dr. S. Ramesh', priority: 'Medium' },
    { id: 'GRV-002', subject: 'Exam schedule conflict', description: 'Two exams scheduled on same day', category: 'Academic', status: 'In Progress', date: '2026-03-10', assignedTo: 'Dr. S. Ramesh', priority: 'High' },
    { id: 'GRV-003', subject: 'Fee refund pending', description: 'Already paid duplicate fee amount', category: 'Financial', status: 'Resolved', date: '2026-02-20', assignedTo: 'Dr. S. Ramesh', priority: 'High' }
  ],

  notifications: [
    { id: 1, title: 'Attendance Alert', message: 'CS2403 attendance dropped below 65%', category: 'Academic', type: 'urgent', time: '2 hours ago', read: false },
    { id: 2, title: 'Fee Reminder', message: 'Tuition balance: ₹22,400 due by 2026-04-30', category: 'Finance', type: 'fee', time: '5 hours ago', read: false },
    { id: 3, title: 'Mid-1 Results', message: 'Your Mid-1 results are published. Check Marks page.', category: 'Academic', type: 'marks', time: '1 day ago', read: true },
    { id: 4, title: 'University Update', message: 'Mid-2 exams schedule released. Available under Exams.', category: 'General', type: 'general', time: '2 days ago', read: true }
  ],

  wallet: {
    tuition: { target: 55000, saved: 13500, remaining: 41500, due: '2026-06-01' },
    hostel: { target: 28000, saved: 5000, remaining: 23000, due: '2026-06-01' },
    transactions: [
      { id: 'KLW29481', date: '2026-03-15', type: 'Tuition', amount: 5000, method: 'UPI', status: 'Success' },
      { id: 'KLW29380', date: '2026-03-08', type: 'Tuition', amount: 3500, method: 'Net Banking', status: 'Success' },
      { id: 'KLW29275', date: '2026-03-01', type: 'Hostel', amount: 5000, method: 'UPI', status: 'Success' },
      { id: 'KLW29170', date: '2026-02-22', type: 'Tuition', amount: 2000, method: 'Debit Card', status: 'Success' },
      { id: 'KLW29065', date: '2026-02-15', type: 'Tuition', amount: 3000, method: 'UPI', status: 'Success' }
    ]
  },

  chatMessages: [
    { id: 1, sender: 'councillor', name: 'Dr. Ramesh', message: 'Good morning. CN attendance dropped below 65%. Can you please attend classes regularly?', tag: 'Important', time: '09:30 AM' },
    { id: 2, sender: 'student', name: 'Arjun', message: 'Had medical issue last week, will be regular from Monday.', tag: null, time: '10:15 AM' },
    { id: 3, sender: 'parent', name: 'Ravi Kumar', message: 'This is Arjun\'s father. He was unwell last week. We\'ll ensure he catches up.', tag: null, time: '10:45 AM' },
    { id: 4, sender: 'councillor', name: 'Dr. Ramesh', message: 'Submit medical certificate via Leave module for record.', tag: 'Action Required', time: '11:20 AM' },
    { id: 5, sender: 'student', name: 'Arjun', message: 'Sure Sir, will upload today.', tag: null, time: '02:30 PM' },
    { id: 6, sender: 'councillor', name: 'Dr. Ramesh', message: 'Also Mid-1 SE marks below average. Attend Saturday remedials.', tag: 'Important', time: '03:00 PM' }
  ],

  broadcastLog: []
};

// BUG FIX: Set parent wardId at startup
if (!MOCK_DATA.parent.wardId) {
  MOCK_DATA.parent.wardId = MOCK_DATA.student.id;
}
