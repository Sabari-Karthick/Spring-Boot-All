package com.batman.notes;
/**
 * 
 * @author karthick
 * 
 * 
 * 
 * What is CSRF problem?
CSRF :: It stands for CrossSiteRequestForgery Problem.
It stands for fishing or hacking technique of hacker or attacker, who makes the
innocent enduser sendhing his data to usersites and accounts.

eg: sending spammails,trapping mails
for different websites the attacker makes the victim to send following
details by showing lottery ticket details.
<form action ="http://icicibank.com/transferfunds" method="POST">
<input type="hidden" name="amount" value="10000"/>
<input type="hidden" name="srcAccount" value="444555666"/>
<input type="hidden" name="desAccount" value="656778"/>
<input type='submit' value='clickheretowinlottery'/>
</form>

(or)

<a href='http://icicibank.com/transferfunds?
amount=10000&srcAccount=444555666&desAccount=656778">Click here to win Lottery </a>
+++++++++++++++++++++++++++++++
Feeling CSRF problem practially
+++++++++++++++++++++++++++++++
1. By default CSRF will be enabled in SpringBoot or Spring applications.
http.csrf().disable();
2. run springboot security application with authentication and to use one or two
services
http://localhost:99999/bank/

|
click on check balance
|
username : sachin
password : tendulkar
click on login ==========> ShowBalance Page
balance :: 40734312
Home
logout

3. Create another dynamic webproject with an index.html page
index.html
++++++++++
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN"
"http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Login Page</title>
</head>
<body>
<form action="http://localhost:9999/bank/balance" method="post"">
<input type="submit" value="click here to win lottery" />
</form>
</body>
</html>
4. Run the application by keeping the oldbrowser ready, without logout
we can feel the fishing or hacking problem by clicking the button.
++++++++++++++++
Solution to CSRF
++++++++++++++++
1. make sure CSRF is disabled in "SecurityConfig" class.[default it will be enabled
in SpringBoot]
2. add CSRF token in custom-login.html which is a form page
<input type="hidden" th:name="${_csrf.parameterName}" th:value="$
{_csrf.token}"/>
3. In another webapplication index.html try to send the request
<form action="http://localhost:9999/bank/balance" method="post"">
<input type="submit" value="click here to win lottery" />
</form>
How does CSRF internally works?
when csrf protection is enabled,one session token will be generated as a session
attribute having
_csrf as token name and "32" digits hexadecimal value.
using the following hidden box
<input type="hidden" th:name="${_csrf.parameterName}" th:value="$
{_csrf.token}"/>
we try to get the csrf token name and token value to the form page along with
submission.
The security environment at the server side takes the token name and value coming
from browser and validates with already available session
token value. if it is matching then the activities will be continued or allowed, if

request comes with invalid token or no token then
error will be used.
 *
 */
public class CSRF {

}
