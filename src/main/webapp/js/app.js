document.addEventListener("DOMContentLoaded", () => {
    console.log("HTTP/2 Server Push assets loaded successfully!");

    const heading = document.querySelector("h1");
    const logo = document.querySelector("img");

    if (logo && heading) {
        logo.addEventListener("click", () => {
            heading.textContent = "HTTP/2 Push Active!";
            heading.style.color = "#27ae60";
        });
    }
});
