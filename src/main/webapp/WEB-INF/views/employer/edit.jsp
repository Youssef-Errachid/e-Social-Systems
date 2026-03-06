<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Edit Employer</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/Css/style.css">
</head>
<body>

<h1>Edit Employer</h1>

<form action="${pageContext.request.contextPath}/employers" method="post">
    <input type="hidden" name="_method" value="PUT"/>
    <input type="hidden" name="id" value="${employer.id}"/>

    <label>Company Name:</label>
    <input type="text" name="companyName" value="${employer.companyName}" required/><br/><br/>

    <label>Sector of Activity:</label>
    <input type="text" name="sectorOfActivity" value="${employer.sectorOfActivity}" required/><br/><br/>

    <button type="submit">Update</button>
    <a href="${pageContext.request.contextPath}/employers">Cancel</a>
</form>

</body>
</html>