<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Dashboard</title>
</head>
<body>

<h2>Welcome, <c:out value="${employee.firstName}" /> <c:out value="${employee.lastName}" /></h2>

<c:if test="${not empty message}">
    <div class="alert alert-warning">${message}</div>
</c:if>


<p><strong>Email:</strong> <c:out value="${employee.email}" /></p>
<p><strong>Contact Number:</strong> <c:out value="${employee.contactNumber}" /></p>
<p><strong>Role:</strong> <c:out value="${employee.roleName}" /></p>
<p><strong>Department:</strong> <c:out value="${employee.departmentName}" /></p>
<p><strong>Designation:</strong> <c:out value="${employee.designationName}" /></p>
<p><strong>Date of Joining:</strong> <c:out value="${employee.dateOfJoining}" /></p>
<p><strong>Date of Birth:</strong> <c:out value="${employee.dateOfBirth}" /></p>
<p><strong>Address:</strong> <c:out value="${employee.address}" /></p>
<p><strong>Reporting Manager ID:</strong> <c:out value="${employee.reportingManager}" /></p>
<p><strong>About Employee:</strong> <c:out value="${employee.aboutEmployee}" /></p>
<p><strong>Created By:</strong> <c:out value="${employee.createdBy}" /></p>
<p><strong>Created At:</strong> <c:out value="${employee.createdAt}" /></p>
<p><strong>Modified By:</strong> <c:out value="${employee.modifiedBy}" /></p>
<p><strong>Modified At:</strong> <c:out value="${employee.modifiedAt}" /></p>
<p><strong>Status:</strong> <c:out value="${employee.status}" /></p>


<c:if test="${not empty employee.profilePicture}">
    <p><strong>Profile Picture:</strong></p>
    <img src="${employee.profilePicture}" alt="Profile Picture" width="150" height="150">
</c:if>

</body>
</html>
