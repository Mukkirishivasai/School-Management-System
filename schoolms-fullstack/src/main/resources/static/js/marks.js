/* Load dropdown data */
function loadDropdowns() {

    fetch(BASE_URL + "/students")
        .then(res => res.json())
        .then(res => {
            let options = '<option value="">Select Student</option>';
            res.data.forEach(s => {
                options += `<option value="${s.studentId}">${s.fullName}</option>`;
            });

            document.getElementById("studentSelect").innerHTML = options;
            document.getElementById("filterStudent").innerHTML = options;
        });

    fetch(BASE_URL + "/subjects")
        .then(res => res.json())
        .then(res => {
            let options = '<option value="">Select Subject</option>';
            res.data.forEach(s => {
                options += `<option value="${s.subjectId}">${s.subjectName}</option>`;
            });

            document.getElementById("subjectSelect").innerHTML = options;
            document.getElementById("filterSubject").innerHTML = options;
        });

    fetch(BASE_URL + "/exams")
        .then(res => res.json())
        .then(res => {
            let options = '<option value="">Select Exam</option>';
            res.data.forEach(e => {
                options += `<option value="${e.examId}">${e.examName}</option>`;
            });

            document.getElementById("examSelect").innerHTML = options;
            document.getElementById("filterExam").innerHTML = options;
        });
}

/* Load marks with filters */
function loadMarks() {

    let url = BASE_URL + "/marks?";
    
    const studentId = document.getElementById("filterStudent").value;
    const subjectId = document.getElementById("filterSubject").value;
    const examId = document.getElementById("filterExam").value;
    const minScore = document.getElementById("minScore").value;

    if (studentId) url += "studentId=" + studentId + "&";
    if (subjectId) url += "subjectId=" + subjectId + "&";
    if (examId) url += "examId=" + examId + "&";
    if (minScore) url += "minScore=" + minScore + "&";

    fetch(url)
        .then(res => res.json())
        .then(res => {
            let table = document.getElementById("markTable");
            table.innerHTML = "";

            res.data.forEach(m => {
                table.innerHTML += `
                    <tr>
                        <td>${m.markId}</td>
                        <td>${m.student.fullName}</td>
                        <td>${m.subject.subjectName}</td>
                        <td>${m.exam.examName}</td>
                        <td>${m.score}</td>
                        <td>
                            <button onclick="deleteMark(${m.markId})">Delete</button>
                        </td>
                    </tr>
                `;
            });
        });
}

/* Add mark */
function addMark() {
    const studentId = document.getElementById("studentSelect").value;
    const subjectId = document.getElementById("subjectSelect").value;
    const examId = document.getElementById("examSelect").value;
    const score = document.getElementById("score").value;

    if (!studentId || !subjectId || !examId || !score) {
        alert("Fill all fields");
        return;
    }

    fetch(BASE_URL + "/marks", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify({
            studentId,
            subjectId,
            examId,
            score
        })
    })
    .then(res => res.json())
    .then(res => {
        alert("Mark added!");
        loadMarks();
    })
    .catch(err => alert("Error: " + err));
}

/* Delete mark */
function deleteMark(id) {
    if (!confirm("Delete this mark?")) return;

    fetch(BASE_URL + "/marks/" + id, {
        method: "DELETE"
    })
    .then(() => {
        alert("Deleted!");
        loadMarks();
    });
}

/* Init */
loadDropdowns();
loadMarks();