<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8" isELIgnored="false"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html lang="en" xmlns:c="http://www.w3.org/1999/XSL/Transform">

<head>
    <meta charset="UTF-8">
    <title>Sign In - X-Workz</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light d-flex flex-column" style="min-height:100vh;">

<nav class="navbar navbar-expand-lg navbar-dark bg-primary">
    <div class="container">
        <a class="navbar-brand fw-bold d-flex align-items-center" href="<c:url value='/'/>">
            <img src="https://x-workz.com/Logo.png" alt="X-Workz Logo" width="80" height="45" class="me-2">
            X-Workz
        </a>
        <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav"
                aria-controls="navbarNav" aria-expanded="false" aria-label="Toggle navigation">
            <span class="navbar-toggler-icon"></span>
        </button>
        <div class="collapse navbar-collapse" id="navbarNav">
            <ul class="navbar-nav ms-auto">
                <li class="nav-item">
                    <a class="nav-link active" aria-current="page" href="">Login</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link" href="signup">Sign Up</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link" href="">About</a>
                </li>
            </ul>
        </div>
    </div>
</nav>

<div class="flex-grow-1 d-flex align-items-center justify-content-center py-5">
    <div class="card shadow p-4" style="width: 100%; max-width: 400px;">
        <div class="text-center mb-4">
            <img src="https://x-workz.com/Logo.png" height="50" class="mb-2">
            <h4 class="fw-bold">Sign In</h4>
        </div>

        <form action="signin" method="post" id="loginForm">

            <div class="mb-3">
                <label class="form-label">Email</label>
                <input type="text" name="email" class="form-control" placeholder="Enter your email" value="${email}">
                <span class="text-danger small" id="emailError"></span>
            </div>

            <div class="mb-3">
                <label class="form-label">Password</label>
                <input type="password" name="password" class="form-control" placeholder="Enter your password">
                <span class="text-danger small" id="passwordError"></span>
            </div>

            <c:choose>
                <c:when test="${disableLogin}">
                    <button type="submit" class="btn btn-primary rounded-pill" disabled>Login</button>
                </c:when>
                <c:otherwise>
                    <button type="submit" class="btn btn-primary rounded-pill">Login</button>
                </c:otherwise>
            </c:choose>
            <p class="text-center mb-0">
                Don't have an account? <a href="signup">Sign Up</a>
            </p>
        </form>

        <c:if test="${not empty errorMsg}">
            <div class="alert alert-danger mt-3">${errorMsg}</div>
        </c:if>

        <c:if test="${showForgot}">
            <div class="text-center mt-2">
                <a href="otp-login?email=${email}" class="fw-bold text-primary">
                   LoginWithOTP
                </a>
            </div>
        </c:if>


    </div>
</div>

<footer class="bg-primary text-white text-center py-3 mt-auto">
    <div class="container">
        <small>&copy; 2026 X-Workz Training Institute. All Rights Reserved.</small>
    </div>
</footer>

<script>
    const form = document.getElementById("loginForm");

    function getErrorSpan(input) {
        return input.closest(".mb-3").querySelector("span");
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

    function validatePassword() {
        const input = form.elements["password"];
        const span = getErrorSpan(input);
        span.textContent = input.value ? "" : "Password is required";
    }

    form.elements["email"].addEventListener("input", validateEmail);
    form.elements["password"].addEventListener("input", validatePassword);

    form.addEventListener("submit", function (e) {
        validateEmail();
        validatePassword();

        const errors = form.querySelectorAll("span.text-danger");
        const hasError = Array.from(errors).some(s => s.textContent.trim() !== "");
        if (hasError) e.preventDefault();
    });
</script>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
