<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Salary Declarations</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/Css/style.css">
</head>
<body>
<nav style="display: flex; gap: 12px;">
    <a style="text-decoration: none" href="${pageContext.request.contextPath}/employers">Manage Employers</a>
    <a style="text-decoration: none" href="${pageContext.request.contextPath}/employees">Manage Employees</a>
    <a style="text-decoration: none" href="${pageContext.request.contextPath}/declarations">Salary Declarations</a>
    <a style="text-decoration: none" href="${pageContext.request.contextPath}/salarydetails">Salary Details</a>
    <a style="text-decoration: none" href="${pageContext.request.contextPath}/contributions">Contributions & Social Rights</a>
</nav>

<h1>Salary Declarations</h1>

<c:if test="${not empty error}">
    <p style="color:red">${error}</p>
</c:if>

<h2>New Declaration</h2>
<form action="${pageContext.request.contextPath}/declarations" method="post">
    <label>Employer:</label>
    <select name="employerId" required>
        <c:forEach var="employer" items="${employers}">
            <option value="${employer.id}">${employer.companyName}</option>
        </c:forEach>
    </select><br/><br/>

    <label>Month (1-12):</label>
    <input type="number" name="declarationMonth" min="1" max="12" required/><br/><br/>

    <label>Year:</label>
    <input type="number" name="declarationYear" min="2000" max="2100" required/><br/><br/>

    <button type="submit">Create Declaration</button>
</form>

<hr/>

<h2>List of Declarations</h2>
<table border="1" cellpadding="8">
    <thead>
    <tr>
        <th>ID</th>
        <th>Employer</th>
        <th>Month</th>
        <th>Year</th>
        <th>Declaration Date</th>
        <th>Actions</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach var="declaration" items="${declarations}">
        <tr>
            <td>${declaration.id}</td>
            <td>${declaration.employer.companyName}</td>
            <td>${declaration.declarationMonth}</td>
            <td>${declaration.declarationYear}</td>
            <td>${declaration.declarationDate}</td>
            <td>
                <a href="${pageContext.request.contextPath}/salarydetails?declarationId=${declaration.id}">
                    Add Salaries
                </a> |

                <form action="${pageContext.request.contextPath}/declarations"
                      method="post" style="display:inline"
                      onsubmit="return confirm('Are you sure you want to delete this declaration?')">
                    <input type="hidden" name="_method" value="DELETE"/>
                    <input type="hidden" name="id" value="${declaration.id}"/>
                    <button type="submit">Delete</button>
                </form>
            </td>
        </tr>
    </c:forEach>
    </tbody>
</table>

<br/>
<a href="${pageContext.request.contextPath}/employers">Back to Employers</a>

</body>
</html>