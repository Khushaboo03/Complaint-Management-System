function validateForm() {
    let name = document.getElementById("name").value;
    let issue = document.getElementById("issue").value;

    if (name === "" || issue === "") {
        alert("All fields are required!");
        return false;
    }

    if (issue.length < 10) {
        alert("Issue must be at least 10 characters!");
        return false;
    }

    return true;
}