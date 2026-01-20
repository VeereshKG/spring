<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8" isELIgnored="false"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html lang="en" xmlns:c="http://www.w3.org/1999/XSL/Transform">
<head>
    <meta charset="UTF-8">
    <title>Login with OTP - X-Workz</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light d-flex flex-column" style="min-height:100vh;">

<nav class="navbar navbar-expand-lg navbar-dark bg-primary">
    <div class="container">
        <a class="navbar-brand fw-bold d-flex align-items-center" href="">
            <img src="https://x-workz.com/Logo.png" alt="X-Workz Logo" width="80" height="45" class="me-2">
            X-Workz
        </a>
        <div class="collapse navbar-collapse">
            <ul class="navbar-nav ms-auto">
                <li class="nav-item"><a class="nav-link" href="signin">Sign In</a></li>
                <li class="nav-item"><a class="nav-link" href="signup">Sign Up</a></li>
            </ul>
        </div>
    </div>
</nav>

<div class="flex-grow-1 d-flex align-items-center justify-content-center py-5">
    <div class="card shadow p-4" style="width: 100%; max-width: 420px;">
        <div class="text-center mb-4">
            <img src="https://x-workz.com/Logo.png" height="50" class="mb-2">
            <h4 class="fw-bold">Login with OTP</h4>
            <p class="text-muted small">Enter your registered email to receive OTP</p>
        </div>

        <form action="otp-login" method="post">
            <div class="mb-3">
                <label class="form-label">Email</label>
                <input type="text" name="email" class="form-control" placeholder="Enter your email" value="${email}">
            </div>

            <div class="d-grid mb-3">
                <button type="submit" class="btn btn-primary rounded-pill">
                    Send OTP
                </button>
                <div class="mb-3">
                    <label class="form-label">OTP</label>
                    <input type="number" name="otp" class="form-control" placeholder="Enter OTP">
                </div>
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

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
