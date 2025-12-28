<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8" isELIgnored="false"%>

<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Success</title>
    <meta name="viewport" content="width=device-width, initial-scale=1">

    <!-- Bootstrap -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

    <style>
        body {
            background-color: #f5f6f7;
        }
        .success-box {
            margin-top: 100px;
            padding: 40px;
            background: #ffffff;
            border-radius: 10px;
            box-shadow: 0 0 10px rgba(0,0,0,0.1);
        }
        body {
            background: url("https://drsstantiamch.org/uploads/infrastructure/blood_bank.jpg") no-repeat center center fixed;
            background-size: cover;
        }
        .overlay {
            background-color: rgba(245, 246, 247, 0.95);
            min-height: 100vh;
            padding-top: 80px;
        }
        .form-card {
            max-width: 700px;
            margin: auto;
            padding: 30px;
            background: #fff;
            border-radius: 10px;
            box-shadow: 0 0 15px rgba(0,0,0,0.2);
        }
        .required::after {
            content: " *";
            color: red;
        }
        .navbar-brand img {
            height: 40px;
            margin-right: 10px;
        }
    </style>
</head>

<body>
<nav class="navbar navbar-expand-lg navbar-dark bg-dark fixed-top">
    <div class="container">
        <a class="navbar-brand d-flex align-items-center" href="#">
            <img src="https://img-c.udemycdn.com/course/750x422/5265028_e204_3.jpg" alt="Logo">
            Blood Donation
        </a>

        <div class="ms-auto">
            <a href="SearchByUserName.jsp" class="btn btn-outline-light me-2">Search</a>
            <a href="login.jsp" class="btn btn-outline-light me-2">Sign In</a>
            <a href="index.jsp" class="btn btn-danger">Create Account</a>
        </div>
    </div>
</nav>

<div class="container d-flex justify-content-center">
    <div class="success-box text-center">
        <h1 class="text-success mb-3">Account Created Successfully</h1>
        <p class="lead">Your donor account has been created.</p>
    </div>
</div>

<div class="container d-flex justify-content-center">
    <div class="success-box text-center">
        <h1 class="text-success mb-3">Account Details Updatd Successfully</h1>
    </div>
</div>

<div class="container d-flex justify-content-center">
    <div class="success-box text-center">
        <h1 class="text-success mb-3">Account Deleted Successfully</h1>
    </div>
</div>
</body>
</html>
