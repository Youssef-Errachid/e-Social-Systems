<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Employees</title>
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

<h1>Employees</h1>

<h2>Add Employee</h2>
<form action="${pageContext.request.contextPath}/employees" method="post">
    <label>Full Name:</label>
    <input type="text" name="fullName" required/><br/><br/>

    <label>Monthly Salary:</label>
    <input type="number" step="0.01" name="monthlySalary" required/><br/><br/>

    <label>Employer:</label>
    <select name="employerId" required>
        <c:forEach var="employer" items="${employers}">
            <option value="${employer.id}">${employer.companyName}</option>
        </c:forEach>
    </select><br/><br/>

    <button type="submit">Add Employee</button>
</form>

<hr/>

<h2>List of Employees</h2>
<table border="1" cellpadding="8">
    <thead>
    <tr>
        <th>ID</th>
        <th>Full Name</th>
        <th>Monthly Salary</th>
        <th>Employer</th>
        <th>Actions</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach var="employee" items="${employees}">
        <tr>
            <td>${employee.id}</td>
            <td>${employee.fullName}</td>
            <td>${employee.monthlySalary}</td>
            <td>${employee.employer.companyName}</td>
            <td>
                <a href="${pageContext.request.contextPath}/employees?id=${employee.id}">View</a> |

                <a href="${pageContext.request.contextPath}/employees?action=edit&id=${employee.id}">Edit</a> |

                <form action="${pageContext.request.contextPath}/employees"
                      method="post" style="display:inline"
                      onsubmit="return confirm('Are you sure you want to delete this employee?')">
                    <input type="hidden" name="_method" value="DELETE"/>
                    <input type="hidden" name="id" value="${employee.id}"/>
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