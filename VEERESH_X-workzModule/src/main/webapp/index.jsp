<!DOCTYPE html>
<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>X-Workz</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            background-image: url('https://img.freepik.com/free-photo/learning-education-ideas-insight-intelligence-study-concept_53876-120116.jpg?semt=ais_hybrid&w=740&q=80');
            background-repeat: no-repeat;
            background-size: cover;
            background-position: center;
            min-height: 100vh;
        }

        main {
            backdrop-filter: blur(4px);
        }
    </style>
</head>


<body>

<nav class="navbar navbar-expand-lg navbar-dark bg-dark shadow fixed-top px-4">
    <a class="navbar-brand" href="<c:url value='/'/>">
        <img src="https://x-workz.com/Logo.png" height="45" alt="X-Workz">
    </a>

    <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
        <span class="navbar-toggler-icon"></span>
    </button>

    <div class="collapse navbar-collapse" id="navbarNav">
        <ul class="navbar-nav me-auto mb-2 mb-lg-0">
            <li class="nav-item">
                <a class="nav-link active fw-semibold" href="index">Home</a>
            </li>
            <li class="nav-item">
                <a class="nav-link fw-semibold" href="">Courses</a>
            </li>
        </ul>

        <div class="d-flex gap-2">
            <a href="signin" class="btn btn-outline-primary rounded-pill px-3">Sign In</a>

            <a href="signup" class="btn btn-primary rounded-pill px-3">Sign Up</a>
        </div>
    </div>
</nav>

<!--<main class="d-flex align-items-center justify-content-center text-center"-->
<!--      style="min-height: calc(100vh - 140px); padding-top: 70px;">-->
<!--    <h1 class="fw-bold text-primary display-5">-->
<!--        X-Workz Training Institute-->
<!--    </h1>-->
<!--</main>-->

<!--<footer class="bg-dark text-white pt-4">-->
<!--    <div class="container">-->
<!--        <p class="text-center fw-semibold mb-3">-->
<!--            © 2026 X-Workz Training Institute-->
<!--        </p>-->
<!--    </div>-->
<!--</footer>-->

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
