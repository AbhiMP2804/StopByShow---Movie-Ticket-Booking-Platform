const API_URL = "http://localhost:8080/api/analytics/theaters";

document.addEventListener("DOMContentLoaded", () => {
    fetchAnalytics();
});

async function fetchAnalytics() {
    try {
        const response = await fetch(API_URL);

        if (!response.ok) {
            throw new Error("Failed to fetch analytics");
        }

        const data = await response.json();
        renderTable(data);

    } catch (error) {
        console.error("Error:", error);
    }
}

function renderTable(data) {
    const tbody = document.getElementById("analytics-body");
    tbody.innerHTML = "";

    data.forEach(item => {
        const row = document.createElement("tr");

        row.innerHTML = `
            <td>${item.theaterName}</td>
            <td>${item.totalTickets}</td>
            <td>${item.totalRevenue}</td>
        `;

        tbody.appendChild(row);
    });
}