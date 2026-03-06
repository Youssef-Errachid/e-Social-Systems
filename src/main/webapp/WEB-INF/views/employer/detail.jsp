<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Employer Detail</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/Css/style.css">
</head>
<body>

<nav>
    <a href="${pageContext.request.contextPath}/employers">Manage Employers</a>
    <a href="${pageContext.request.contextPath}/employees">Manage Employees</a>
    <a href="${pageContext.request.contextPath}/declarations">Salary Declarations</a>
    <a href="${pageContext.request.contextPath}/salarydetails">Salary Details</a>
    <a href="${pageContext.request.contextPath}/contributions">Contributions & Social Rights</a>

</nav>

<h1>Employer Detail</h1>

<c:if test="${not empty employer}">
    <table border="1" cellpadding="8">
        <tr><th>ID</th><td>${employer.id}</td></tr>
        <tr><th>Company Name</th><td>${employer.companyName}</td></tr>
        <tr><th>Sector of Activity</th><td>${employer.sectorOfActivity}</td></tr>
    </table>

    <br/>
    <a href="${pageContext.request.contextPath}/employees?employerId=${employer.id}">
        View Employees
    </a> |
    <a href="${pageContext.request.contextPath}/employers">Back to List</a>
</c:if>

<c:if test="${empty employer}">
    <p style="color:red">Employer not found.</p>
    <a href="${pageContext.request.contextPath}/employers">Back to List</a>
</c:if>

</body>
</html>