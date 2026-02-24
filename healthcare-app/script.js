let users = JSON.parse(localStorage.getItem("users")) || [];
let appointments = JSON.parse(localStorage.getItem("appointments")) || [];

function register() {
    let name = document.getElementById("regName").value.trim();
    let email = document.getElementById("regEmail").value.trim();
    let password = document.getElementById("regPassword").value.trim();
    let role = document.getElementById("regRole").value;

    if (!name || !email || !password) {
        alert("All fields are required");
        return;
    }

    if (!email.includes("@")) {
        alert("Invalid Email");
        return;
    }

    if (users.find(u => u.email === email)) {
        alert("User already exists");
        return;
    }

    users.push({ name, email, password, role });
    localStorage.setItem("users", JSON.stringify(users));

    alert("Registration Successful");
}

function login() {
    let email = document.getElementById("loginEmail").value.trim();
    let password = document.getElementById("loginPassword").value.trim();
    let role = document.getElementById("loginRole").value;

    let user = users.find(u => 
        u.email === email &&
        u.password === password &&
        u.role === role
    );

    if (user) {
        localStorage.setItem("loggedInUser", JSON.stringify(user));
        window.location.href = "dashboard.html";
    } else {
        alert("Invalid Credentials");
    }
}

function loadDashboard() {
    let user = JSON.parse(localStorage.getItem("loggedInUser"));

    if (!user) {
        window.location.href = "index.html";
        return;
    }

    document.getElementById("welcomeText").innerText = "Welcome " + user.name;

    if (user.role === "patient") {
        document.getElementById("patientSection").style.display = "block";

        let doctorSelect = document.getElementById("doctorSelect");
        doctorSelect.innerHTML = "";

        users.filter(u => u.role === "doctor").forEach(d => {
            let option = document.createElement("option");
            option.value = d.email;
            option.text = d.name;
            doctorSelect.appendChild(option);
        });
    }

    if (user.role === "doctor") {
        document.getElementById("doctorSection").style.display = "block";

        let list = document.getElementById("appointmentList");
        list.innerHTML = "";

        appointments
            .filter(a => a.doctor === user.email)
            .forEach(a => {
                let li = document.createElement("li");
                li.innerText = a.patient + " - " + a.date;
                list.appendChild(li);
            });
    }
}

function bookAppointment() {
    let user = JSON.parse(localStorage.getItem("loggedInUser"));
    let doctor = document.getElementById("doctorSelect").value;
    let date = document.getElementById("appointmentDate").value;

    if (!date) {
        alert("Please select date");
        return;
    }

    appointments.push({
        patient: user.email,
        doctor: doctor,
        date: date
    });

    localStorage.setItem("appointments", JSON.stringify(appointments));

    alert("Appointment Booked");
}

function logout() {
    localStorage.removeItem("loggedInUser");
    window.location.href = "index.html";
}