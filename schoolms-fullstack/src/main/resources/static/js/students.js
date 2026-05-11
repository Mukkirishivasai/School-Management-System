function loadStudents() {
    fetch(BASE_URL + "/students")
        .then(res => res.json())
        .then(res => {
            let table = document.getElementById("studentTable");
            table.innerHTML = "";

            res.data.forEach(s => {
                table.innerHTML += `
                    <tr>
                        <td>${s.studentId}</td>
                        <td>${s.fullName}</td>
                        <td>${s.enrollmentYear}</td>
                        <td>
                            <button onclick="deleteStudent(${s.studentId})">Delete</button>
							
                        </td>
                    </tr>`;
            });
        });
}

function addStudent() {
    fetch(BASE_URL + "/students", {
        method: "POST",
        headers: {"Content-Type": "application/json"},
        body: JSON.stringify({
            firstName: document.getElementById("firstName").value,
            lastName: document.getElementById("lastName").value,
            enrollmentYear: document.getElementById("year").value
        })
    })
    .then(() => loadStudents());
}

function deleteStudent(id) {
    fetch(BASE_URL + "/students/" + id, {
        method: "DELETE"
    })
    .then(() => loadStudents());
}