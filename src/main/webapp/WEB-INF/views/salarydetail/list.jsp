<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Salary Details</title>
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
<h1>Salary Details</h1>

<h2>Add Employee Salary to Declaration</h2>
<form action="${pageContext.request.contextPath}/salarydetails" method="post">
    <label>Declaration:</label>
    <select name="declarationId" required>
        <c:forEach var="declaration" items="${declarations}">
            <option value="${declaration.id}">
                    ${declaration.employer.companyName} - ${declaration.declarationMonth}/${declaration.declarationYear}
            </option>
        </c:forEach>
    </select><br/><br/>

    <label>Employee:</label>
    <select name="employeeId" required>
        <c:forEach var="employee" items="${employees}">
            <option value="${employee.id}">${employee.fullName}</option>
        </c:forEach>
    </select><br/><br/>

    <label>Declared Salary:</label>
    <input type="number" step="0.01" name="declaredSalary" required/><br/><br/>

    <button type="submit">Add Salary</button>
</form>

<hr/>

<h2>Salary Details</h2>
<table border="1" cellpadding="8">
    <thead>
    <tr>
        <th>ID</th>
        <th>Employee</th>
        <th>Declared Salary</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach var="detail" items="${details}">
        <tr>
            <td>${detail.id}</td>
            <td>${detail.employee.fullName}</td>
            <td>${detail.declaredSalary}</td>
        </tr>
    </c:forEach>
    </tbody>
</table>

<br/>
<a href="${pageContext.request.contextPath}/declarations">Back to Declarations</a>

</body>
</html>