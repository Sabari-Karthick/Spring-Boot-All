<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    <%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Update</title>
</head>
<body>
<form:form modelAttribute="emp" action="./update" >
  <table style="align-content: center;margin-left: 35%;">
    <tr><td>Employee number:: </td> <td><form:input type="text" path="eno"/>
</td></tr>
<tr><td>Employee name:: </td> <td><form:input type="text" path="ename"/>
</td></tr>
<tr><td>Employee address:: </td> <td><form:input type="text" path="eadd"/>
</td></tr>
<tr><td>Employee salary:: </td> <td><form:input type="text" path="salary"/>
</td></tr>
<tr><td colspan="2"><input type="submit" value="register"> </td> </tr>
    
    
    </table>


</form:form>
</body>
</html>