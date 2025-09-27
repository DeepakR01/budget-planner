document.addEventListener("DOMContentLoaded", () => {
    const rows = document.querySelectorAll("#category-table tbody tr");

    rows.forEach(row => {
        const prediction = row.cells[5].textContent;
        if (prediction.includes("overspend")) {
            row.style.backgroundColor = "#ffcccc"; // highlight overspending categories
        }
    });
});
