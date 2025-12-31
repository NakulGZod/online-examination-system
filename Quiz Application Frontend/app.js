function login() {
  fetch("http://localhost:8080/api/users/login", {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify({
      email: document.getElementById("email").value,
      password: document.getElementById("password").value
    })
  })
  .then(res => res.json())
  .then(user => {
    if (user) {
      localStorage.setItem("userId", user.id);
      window.location.href = "dashboard.html";
    } else {
      alert("Invalid credentials");
    }
  });
}

let answers = {};

// LOAD QUESTIONS
document.addEventListener("DOMContentLoaded", function () {
  fetch("http://localhost:8080/api/questions")
    .then(res => res.json())
    .then(data => {
      let html = "";
      data.forEach(q => {
        html += `
          <p><b>${q.questionText}</b></p>
          <input type="radio" name="${q.id}" value="${q.optionA}"> ${q.optionA}<br>
          <input type="radio" name="${q.id}" value="${q.optionB}"> ${q.optionB}<br>
          <input type="radio" name="${q.id}" value="${q.optionC}"> ${q.optionC}<br>
          <input type="radio" name="${q.id}" value="${q.optionD}"> ${q.optionD}<br><br>
        `;
      });
      document.getElementById("questions").innerHTML = html;
    });
});

// ✅ MUST be global
function submitExam() {
  document.querySelectorAll("input[type=radio]:checked").forEach(i => {
    answers[i.name] = i.value;
  });

  fetch("http://localhost:8080/api/questions/submit", {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(answers)
  })
    .then(res => res.json())
    .then(result => {
      localStorage.setItem("score", result.score);
      localStorage.setItem("total", result.totalQuestions);
      window.location.href = "result.html";
    });
}
