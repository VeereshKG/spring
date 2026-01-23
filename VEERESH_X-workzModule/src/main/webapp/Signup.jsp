<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8" isELIgnored="false"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html lang="en" xmlns:c="http://www.w3.org/1999/XSL/Transform">

<head>
    <meta charset="UTF-8">
    <title>Sign Up - X-Workz</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light d-flex flex-column" style="min-height:100vh;">

<nav class="navbar navbar-expand-lg navbar-dark bg-primary">
    <div class="container">
        <a class="navbar-brand fw-bold d-flex align-items-center" href="">
            <img src="https://x-workz.com/Logo.png" alt="X-Workz Logo" width="80" height="45" class="me-2">X-Workz</a>
        <div class="collapse navbar-collapse">
            <ul class="navbar-nav ms-auto">
                <li class="nav-item"><a class="nav-link" href="signin">Sign In</a></li>
                <li class="nav-item"><a class="nav-link" href="signup">Sign Up</a></li>
            </ul>
        </div>
    </div>
</nav>

<div class="flex-grow-1 d-flex align-items-center justify-content-center py-5">
    <div class="card shadow p-4" style="width: 100%; max-width: 500px;">
        <div class="text-center mb-4">
            <img src="https://x-workz.com/Logo.png" height="50" class="mb-2">
            <h4 class="fw-bold">Create Account</h4>
        </div>

        <form action="signup" method="post" id="signupForm">

            <div class="mb-3">
                <label class="form-label">Full Name</label>
                <input type="text" name="name" value="${dto.name}" class="form-control">
                <span class="text-danger small">${nameError}</span>
            </div>

            <div class="mb-3">
                <label class="form-label">Email</label>
                <input type="text" name="email" value="${dto.email}" class="form-control">
                <span class="text-danger small">${emailError}</span>
            </div>

            <div class="mb-3">
                <label class="form-label">Phone</label>
                <input type="number" name="phone" value="${dto.phone}" class="form-control" maxlength="10">
                <span class="text-danger small">${phoneError}</span>
            </div>

            <div class="mb-3">
                <label class="form-label">Age</label>
                <input type="number" name="age" value="${dto.age}" class="form-control">
                <span class="text-danger small">${ageError}</span>
            </div>

            <div class="mb-3">
                <label class="form-label">Gender</label>
                <div>
                    <input type="radio" name="gender" value="Male" <c:if test="${dto.gender=='Male'}">checked</c:if>> Male
                    <input type="radio" name="gender" value="Female"
                    <c:if test="${dto.gender=='Female'}">checked</c:if>> Female
                    <input type="radio" name="gender" value="Other"
                    <c:if test="${dto.gender=='Other'}">checked</c:if>> Other
                </div>
                <span class="text-danger small">${genderError}</span>
            </div>

            <div class="mb-3">
                <label class="form-label">Address</label>
                <input type="text" name="address" value="${dto.address}" class="form-control">
                <span class="text-danger small">${addressError}</span>
            </div>

            <div class="mb-3">
                <label class="form-label">Password</label>
                <input type="password" name="password" class="form-control">
                <span class="text-danger small">${passwordError}</span>
            </div>

            <div class="mb-3">
                <label class="form-label">Confirm Password</label>
                <input type="password" name="confirmPassword" class="form-control">
                <span class="text-danger small">${confirmPasswordError}</span>
            </div>

            <div class="d-grid mb-3">
                <button type="submit" class="btn btn-primary rounded-pill">Sign Up</button>
            </div>
        </form>

        <c:if test="${not empty msg}">
            <div class="alert alert-success">${msg}</div>
        </c:if>

        <c:if test="${not empty error}">
            <div class="alert alert-danger">${error}</div>
        </c:if>
    </div>
</div>

<footer class="bg-primary text-white text-center py-3 mt-auto">
    <small>&copy; 2026 X-Workz Training Institute. All Rights Reserved.</small>
</footer>
<script>
    const form = document.getElementById("signupForm");

    function getErrorSpan(input) {
        return input.closest(".mb-3").querySelector("span");
    }

    function validateName() {
        const input = form.elements["name"];
        const span = getErrorSpan(input);
        const val = input.value.trim();
        if (!val) span.textContent = "Name is required";
        else if (!/^[A-Za-z ]+$/.test(val)) span.textContent = "Only letters are allowed";
        else if (val.length < 3) span.textContent = "Name must be at least 3 characters";
        else span.textContent = "";
    }

    function validateEmail() {
        const input = form.elements["email"];
        const span = getErrorSpan(input);
        const val = input.value.trim();
        if (!val) span.textContent = "Email is required";
        else if (!/^[a-zA-Z0-9._%+-]+@gmail\.com$/.test(val))
            span.textContent = "Email must end with @gmail.com";
        else span.textContent = "";
    }

    function validatePhone() {
        const input = form.elements["phone"];
        const span = getErrorSpan(input);
        const val = input.value.trim();
        if (!val) span.textContent = "Phone is required";
        else if (!/^[6-9][0-9]{9}$/.test(val))
            span.textContent = "Phone must start with 6/7/8/9 and be 10 digits";
        else span.textContent = "";
    }

    function validateAge() {
        const input = form.elements["age"];
        const span = getErrorSpan(input);
        const val = input.value;
        if (!val) span.textContent = "Age is required";
        else if (parseInt(val) <= 18) span.textContent = "Age must be greater than 18";
        else span.textContent = "";
    }

    function validateGender() {
        const radios = form.elements["gender"];
        const span = radios[0].closest(".mb-3").querySelector("span");
        const checked = Array.from(radios).some(r => r.checked);
        span.textContent = checked ? "" : "Gender is required";
    }

    function validateAddress() {
        const input = form.elements["address"];
        const span = getErrorSpan(input);
        span.textContent = input.value.trim() ? "" : "Address is required";
    }

    function validatePassword() {
        const input = form.elements["password"];
        const span = getErrorSpan(input);
        span.textContent = input.value ? "" : "Password is required";
    }

    function validateConfirmPassword() {
        const pwd = form.elements["password"].value;
        const input = form.elements["confirmPassword"];
        const span = getErrorSpan(input);
        if (!input.value) span.textContent = "Confirm Password is required";
        else if (pwd !== input.value) span.textContent = "Passwords do not match";
        else span.textContent = "";
    }

    form.elements["name"].addEventListener("input", validateName);
    form.elements["email"].addEventListener("input", validateEmail);
    form.elements["phone"].addEventListener("input", validatePhone);
    form.elements["age"].addEventListener("input", validateAge);
    form.elements["address"].addEventListener("input", validateAddress);
    form.elements["password"].addEventListener("input", () => {
        validatePassword();
        validateConfirmPassword();
    });
    form.elements["confirmPassword"].addEventListener("input", validateConfirmPassword);
    Array.from(form.elements["gender"]).forEach(r => r.addEventListener("change", validateGender));

    form.addEventListener("submit", function (e) {
        validateName();
        validateEmail();
        validatePhone();
        validateAge();
        validateGender();
        validateAddress();
        validatePassword();
        validateConfirmPassword();

        const errors = form.querySelectorAll("span.text-danger");
        const hasError = Array.from(errors).some(s => s.textContent.trim() !== "");
        if (hasError) e.preventDefault();
    });
</script>

</body>
</html>
