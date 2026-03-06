<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Employers</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/Css/style.css">
</head>
<body>

<nav style="display: flex; gap: 12px;">
    <a style="text-decoration: none" href="${pageContext.request.contextPath}/employees">Manage Employees</a>
    <a style="text-decoration: none" href="${pageContext.request.contextPath}/declarations">Salary Declarations</a>
    <a style="text-decoration: none" href="${pageContext.request.contextPath}/salarydetails">Salary Details</a>
    <a style="text-decoration: none" href="${pageContext.request.contextPath}/contributions">Contributions & Social Rights</a>
    <a style="text-decoration: none" href="${pageContext.request.contextPath}/employers">Manage Employers</a>
</nav>

<h1>Employers</h1>

<c:if test="${not empty error}">
    <p style="color:red">${error}</p>
</c:if>

<!-- Add Employer Form -->
<h2>Add Employer</h2>
<form action="${pageContext.request.contextPath}/employers" method="post">
    <label>Company Name:</label>
    <input type="text" name="companyName" required/><br/><br/>
    <label>Sector of Activity:</label>
    <input type="text" name="sectorOfActivity" required/><br/><br/>
    <button type="submit">Add Employer</button>
</form>

<hr/>

<h2>List of Employers</h2>
<table border="1" cellpadding="8">
    <thead>
    <tr>
        <th>ID</th>
        <th>Company Name</th>
        <th>Sector of Activity</th>
        <th>Actions</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach var="employer" items="${employers}">
        <tr>
            <td>${employer.id}</td>
            <td>${employer.companyName}</td>
            <td>${employer.sectorOfActivity}</td>
            <td>
                <a href="${pageContext.request.contextPath}/employers?id=${employer.id}">View</a> |

                <a href="${pageContext.request.contextPath}/employers?action=edit&id=${employer.id}">Edit</a> |

                <form action="${pageContext.request.contextPath}/employers"
                      method="post" style="display:inline"
                      onsubmit="return confirm('Are you sure you want to delete this employer?')">
                    <input type="hidden" name="_method" value="DELETE"/>
                    <input type="hidden" name="id" value="${employer.id}"/>
                    <button type="submit">Delete</button>
                </form>
            </td>
        </tr>
    </c:forEach>
    </tbody>
</table>

</body>
</html>