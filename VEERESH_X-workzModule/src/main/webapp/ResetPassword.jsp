<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8" isELIgnored="false"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Reset Password - X-Workz</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light d-flex flex-column" style="min-height:100vh;">

<nav class="navbar navbar-dark bg-primary">
    <div class="container">
        <a class="navbar-brand fw-bold" href="signin">X-Workz</a>
    </div>
</nav>

<div class="flex-grow-1 d-flex justify-content-center align-items-center">
    <div class="card shadow p-4" style="max-width:420px;width:100%;">

        <div class="text-center mb-3">
            <img src="https://x-workz.com/Logo.png" height="45">
            <h5 class="fw-bold mt-2">Reset Password</h5>
        </div>

        <form action="reset-password" method="post" id="resetForm">

            <div class="mb-3">
                <label>Email</label>
                <input type="email" name="email" class="form-control" value="${email}" readonly>
            </div>

            <div class="mb-3">
                <label>New Password</label>
                <input type="password" name="password" id="password" class="form-control">
                <small class="text-danger" id="passError"></small>
            </div>

            <div class="mb-3">
                <label>Confirm Password</label>
                <input type="password" id="confirmPassword" class="form-control">
                <small class="text-danger" id="confirmError"></small>
            </div>

            <button class="btn btn-primary w-100 rounded-pill">
                Reset Password
            </button>

        </form>
    </div>
</div>

<footer class="bg-primary text-white text-center py-2 mt-auto">
    <small>&copy; 2026 X-Workz Training Institute</small>
</footer>

<script>
    const form = document.getElementById("resetForm");
    const pass = document.getElementById("password");
    const confirm = document.getElementById("confirmPassword");

    form.addEventListener("submit", function (e) {
        let valid = true;

        if (!pass.value) {
            document.getElementById("passError").innerText = "Password required";
            valid = false;
        } else {
            document.getElementById("passError").innerText = "";
        }

        if (pass.value !== confirm.value) {
            document.getElementById("confirmError").innerText = "Passwords do not match";
            valid = false;
        } else {
            document.getElementById("confirmError").innerText = "";
        }

        if (!valid) e.preventDefault();
    });
</script>

</body>
</html>