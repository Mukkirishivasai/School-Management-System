function loadTop() {
    fetch(BASE_URL + "/performance/top-performers")
        .then(res => res.json())
        .then(res => {
            let list = document.getElementById("topList");
            list.innerHTML = "";

            res.data.forEach(p => {
                list.innerHTML += `<li>
                    Rank ${p.rank} - ${p.student.fullName} (${p.highestScore})
                </li>`;
            });
        });
}