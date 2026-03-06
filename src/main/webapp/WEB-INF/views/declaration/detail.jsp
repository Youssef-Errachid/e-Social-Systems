<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Declaration Detail</title>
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
<h1>Declaration Detail</h1>

<c:if test="${not empty declaration}">
    <table border="1" cellpadding="8">
        <tr><th>ID</th><td>${declaration.id}</td></tr>
        <tr><th>Employer</th><td>${declaration.employer.companyName}</td></tr>
        <tr><th>Month</th><td>${declaration.declarationMonth}</td></tr>
        <tr><th>Year</th><td>${declaration.declarationYear}</td></tr>
        <tr><th>Date</th><td>${declaration.declarationDate}</td></tr>
    </table>

    <br/>
    <a href="${pageContext.request.contextPath}/salarydetails?declarationId=${declaration.id}">
        View Salary Details
    </a> |
    <a href="${pageContext.request.contextPath}/declarations">Back to List</a>
</c:if>

</body>
</html>