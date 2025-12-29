<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8" isELIgnored="false" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Update Profile | JobPortal</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

    <style>
        body {
            background-color: #f3f6f4;
        }
        .navbar {
            background-color: #000 !important;
        }
        .card {
            border-radius: 15px;
            border: none;
        }
        .card-header {
            background-color: #198754;
            color: #fff;
            font-weight: 600;
            text-align: center;
            font-size: 20px;
            border-radius: 15px 15px 0 0;
        }
        .required::after {
            content: " *";
            color: red;
        }
        .form-control, .form-select {
            border-radius: 8px;
        }
        .btn-success {
            padding: 10px 50px;
            border-radius: 30px;
        }
        .alert {
            margin-top: 15px;
        }
    </style>
</head>

<body>

<!-- Navbar -->
<nav class="navbar navbar-expand-lg navbar-dark fixed-top shadow">
    <div class="container">
        <a class="navbar-brand fw-bold" href="#">JobPortal</a>
        <a class="navbar-brand fw-bold" href="Search.jsp">Search</a>
    </div>
</nav>

<div style="height:90px;"></div>

<div class="container mb-5">
    <div class="card shadow-lg">
        <div class="card-header">Update Profile</div>

        <div class="card-body px-4 py-4">
            <form action="update" method="post">
                <div class="row g-3">

                    <div class="col-md-6">
                        <label class="form-label required">First Name</label>
                        <input type="text" class="form-control" name="firstName" value="${job.firstName}" required>
                    </div>

                    <div class="col-md-6">
                        <label class="form-label required">Last Name</label>
                        <input type="text" class="form-control" name="lastName" value="${job.lastName}" required>
                    </div>

                    <div class="col-md-6">
                        <label class="form-label required">Email</label>
                        <input type="email" class="form-control" name="email" value="${job.email}" readonly>
                    </div>

                    <div class="col-md-6">
                        <label class="form-label required">Mobile Number</label>
                        <input type="number" class="form-control" name="phoneNo" value="${job.phoneNo}" required>
                    </div>

                    <div class="col-md-6">
                        <label class="form-label required">Qualification</label>
                        <select class="form-select" name="qualification" required>
                            <option ${job.qualification=='B.E
                            / B.Tech'?'selected':''}>B.E / B.Tech</option>
                            <option ${job.qualification=='M.E
                            / M.Tech'?'selected':''}>M.E / M.Tech</option>
                            <option ${job.qualification=='MCA'?'selected':''}>MCA</option>
                            <option ${job.qualification=='M.Sc'?'selected':''}>M.Sc</option>
                        </select>
                    </div>

                    <div class="col-md-6">
                        <label class="form-label required">Experience</label>
                        <select class="form-select" name="experience" required>
                            <option ${job.experience=='Fresher'?'selected':''}>Fresher</option>
                            <option ${job.experience=='1-2 Years
                            '?'selected':''}>1-2 Years</option>
                            <option ${job.experience=='3-5 Years
                            '?'selected':''}>3-5 Years</option>
                            <option ${job.experience=='5+ Years
                            '?'selected':''}>5+ Years</option>
                        </select>
                    </div>

                    <div class="col-md-12">
                        <label class="form-label required">Skills</label>
                        <input type="text" class="form-control" name="skills" value="${job.skills}" required>
                    </div>

                    <div class="col-md-4">
                        <label class="form-label required">Current Company</label>
                        <input type="text" class="form-control" name="currentCompany" value="${job.currentCompany}"
                               required>
                    </div>
                    <div class="col-md-4">
                        <label class="form-label required">Current Role</label>
                        <input type="text" class="form-control" name="currentRole" value="${job.currentRole}" required>
                    </div>
                    <div class="col-md-4">
                        <label class="form-label required">Current Salary (LPA)</label>
                        <input type="text" class="form-control" name="currentSalary" value="${job.currentSalary}"
                               required>
                    </div>

                </div>

                <div class="text-center mt-4">
                    <button type="submit" class="btn btn-success">Update Profile</button>
                </div>
            </form>


        </div>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
