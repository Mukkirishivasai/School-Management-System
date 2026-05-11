/* Load all subjects */
function loadSubjects() {
    fetch(BASE_URL + "/subjects")
        .then(res => res.json())
        .then(res => {
            let table = document.getElementById("subjectTable");
            table.innerHTML = "";

            res.data.forEach(s => {
                table.innerHTML += `
                    <tr>
                        <td>${s.subjectId}</td>
                        <td>
                            <input value="${s.subjectName}" id="name-${s.subjectId}">
                        </td>
                        <td>
                            <button onclick="updateSubject(${s.subjectId})">Update</button>
                            <button onclick="deleteSubject(${s.subjectId})">Delete</button>
                        </td>
                    </tr>
                `;
            });
        });
}

/* Add subject */
function addSubject() {
    const name = document.getElementById("subjectName").value;

    if (!name) {
        alert("Enter subject name");
        return;
    }

    fetch(BASE_URL + "/subjects", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify({ subjectName: name })
    })
    .then(res => res.json())
    .then(() => {
        alert("Subject added!");
        document.getElementById("subjectName").value = "";
        loadSubjects();
    });
}

/* Update subject */
function updateSubject(id) {
    const name = document.getElementById("name-" + id).value;

    fetch(BASE_URL + "/subjects/" + id, {
        method: "PUT",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify({ subjectName: name })
    })
    .then(() => {
        alert("Updated successfully!");
        loadSubjects();
    });
}

/* Delete subject */
function deleteSubject(id) {
    if (!confirm("Delete this subject?")) return;

    fetch(BASE_URL + "/subjects/" + id, {
        method: "DELETE"
    })
    .then(() => {
        alert("Deleted!");
        loadSubjects();
    });
}