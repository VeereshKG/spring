<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Job Portal</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

    <style>
        body {
            background-color: #f3f6f4;
        }
        .navbar {
            background-color: #000 !important;
        }
        .card {
            border-radius: 12px;
            border: none;
        }
        .card-header {
            background-color: #198754;
            color: white;
            font-weight: 600;
            text-align: center;
            border-radius: 12px 12px 0 0;
        }
        .section-title {
            font-weight: 600;
            color: #198754;
            border-bottom: 2px solid #198754;
            margin-bottom: 15px;
            padding-bottom: 5px;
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
    </style>
</head>

<body>

<nav class="navbar navbar-expand-lg navbar-dark fixed-top shadow">
    <div class="container">
        <a class="navbar-brand fw-bold" href="#">JobPortal</a>
        <a class="navbar-brand fw-bold" href="Search.jsp">Search</a>
    </div>
</nav>

<div style="height:80px;"></div>

<div class="container mb-5">
    <div class="card shadow-lg">
        <div class="card-body px-4">

            <form action="saveForm" method="post">

                <div class="section-title">Personal Details</div>
                <div class="row g-3 mb-4">
                    <div class="col-md-6">
                        <label class="form-label required">First Name</label>
                        <input type="text" class="form-control" name="firstName" required>
                    </div>
                    <div class="col-md-6">
                        <label class="form-label required">Last Name</label>
                        <input type="text" class="form-control" name="lastName" required>
                    </div>

                    <div class="col-md-6">
                        <label class="form-label required">Email</label>
                        <input type="email" class="form-control" name="email" required>
                    </div>
                    <div class="col-md-6">
                        <label class="form-label required">Mobile Number</label>
                        <input type="number" class="form-control" name="phoneNo" required>
                    </div>

                    <div class="col-md-6">
                        <label class="form-label required">Date of Birth</label>
                        <input type="date" class="form-control" name="dob" required>
                    </div>
                    <div class="col-md-6">
                        <label class="form-label required">Gender</label>
                        <select class="form-select" name="gender" required>
                            <option value="">Select</option>
                            <option>Male</option>
                            <option>Female</option>
                            <option>Other</option>
                        </select>
                    </div>
                </div>
                <hr>
                <div class="section-title">Educational Details</div>
                <div class="row g-3 mb-4">
                    <div class="col-md-6">
                        <label class="form-label required">Highest Qualification</label>
                        <select class="form-select" name="qualification" required>
                            <option value="">Select</option>
                            <option>B.E / B.Tech</option>
                            <option>M.E / M.Tech</option>
                            <option>B.Sc</option>
                            <option>M.Sc</option>
                            <option>MCA</option>
                            <option>Other</option>
                        </select>
                    </div>
                    <div class="col-md-6">
                        <label class="form-label required">Specialization</label>
                        <input type="text" class="form-control" name="specialization" required>
                    </div>

                    <div class="col-md-6">
                        <label class="form-label required">College / University</label>
                        <input type="text" class="form-control" name="collegeName" required>
                    </div>
                    <div class="col-md-3">
                        <label class="form-label required">Year of Passing</label>
                        <input type="number" class="form-control" name="yearOfPassing" required>
                    </div>
                    <div class="col-md-3">
                        <label class="form-label required">CGPA / %</label>
                        <input type="text" class="form-control" name="cgpa" required>
                    </div>
                </div>
                <hr>
                <div class="section-title">Work Experience</div>
                <div class="row g-3 mb-4">
                    <div class="col-md-6">
                        <label class="form-label required">Experience Level</label>
                        <select class="form-select" id="experienceLevel" onchange="handleExperienceChange()"
                                name="experience" required>
                            <option value="">Select</option>
                            <option>Fresher</option>
                            <option>1-2 Years</option>
                            <option>3-5 Years</option>
                            <option>5+ Years</option>
                        </select>
                    </div>
                    <div class="col-md-6">
                        <label class="form-label required">Primary Skills</label>
                        <input type="text" class="form-control" name="skills" placeholder="Java, Spring MVC, SQL"
                               required>
                    </div>

                    <div class="col-md-4">
                        <label class="form-label required">Current Company</label>
                        <input type="text" class="form-control" id="currentCompany" name="currentCompany" required>
                    </div>
                    <div class="col-md-4">
                        <label class="form-label required">Current Role</label>
                        <input type="text" class="form-control" id="currentRole" name="currentRole" required>
                    </div>
                    <div class="col-md-4">
                        <label class="form-label required">Current Salary (LPA)</label>
                        <input type="text" class="form-control" id="currentSalary" name="currentSalary" required>
                    </div>

                    <div class="col-md-12">
                        <label class="form-label required">Technical Summary</label>
                        <textarea class="form-control" rows="4" name="technicalSummary" required></textarea>
                    </div>
                </div>

                <div class="text-center">
                    <button type="submit" class="btn btn-success">Register</button>
                </div>

            </form>
        </div>
    </div>
</div>
<script>
    function handleExperienceChange() {
        const exp = document.getElementById("experienceLevel").value;
        const role = document.getElementById("currentRole");
        const salary = document.getElementById("currentSalary");
        const company = document.getElementById("currentCompany");

        if (exp === "Fresher") {
            role.value = "NA";
            salary.value = "NA";
            company.value = "NA";

            role.readOnly = true;
            salary.readOnly = true;
            company.readOnly = true;
        } else {
            role.value = "";
            salary.value = "";
            company.value = "";

            role.readOnly = false;
            salary.readOnly = false;
            company.readOnly = false;
        }
    }
</script>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
