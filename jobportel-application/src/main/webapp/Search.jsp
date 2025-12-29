<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8" isELIgnored="false"%>
<html lang="en" xmlns:c="http://www.w3.org/1999/XSL/Transform">
<head>
    <meta charset="UTF-8">
    <title>Search Job Seeker</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body { background-color: #f3f6f4; }
        .navbar { background-color: #000 !important; }
        .card { border-radius: 12px; }
        .card-header { background-color: #198754; color: white; font-weight: 600; text-align: center; }
        .required::after { content: " *"; color: red; }
    </style>
</head>
<body>

<nav class="navbar navbar-expand-lg navbar-dark fixed-top shadow">
    <div class="container">
        <a class="navbar-brand fw-bold" href="#">JobPortal</a>
    </div>
</nav>

<div style="height:80px;"></div>

<div class="container">
    <div class="card shadow-lg">

        <div class="card-body">
            <form action="search" method="get">

                <div class="mb-3">
                    <label class="form-label required">Email</label>
                    <input type="email" class="form-control" name="email" required>
                </div>
                <div class="text-center">
                    <button type="submit" class="btn btn-success px-5">Search</button>
                </div>
            </form>

            <c:if test="${not empty job}">
                <c:forEach items="${job}" var="job">
                    <hr>
                    <h5 class="text-success"> Details</h5>
                    <table class="table table-bordered mt-3">
                        <tr>
                            <th>Name</th>
                            <td>${job.firstName} ${job.lastName}</td>
                        </tr>
                        <tr>
                            <th>Email</th>
                            <td>${job.email}</td>
                        </tr>
                        <tr>
                            <th>Phone</th>
                            <td>${job.phoneNo}</td>
                        </tr>
                        <tr>
                            <th>Qualification</th>
                            <td>${job.qualification}</td>
                        </tr>
                        <tr>
                            <th>Experience</th>
                            <td>${job.experience}</td>
                        </tr>
                        <tr>
                            <th>Skills</th>
                            <td>${job.skills}</td>
                        </tr>
                        <tr>
                            <th>Current Company</th>
                            <td>${job.currentCompany}</td>
                        </tr>
                        <tr>
                            <th>Current Role</th>
                            <td>${job.currentRole}</td>
                        </tr>
                        <tr>
                            <th>Current Salary (LPA)</th>
                            <td>${job.currentSalary}</td>
                        </tr>
                        <tr>
                            <th>Action</th>
                            <td>
                                <a href="editProfile?email=${job.email}" class="btn btn-warning btn-sm">Edit</a>
                                <a href="deleteProfile?email=${job.email}" class="btn btn-danger btn-sm">Delete</a>
                            </td>

                        </tr>
                    </table>
                </c:forEach>
            </c:if>

            <c:if test="${not empty error}">
                <div class="text-center">${error}</div>
            </c:if>
        </div>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
