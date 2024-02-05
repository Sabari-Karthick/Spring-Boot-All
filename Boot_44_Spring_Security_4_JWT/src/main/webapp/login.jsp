<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Login</title>
</head>
<body>

${SPRING_SECURITY_LAST_EXCEPTION.message}
<form action="login" method="post">
Enter UserName::<input type="text" name="username" required="required" ><br>
Enter Password::<input type="password" name="password" required="required" ><br>
<input type="submit" value="login">


</form>

</body>
</html>