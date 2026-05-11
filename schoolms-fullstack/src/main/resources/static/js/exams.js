/* Load all exams */
function loadExams() {
    fetch(BASE_URL + "/exams")
        .then(res => res.json())
        .then(res => {
            let table = document.getElementById("examTable");
            table.innerHTML = "";

            res.data.forEach(e => {
                table.innerHTML += `
                    <tr>
                        <td>${e.examId}</td>
                        <td>
                            <input value="${e.examName}" id="name-${e.examId}">
                        </td>
                        <td>
                            <input type="date" value="${e.examDate}" id="date-${e.examId}">
                        </td>
                        <td>
                            <button onclick="updateExam(${e.examId})">Update</button>
                            <button onclick="deleteExam(${e.examId})">Delete</button>
                        </td>
                    </tr>
                `;
            });
        });
}

/* Add new exam */
function addExam() {
    const name = document.getElementById("examName").value;
    const date = document.getElementById("examDate").value;

    if (!name || !date) {
        alert("Enter all fields");
        return;
    }

    fetch(BASE_URL + "/exams", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify({
            examName: name,
            examDate: date
        })
    })
    .then(res => res.json())
    .then(() => {
        alert("Exam added!");
        document.getElementById("examName").value = "";
        document.getElementById("examDate").value = "";
        loadExams();
    });
}

/* Update exam */
function updateExam(id) {
    const name = document.getElementById("name-" + id).value;
    const date = document.getElementById("date-" + id).value;

    fetch(BASE_URL + "/exams/" + id, {
        method: "PUT",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify({
            examName: name,
            examDate: date
        })
    })
    .then(() => {
        alert("Updated successfully!");
        loadExams();
    });
}

/* Delete exam */
function deleteExam(id) {
    if (!confirm("Delete this exam?")) return;

    fetch(BASE_URL + "/exams/" + id, {
        method: "DELETE"
    })
    .then(() => {
        alert("Deleted!");
        loadExams();
    });
}