<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Edit Employee</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/Css/style.css">
</head>
<body>

<h1>Edit Employee</h1>

<form action="${pageContext.request.contextPath}/employees" method="post">
    <input type="hidden" name="_method" value="PUT"/>
    <input type="hidden" name="id" value="${employee.id}"/>

    <label>Full Name:</label>
    <input type="text" name="fullName" value="${employee.fullName}" required/><br/><br/>

    <label>Monthly Salary:</label>
    <input type="number" step="0.01" name="monthlySalary"
           value="${employee.monthlySalary}" required/><br/><br/>

    <label>Employer:</label>
    <select name="employerId" required>
        <c:forEach var="employer" items="${employers}">
            <option value="${employer.id}"
                ${employer.id == employee.employer.id ? 'selected' : ''}>
                    ${employer.companyName}
            </option>
        </c:forEach>
    </select><br/><br/>

    <button type="submit">Update</button>
    <a href="${pageContext.request.contextPath}/employees">Cancel</a>
</form>

</body>
</html>