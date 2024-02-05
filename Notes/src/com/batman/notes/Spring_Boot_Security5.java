package com.batman.notes;

/**
 * 
 *   
 *   
 *   Control flow
a. In browser that is pointing to client app screen(redbus screen) enduser
clicks on fb login.
b. The Clientapp(redbus) makes you to provide login credentials of fb to
provide permission to use fb user details(request for access grant)
c. once we complete the fb login and "continue" as user, we can say "Access
Granted(permisssion provided)".
d. ClientApp(redbus) goes to Auth server of FB for clientapp,userdetails
validation by carring the client id,secretid,login details.
e. FB auth server validates the client app and user provides one
ACCESSTOKEN(id) which is valid for current user and current client app to performs
certain
operations in the Resources(if end user tries to change it won't work)
f. Clientapp(redbus) makes a request resource server of FB having the
ACCESSTOKEN(ID)
g. Resource Server of FB validates the ACCESSTOKEN provides the required and
permitted UserData to ClientApp.
h. Finally Clientapp(redbus) get Userdata and uses that data to provide the
services to the EndUser.


1. Go to FB developers url(https://developers.facebook.com/)(login to the facebook
account and continue the steps)
2. Create a FB application by clicking on MyAps button
3. Provid the following details like
APPname : ineuronApp
emailid : .....
appdomain : http://locahost:9999
create ap :
4. Gather client app/Appid secrete id of the app
Dashboard -> settings -> basic

client-id = 847071590373273
secrete-id = 4bc787395a9574f5bf7607b136129679
1. Create an application with the following starter files
a. SpringSecurity
b. SpringWeb
c. Thymeleaf

d. Oauth2.x
e. devtools
 *   
 *   
 *   
 *   
 *   1. Register Clientapp with google api
go to http://console.developers.google.com/

|
Select a project section
|
Create a new project
a. Enter a new project name(iNeuronApp)
b. Ignore location text box(default will be No Organisation)
c. click on create

2. Make iNeuronApp as the active project by selecting it
3. Go to Credentials -> click on create credentials -> click on OauthClientId->
configureConsent screen
-> select external -> click on create
provide the following details in the opened tab
a. AppName
b. UserSupport email
c. provider developer contact information
d. click on save and continue, save and continue

4.Go to credentials -> click on create credentials -> Select OuthClientId ->
application type : webapplication
now select URI : http://localhost:9999 (application uri)
now select Authorized redirect URI :
http://localhost:9999/login/oauth2/code/google (fixed uri)
now click on create
5.Copy the generated client-id and secrete-id as shown below
client-id : 971870997040-
8hpr3j36r5sn478blkk8rtln2d4eev50.apps.googleusercontent.com
secrete-id: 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
6. add these information in application.properties/.yml file
spring:
security:
oauth2:
client:
registration:
google:
client-id: 971870997040-
8hpr3j36r5sn478blkk8rtln2d4eev50.apps.googleusercontent.com
client-secret: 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
 *   
 *  
 */
public class Spring_Boot_Security5 {

}
