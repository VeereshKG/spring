<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8" isELIgnored="false"%>


<html lang="en" xmlns:c="http://www.w3.org/1999/XSL/Transform">
<head>
    <meta charset="UTF-8">
    <title>Login with OTP - X-Workz</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light d-flex flex-column" style="min-height:100vh;">

<nav class="navbar navbar-expand-lg navbar-dark bg-primary">
    <div class="container">
        <a class="navbar-brand fw-bold d-flex align-items-center" href="signin">
            <img src="https://x-workz.com/Logo.png" width="80" height="45" class="me-2">
            X-Workz
        </a>
    </div>
</nav>

<div class="flex-grow-1 d-flex align-items-center justify-content-center py-5">
    <div class="card shadow p-4" style="max-width:420px;width:100%;">

        <div class="text-center mb-3">
            <img src="https://x-workz.com/Logo.png" height="45">
            <h5 class="fw-bold mt-2">Login with OTP</h5>
        </div>

        <!-- SEND OTP -->
        <form action="send-otp" method="post">
            <div class="mb-3">
                <label>Email</label>
                <input type="email" name="email" class="form-control"
                       value="${email}" placeholder="Enter registered email" required>
            </div>

            <button class="btn btn-primary w-100 rounded-pill">
                Send OTP
            </button>
        </form>


        <c:if test="${not empty msg}">
            <div class="alert alert-success mt-3">${msg}</div>
        </c:if>

        <c:if test="${not empty email}">
            <form action="verify-otp" method="post" class="mt-3">
                <input type="hidden" name="email" value="${email}">

                <div class="mb-2">
                    <label>OTP</label>
                    <input type="number" name="otp" class="form-control" placeholder="Enter OTP" required>
                    <c:if test="${not empty error}">
                        <small class="text-danger">${error}</small>
                    </c:if>
                </div>

                <button class="btn btn-success w-100 rounded-pill">
                    Verify OTP
                </button>
            </form>
        </c:if>

    </div>
</div>

<footer class="bg-primary text-white text-center py-2 mt-auto">
    <small>&copy; 2026 X-Workz Training Institute</small>
</footer>

</body>
</html>