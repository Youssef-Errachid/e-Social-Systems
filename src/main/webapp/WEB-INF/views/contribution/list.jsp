<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Contributions</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/Css/style.css">
</head>
<body>

<nav>
    <a href="${pageContext.request.contextPath}/employees">Manage Employees</a>
    <a href="${pageContext.request.contextPath}/declarations">Salary Declarations</a>
    <a href="${pageContext.request.contextPath}/salarydetails">Salary Details</a>
    <a href="${pageContext.request.contextPath}/contributions">Contributions & Social Rights</a>
    <a href="${pageContext.request.contextPath}/employers">Manage Employers</a>
</nav>

<h1>Contributions</h1>

<h2>Check Social Rights</h2>
<form action="${pageContext.request.contextPath}/contributions" method="get">
    <label>Employee:</label>
    <select name="employeeId" required>
        <c:forEach var="employee" items="${employees}">
            <option value="${employee.id}">${employee.fullName}</option>
        </c:forEach>
    </select>
    <button type="submit">View Rights</button>
</form>

<hr/>

<table border="1" cellpadding="8">
    <thead>
    <tr>
        <th>ID</th>
        <th>Employee</th>
        <th>Employee Contribution</th>
        <th>Employer Contribution</th>
        <th>Total</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach var="contribution" items="${contributions}">
        <tr>
            <td>${contribution.id}</td>
            <td>${contribution.salaryDetail.employee.fullName}</td>
            <td>${contribution.employeeContribution}</td>
            <td>${contribution.employerContribution}</td>
            <td>${contribution.totalContribution}</td>
        </tr>
    </c:forEach>
    </tbody>
</table>

<br/>
<a href="${pageContext.request.contextPath}/employers">Back to Employers</a>

</body>
</html>