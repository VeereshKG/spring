<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8" isELIgnored="false"%>

<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Create My Account</title>
    <meta name="viewport" content="width=device-width, initial-scale=1">

    <!-- Bootstrap -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

    <style>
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
            <a href="searchByUserName" class="btn btn-outline-light me-2">Search</a>
            <a href="login.jsp" class="btn btn-outline-light me-2">Sign In</a>
            <a href="index.jsp" class="btn btn-danger">Create Account</a>
        </div>
    </div>
</nav>

<div class="overlay">
    <div class="container">
        <div class="form-card">
            <h3 class="text-center mb-4">Create My Account</h3>

            <form action="createAccount" method="post">

                <div class="mb-3">
                    <label class="form-label required">Email Address</label>
                    <input type="email" name="donorEmail" class="form-control" required>
                </div>

                <div class="mb-3">
                    <label class="form-label required">Date of Birth</label>
                    <input type="date" name="donorDob" class="form-control" required>
                </div>

                <div class="mb-3">
                    <label class="form-label required">Donor ID</label>
                    <input type="text" name="donorId" class="form-control" required>
                </div>

                <div class="row">
                    <div class="col-md-6 mb-3">
                        <label class="form-label required">First Name</label>
                        <input type="text" name="donorFirstName" class="form-control" required>
                    </div>

                    <div class="col-md-6 mb-3">
                        <label class="form-label required">Last Name</label>
                        <input type="text" name="donorLastName" class="form-control" required>
                    </div>
                </div>

                <div class="mb-3">
                    <label class="form-label required">ZIP Code</label>
                    <input type="number" name="donorZipCode" class="form-control" required>
                </div>

                <div class="mb-3">
                    <label class="form-label required">User Name</label>
                    <input type="text" name="donorUserName" class="form-control" required>
                </div>

                <div class="mb-3">
                    <label class="form-label required">Password</label>
                    <input type="password" name="donorPassword" class="form-control" required>
                </div>

                <div class="mb-3">
                    <label class="form-label required">Confirm Password</label>
                    <input type="password" name="donorConfirmPassword" class="form-control" required>
                </div>

                <div class="d-grid">
                    <button type="submit" class="btn btn-danger btn-lg">
                        Create Account
                    </button>
                </div>
            </form>

            <p class="text-center mt-3">
                Already have an account? <a href="login.jsp">Sign In</a>
            </p>
        </div>
    </div>
</div>

</body>
</html>
