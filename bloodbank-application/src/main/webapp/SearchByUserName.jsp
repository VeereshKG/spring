
<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8" isELIgnored="false"%>

<html xmlns:c="http://www.w3.org/1999/XSL/Transform">
<head>
    <meta charset="UTF-8">
    <title>Search Donor</title>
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
            <a href="SearchByUserName.jsp" class="btn btn-outline-light me-2">Search</a>
            <a href="login.jsp" class="btn btn-outline-light me-2">Sign In</a>
            <a href="index.jsp" class="btn btn-danger">Create Account</a>
        </div>
    </div>
</nav>
<div class="container mt-5">
    <div class="row justify-content-center">
        <div class="col-lg-10">

            <div class="card p-4 shadow">
                <h3 class="text-center mb-3">Search Donor by UserName</h3>

                <form action="searchByUserName" method="get">
                    <div class="mb-3">
                        <label class="form-label">User Name</label>
                        <input type="text" name="userName" class="form-control" required>
                    </div>

                    <div class="d-grid">
                        <button class="btn btn-danger">Search</button>
                    </div>
                </form>

                <c:if test="${not empty donor}">
                    <hr>
                    <h5 class="mb-3">Donor Details</h5>

                    <div class="table-responsive">
                        <table class="table table-bordered table-striped">
                            <thead class="table-dark">
                            <tr>
                                <th>Email</th>
                                <th>DOB</th>
                                <th>Donor ID</th>
                                <th>First Name</th>
                                <th>Last Name</th>
                                <th>Zip Code</th>
                                <th>User Name</th>
                                <th>Action</th>
                            </tr>
                            </thead>

                            <tbody>
                            <c:forEach items="${donor}" var="donor">
                                <tr>
                                    <td>${donor.donorEmail}</td>
                                    <td>${donor.donorDob}</td>
                                    <td>${donor.donorId}</td>
                                    <td>${donor.donorFirstName}</td>
                                    <td>${donor.donorLastName}</td>
                                    <td>${donor.donorZipCode}</td>
                                    <td>${donor.donorUserName}</td>
                                    <td>
                                        <a href="edit?userName=${donor.donorUserName}"
                                           class="btn btn-warning btn-sm">Edit</a>

                                        <a href="delete?userName=${donor.donorUserName}"
                                           class="btn btn-danger btn-sm">
                                            Delete
                                        </a>
                                    </td>
                                </tr>
                            </c:forEach>
                            </tbody>
                        </table>
                    </div>
                </c:if>

                <c:if test="${not empty error}">
                    <h5 class="text-danger mt-3 text-center">${error}</h5>
                </c:if>

            </div>
        </div>
    </div>
</div>


</body>
</html>
