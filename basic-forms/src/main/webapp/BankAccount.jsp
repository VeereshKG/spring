<!DOCTYPE html>
<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8" isELIgnored="false"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html lang="en" xmlns:c="http://www.w3.org/1999/XSL/Transform">
<head>
    <meta charset="UTF-8">
    <title>Bank Account Registration</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>


<nav class="navbar navbar-expand-lg navbar-dark bg-dark">
    <div class="container-fluid">
        <a class="navbar-brand" href="#">Forms App</a>
        <button class="navbar-toggler" type="button" data-bs-toggle="collapse"
                data-bs-target="#navbarNav">
            <span class="navbar-toggler-icon"></span>
        </button>

        <div class="collapse navbar-collapse" id="navbarNav">
            <ul class="navbar-nav ms-auto">
                <li class="nav-item">
                    <a class="nav-link" href="</>">Home</a>

                </li>
                <li class="nav-item">
                    <a class="nav-link active" href="bank">Bank Form</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link" href="logout">Logout</a>
                </li>
            </ul>
        </div>
    </div>
</nav>

<div class="container mt-5">
    <h2>Bank Account Registration</h2>

    <c:if test="${not empty success}">
        <div class="alert alert-success">${success}</div>
    </c:if>

    <form method="post" action="bank">

        <div class="mb-3">
            <label>Holder Name</label>
            <input type="text" name="holderName" value="${bank.holderName}" class="form-control"/>
            <c:if test="${not empty holderNameError}">
                <span class="text-danger">${holderNameError}</span>
            </c:if>
        </div>

        <div class="mb-3">
            <label>Account Number</label>
            <input type="text" name="accountNo" value="${bank.accountNo}" class="form-control"/>
            <c:if test="${not empty accountNoError}">
                <span class="text-danger">${accountNoError}</span>
            </c:if>
        </div>

        <div class="mb-3">
            <label>IFSC</label>
            <input type="text" name="ifsc" value="${bank.ifsc}" class="form-control"/>
            <c:if test="${not empty ifscError}">
                <span class="text-danger">${ifscError}</span>
            </c:if>
        </div>

        <div class="mb-3">
            <label>Bank Name</label>
            <input type="text" name="bankName" value="${bank.bankName}" class="form-control"/>
            <c:if test="${not empty bankNameError}">
                <span class="text-danger">${bankNameError}</span>
            </c:if>
        </div>

        <div class="mb-3">
            <label>Branch</label>
            <input type="text" name="branch" value="${bank.branch}" class="form-control"/>
            <c:if test="${not empty branchError}">
                <span class="text-danger">${branchError}</span>
            </c:if>
        </div>

        <div class="mb-3">
            <label>Aadhaar</label>
            <input type="text" name="aadhaar" value="${bank.aadhaar}" class="form-control"/>
            <c:if test="${not empty aadhaarError}">
                <span class="text-danger">${aadhaarError}</span>
            </c:if>
        </div>

        <div class="mb-3">
            <label>PAN</label>
            <input type="text" name="pan" value="${bank.pan}" class="form-control"/>
            <c:if test="${not empty panError}">
                <span class="text-danger">${panError}</span>
            </c:if>
        </div>

        <div class="mb-3">
            <label>Balance</label>
            <input type="number" step="0.01" name="balance" value="${bank.balance}" class="form-control"/>
            <c:if test="${not empty balanceError}">
                <span class="text-danger">${balanceError}</span>
            </c:if>
        </div>

        <button type="submit" class="btn btn-primary">Register</button>
    </form>
</div>

<footer class="bg-dark text-white text-center mt-5 p-3">
    <p class="mb-0">© 2026 Forms App | All Rights Reserved</p>
</footer>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
