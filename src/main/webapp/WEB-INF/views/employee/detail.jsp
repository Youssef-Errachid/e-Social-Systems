<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Employee Detail</title>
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
<h1>Employee Detail</h1>

<c:if test="${not empty employee}">
    <table border="1" cellpadding="8">
        <tr><th>ID</th><td>${employee.id}</td></tr>
        <tr><th>Full Name</th><td>${employee.fullName}</td></tr>
        <tr><th>Monthly Salary</th><td>${employee.monthlySalary}</td></tr>
        <tr><th>Employer</th><td>${employee.employer.companyName}</td></tr>
    </table>

    <br/>
    <a href="${pageContext.request.contextPath}/contributions?employeeId=${employee.id}">
        View Social Rights
    </a> |
    <a href="${pageContext.request.contextPath}/employees">Back to List</a>
</c:if>

<c:if test="${empty employee}">
    <p style="color:red">Employee not found.</p>
    <a href="${pageContext.request.contextPath}/employees">Back to List</a>
</c:if>

</body>
</html>
