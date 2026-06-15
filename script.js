document.getElementById('loginForm').addEventListener('submit', function(e){
    e.preventDefault();

    const username = document.getElementById('username').value.trim();
    const password = document.getElementById('password').value;
    const messageEl = document.getElementById('message');

    if (!isValidUsername(username)) {
        messageEl.innerText = 'Please enter valid username';
        messageEl.className = 'error';
        return;
    }

    if (username === 'admin@gmail.com' && password === 'admin123') {
        messageEl.innerText = 'Login Successful';
        messageEl.className = 'success';
        window.location.href = 'dashboard.html';
    } else {
        messageEl.innerText = 'Invalid Credentials';
        messageEl.className = 'error';
    }
});

function isValidUsername(username) {
    const gmailSuffix = '@gmail.com';
    if (!username || !username.endsWith(gmailSuffix)) {
        return false;
    }

    const localPart = username.slice(0, -gmailSuffix.length);
    if (!localPart || !/^[A-Za-z]/.test(localPart)) {
        return false;
    }

    return true;
}
