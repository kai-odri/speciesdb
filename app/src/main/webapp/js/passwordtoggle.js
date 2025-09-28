document.addEventListener("DOMContentLoaded", () => {
    const toggles = document.querySelectorAll('.toggle-password');

    toggles.forEach(toggleButton => {
        const inputId = toggleButton.dataset.target;
        const passwordInput = document.getElementById(inputId);
        const eyeIcon = toggleButton.querySelector('svg');

        toggleButton.addEventListener('click', () => {
            const type = passwordInput.type === 'password' ? 'text' : 'password';
            passwordInput.type = type;

            // Update eye icon
            if (type === 'password') {
                eyeIcon.innerHTML = `
                    <path d="M4 37C4 37 20 12 37 12s33 25 33 25-16 25-33 25S4 37 4 37z"/>
                    <circle cx="37" cy="37" r="9" stroke="#000" fill="none"/>
                `;
            } else {
                eyeIcon.innerHTML = `
                    <path d="M4 37C4 37 20 12 37 12s33 25 33 25-16 25-33 25S4 37 4 37z"/>
                    <circle cx="37" cy="37" r="9" stroke="#000" fill="none"/>
                    <line x1="10" y1="10" x2="64" y2="64" stroke="#000" stroke-width="6"/>
                `;
            }
        });
    });
});

