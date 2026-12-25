let employees = [];

const employeeForm = document.getElementById("employeeForm");
const employeeTableBody = document.getElementById("employeeTableBody");
const searchInput = document.getElementById("searchInput");

// Load Employees from Database
async function loadEmployees() {

    try {

        const response = await fetch(
            "/EmployeeManagementWeb/getEmployeesJson"
        );

        if (!response.ok) {
            throw new Error("Unable to fetch employees");
        }

        employees = await response.json();

        displayEmployees(employees);

    } catch (error) {

        console.error("Error loading employees:", error);
        alert("Unable to load employees!");

    }
}

// Load employees when page opens
loadEmployees();


// Add Employee
employeeForm.addEventListener("submit", async function(event) {

    event.preventDefault();

    const name = document.getElementById("employeeName").value.trim();
    const email = document.getElementById("employeeEmail").value.trim();
    const salary = Number(document.getElementById("employeeSalary").value);

    const emailPattern = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;

    if (name === "") {
        alert("Please enter employee name!");
        return;
    }

    if (!emailPattern.test(email)) {
        alert("Please enter a valid email address!");
        return;
    }

    if (!Number.isFinite(salary) || salary <= 0) {
        alert("Salary must be greater than zero!");
        return;
    }

    const formData = new URLSearchParams();

    formData.append("employeeName", name);
    formData.append("email", email);
    formData.append("salary", salary);

    try {

        const response = await fetch(
            "/EmployeeManagementWeb/addEmployee",
            {
                method: "POST",
                headers: {
                    "Content-Type": "application/x-www-form-urlencoded"
                },
                body: formData.toString()
            }
        );

        const message = await response.text();

        if (!response.ok) {
            alert(message);
            return;
        }

        alert(message);

        employeeForm.reset();

        await loadEmployees();

    } catch (error) {

        console.error("Add Error:", error);
        alert("Unable to connect to server!");

    }
});


// Display Employees
function displayEmployees(employeeList) {

    employeeTableBody.innerHTML = "";

    employeeList.forEach(function(emp) {

        const row = document.createElement("tr");

        row.innerHTML = `
            <td>${emp.employeeId}</td>
            <td>${emp.employeeName}</td>
            <td>${emp.email}</td>
            <td>${Number(emp.salary).toFixed(2)}</td>
            <td>
                <button class="update-btn" data-id="${emp.employeeId}">
                    Update
                </button>

                <button class="delete-btn" data-id="${emp.employeeId}">
                    Delete
                </button>
            </td>
        `;

        employeeTableBody.appendChild(row);
    });
}

employeeTableBody.addEventListener("click", function(event) {

    // Update Employee
    if (event.target.classList.contains("update-btn")) {

        const id = Number(event.target.dataset.id);

        window.location.href =
            "/EmployeeManagementWeb/editEmployee?employeeId=" + id;
    }

    // Delete Employee
    if (event.target.classList.contains("delete-btn")) {

        const id = Number(event.target.dataset.id);

        deleteEmployee(id);
    }

});


// Search Employee
searchInput.addEventListener("input", function() {

    const searchValue = searchInput.value.toLowerCase();

    const filteredEmployees = employees.filter(function(emp) {

        return emp.employeeName.toLowerCase().includes(searchValue) ||
               emp.employeeId.toString().includes(searchValue);
    });

    displayEmployees(filteredEmployees);
});


// Delete Employee from Database


window.deleteEmployee = async function(id) {

    const confirmDelete = confirm(
        "Are you sure you want to delete this employee?"
    );

    if (!confirmDelete) {
        return;
    }

    try {

        const formData = new URLSearchParams();
        formData.append("employeeId", id);

        const response = await fetch(
            "/EmployeeManagementWeb/deleteEmployee",
            {
                method: "POST",
                headers: {
                    "Content-Type": "application/x-www-form-urlencoded"
                },
                body: formData.toString()
            }
        );

        const message = await response.text();

        if (!response.ok) {
            alert(message);
            return;
        }

        alert(message);
        await loadEmployees();

    } catch (error) {
        console.error(error);
        alert("Unable to delete employee!");
    }
};















