document.addEventListener("DOMContentLoaded", () => {
    const box = document.getElementById("coolBox");
    box.addEventListener("click", () => {
        box.textContent = "🔥 You clicked me!";
        box.style.backgroundColor = "#2ecc71";
    });
});

