let currentUser = null;
let currentProblemId = null;

const api = {
    login: (username, password) => fetch('/api/auth/login', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ username, password })
    }).then(r => r.ok ? r.json() : Promise.reject('Invalid Credentials')),

    register: (username, password, role) => fetch('/api/auth/register', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ username, password, role })
    }).then(r => r.ok ? r.json() : Promise.reject('Registration failed')),

    getLeaderboard: () => fetch('/api/users/leaderboard').then(r => r.json()),
    getProblems: (diff) => fetch(`/api/problems/difficulty/${diff}`).then(r => r.json()),
    submitAnswer: (probId, username, answer) => fetch(`/api/problems/${probId}/submit`, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ username, answer })
    }).then(r => r.json()),

    adminAddProblem: (data) => fetch('/api/admin/problems', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(data)
    }).then(r => r.json())
};

// SESSION PERSISTENCE
window.addEventListener('load', () => {
    const saved = localStorage.getItem('dsa_tracker_user');
    if (saved) {
        currentUser = JSON.parse(saved);
        loginUser(currentUser);
    }
});

// NAVIGATION
function showPage(pageId) {
    document.querySelectorAll('.page').forEach(p => p.classList.remove('active'));
    document.getElementById(pageId).classList.add('active');

    const sidebar = document.getElementById('leaderboard-sidebar');
    sidebar.style.display = (pageId === 'auth-page') ? 'none' : 'flex';

    if (pageId !== 'auth-page') refreshLeaderboard();
}

function switchAuthTab(tab) {
    document.getElementById('tab-login').classList.toggle('active', tab === 'login');
    document.getElementById('tab-signup').classList.toggle('active', tab === 'signup');
    document.getElementById('login-form').style.display = (tab === 'login') ? 'block' : 'none';
    document.getElementById('signup-form').style.display = (tab === 'signup') ? 'block' : 'none';
    document.getElementById('auth-error').innerText = '';
}

// AUTH
document.getElementById('login-form').addEventListener('submit', async (e) => {
    e.preventDefault();
    const username = document.getElementById('login-username').value;
    const password = document.getElementById('login-password').value;
    const error = document.getElementById('auth-error');

    try {
        const user = await api.login(username, password);
        loginUser(user);
    } catch (err) {
        error.innerText = err;
    }
});

document.getElementById('signup-form').addEventListener('submit', async (e) => {
    e.preventDefault();
    const username = document.getElementById('signup-username').value;
    const password = document.getElementById('signup-password').value;
    const role = document.getElementById('signup-role').value;
    const error = document.getElementById('auth-error');

    try {
        const user = await api.register(username, password, role);
        loginUser(user);
    } catch (err) {
        error.innerText = err;
    }
});

function loginUser(user) {
    currentUser = user;
    localStorage.setItem('dsa_tracker_user', JSON.stringify(currentUser));

    if (currentUser.role === 'ADMIN') {
        showPage('admin-page');
    } else {
        document.getElementById('user-welcome').innerText = `Welcome to the Arena, ${currentUser.username}`;
        updateUserStatsDisplay();
        showPage('user-page');
    }
}

function logout() {
    currentUser = null;
    localStorage.removeItem('dsa_tracker_user');

    // Reset ALL Forms and inputs
    document.querySelectorAll('form').forEach(form => form.reset());
    document.getElementById('auth-error').innerText = '';

    // Reset UI State completely
    document.getElementById('problem-list').innerHTML = '';
    document.getElementById('solve-area').style.display = 'none';
    document.getElementById('solve-feedback').innerText = '';
    document.querySelectorAll('.difficulty-btn').forEach(b => b.classList.remove('selected'));

    showPage('auth-page');
}

// USER LOGIC
async function selectDifficulty(diff) {
    document.querySelectorAll('.difficulty-btn').forEach(b => b.classList.remove('selected'));
    event.currentTarget.classList.add('selected');

    document.getElementById('solve-area').style.display = 'none';

    const problems = await api.getProblems(diff);
    const list = document.getElementById('problem-list');
    list.innerHTML = problems.length ? '' : '<p style="color:var(--text-muted)">No problems added by admin yet.</p>';

    problems.forEach(p => {
        const div = document.createElement('div');
        div.className = 'problem-card';
        div.innerHTML = `<strong>${p.title}</strong> <span style="float:right">${p.xpPoints} XP</span>`;
        div.onclick = () => startSolving(p);
        list.appendChild(div);
    });
}

function startSolving(prob) {
    currentProblemId = prob.id;
    document.getElementById('solve-area').style.display = 'block';
    document.getElementById('solving-title').innerText = prob.title;
    document.getElementById('solving-statement').innerText = prob.problemStatement;
    document.getElementById('user-answer').value = '';
    document.getElementById('solve-feedback').innerText = '';

    window.scrollTo({ top: document.body.scrollHeight, behavior: 'smooth' });
}

async function submitAnswer() {
    const answer = document.getElementById('user-answer').value;
    const feedback = document.getElementById('solve-feedback');

    const result = await api.submitAnswer(currentProblemId, currentUser.username, answer);

    if (result.isCorrect) {
        feedback.className = 'EASY';
        feedback.innerText = "⭐ Correct! XP gained and progress updated.";

        // Refresh local user state from server to be accurate
        const updatedStats = await fetch(`/api/users/${currentUser.username}/stats`).then(r => r.json());
        currentUser = { ...currentUser, ...updatedStats };
        localStorage.setItem('dsa_tracker_user', JSON.stringify(currentUser));

        updateUserStatsDisplay();
        refreshLeaderboard();
    } else {
        feedback.className = 'HARD';
        feedback.innerText = "❌ Incorrect. You tried your best, but the answer is wrong. Try again!";
    }
}

function updateUserStatsDisplay() {
    // Ensure accurate UI refresh from the logic
    document.getElementById('user-stats-summary').innerText =
        `XP: ${currentUser.totalXp} | Level: ${currentUser.level}`;
}

// ADMIN LOGIC
document.getElementById('admin-difficulty').addEventListener('change', (e) => {
    const xpMap = { 'EASY': 30, 'MEDIUM': 60, 'HARD': 100 };
    document.getElementById('admin-xp').value = xpMap[e.target.value] || '';
});

document.getElementById('admin-form').addEventListener('submit', async (e) => {
    e.preventDefault();
    const data = {
        title: document.getElementById('admin-title').value,
        problemStatement: document.getElementById('admin-statement').value,
        answer: document.getElementById('admin-answer').value,
        difficulty: document.getElementById('admin-difficulty').value,
        xpPoints: parseInt(document.getElementById('admin-xp').value)
    };

    await api.adminAddProblem(data);
    document.getElementById('admin-msg').innerText = "Problem published successfully!";
    e.target.reset();
    document.getElementById('admin-difficulty').dispatchEvent(new Event('change'));
});

// LEADERBOARD
async function refreshLeaderboard() {
    const list = await api.getLeaderboard();
    const el = document.getElementById('leaderboard-list');
    el.innerHTML = list.slice(0, 10).map((u, i) => `
        <div class="leaderboard-item ${i === 0 ? 'top' : ''}">
            <span>${i + 1}. ${u.username}</span>
            <span class="level-badge">LVL ${u.level}</span>
        </div>
    `).join('');
}
