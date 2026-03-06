<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Total Contributions</title>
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
<h1>Total Contributions for Employer</h1>

<table border="1" cellpadding="8">
    <tr><th>Employer ID</th><td>${employerId}</td></tr>
    <tr><th>Total Contributions</th><td>${total}</td></tr>
</table>

<br/>
<a href="${pageContext.request.contextPath}/contributions">Back</a>

</body>
</html>