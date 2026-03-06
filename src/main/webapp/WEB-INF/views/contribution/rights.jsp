<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Social Rights</title>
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
<h1>Social Rights</h1>

<c:if test="${not empty employee}">
    <h2>${employee.fullName}</h2>

    <table border="1" cellpadding="8">
        <tr><th>Total Months Declared</th><td>${monthsDeclared}</td></tr>
        <tr><th>Total Contributions</th><td>${totalContributions}</td></tr>
    </table>

    <hr/>

    <h3>Contribution History</h3>
    <table border="1" cellpadding="8">
        <thead>
        <tr>
            <th>Month</th>
            <th>Year</th>
            <th>Declared Salary</th>
            <th>Employee Contribution</th>
            <th>Employer Contribution</th>
            <th>Total</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="contribution" items="${contributions}">
            <tr>
                <td>${contribution.salaryDetail.salaryDeclaration.declarationMonth}</td>
                <td>${contribution.salaryDetail.salaryDeclaration.declarationYear}</td>
                <td>${contribution.salaryDetail.declaredSalary}</td>
                <td>${contribution.employeeContribution}</td>
                <td>${contribution.employerContribution}</td>
                <td>${contribution.totalContribution}</td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
</c:if>

<br/>
<a href="${pageContext.request.contextPath}/contributions">Back</a>

</body>
</html>