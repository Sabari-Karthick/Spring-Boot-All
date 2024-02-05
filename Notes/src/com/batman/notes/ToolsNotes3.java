package com.batman.notes;


/**
 * @author _karthick
 * 
 * 
 * What is Logging? 
 *   The process of keeping track of application's flow of execution is called "Logging". 
 *   using logging generated log messages we can find the state of the application execution in any given date and time logging keeps track of components and code that are involved in application execution. 
 * Auditing: 
 *     logging keeps track of various components and code that are involved in execution of application.
 *     [getting classname,methodnames,blocks,modules that are involved in application execution] 
 *     Auditing keeps track of various activities done by the user while operating the application. 
 *     [getting the activities like usersignedin,opened inbox, repliedmail,..... signedout] 
 *   Note: Auditing is one of the use case of "logging". 
 *     The special log messages of logging that keeps track of user activities w.r.t application execution is called "Auditing".
 *  
 *  Use case of Logging:
 *   -> While performing unit testing,if the test results in negative we need to debug the code to know the reason, in that case log messages are useful for developers 
 *   -> While fixing the bugs given by tester,the developers needs to know the state of the application execution that needs the support of log messages. 
 *   -> After releasing the project,we get production bugs from clients org given by end users through onsiteteam, the offshore team uses the log messages to know the state of the execution when bug was rised through log messages.
 *   
 *   
 * Note:  
 * onsite =>go to client org location to recieve,install,maintain the project 
 * ofsite =>stays in the software company to release the project and fix the production bugs given by client org. offsite team is a supporting team to onsite team. 
 * While maintaining the project there will be production environment,if the project is down all of a sudden then the maintainence team sends the exception related to special log file to know the reason and fix the problems. 
 * while taking the backup of DBS/w and bringing the DB s/w back to normal software after crash, we take the support of logs. 
 * While performing transaction support, we need the support of log messages. 
 * Every project contains the following 4 environments 
 *       a. Dev environment. 
 *       b. Testing environment. 
 *       c. UAT environment. 
 *       d. Production environment. 
 *   UAT,Production => belongs to Client organisation 
 *   Note: The code related to logging will be added to project during devleopment only, but it will used in different phases of the project. 
 *   We can do logging in java applications using a. System.out.println() b. System.err.println() 
 *  but the above 2 methods are having limitations 
 *         a. We cannot write log messages only to the console monitor while will be lost after some amount of time. 
 *         b. We cannot categorize log messages 
 *         c. We cannot format log messages 
 *         d. We cannot write log messages to different destinations like file,dbs/w,mailserver etc.... 
 *         e. We cannot see old log messages after few days/hours(particular date and time log messages) 
 *         f. We cannot filter log messages while retreiving 
 *         g. Writing messages to console monitor using System.out.pritln() is a single threaded process,so this is not suitable in case of web environment(webapps). 
 *     To overcome this problems we need to go for 
 *          a. JavaAssertions (from JDK SunMS) 
 *          b. Javalogging api given in java.util package(from JDK SunMS) 
 *          c. commons logging(apache) 
 *          d. jboss logging(redhat) 
 *          e. log4j(apache => best in market) 
 *          f. logback (adobe)  
 *          
 *  SL4J :
 *     -> It stands for Standard Simple logging facade for Javac
 *     -> It provides abstraction on mulitple logging api/tools/framework and providescunified api for logging by internally usingcour choice logging api.
 *     
 *       
 *  Log4j Advantages:
 *  
 *  1. Allows to categorize the log messages and we can add priorities for log messages.   
 *                 DEBUG<INFO<WARN<ERROR<FATAL  
 *  Use DEBUG level for normal confirmation code flow statements 
 *     eg: main() method start,main() end ,start of b.method and end of b.method etc... 
 *  Use INFO level for important confirmation of code flow statements 
 *     eg: connection established with DB s/w, login successfull, OTP generated,..... 
 *  Use WARN level to write log messages for code that should not used/executed but some home used and executed. 
 *     eg: especially useful when we used deprecated api's/poor api's on temporary basis. 
 *  Use ERROR level to write log messages from know exceptions related to catch blocks like  (SQLException e),catch(IllegalArgumentException e)  
 *  Use FATAL level to write log messages from unknow exceptions related catch blocks like (Exception e),catch(Throwable t) etc. 
 *  In testing environment what is the difference b/w bug and issue? 
 *             bug => code exists, but the expected functionality is not coming(wrong logic) 
 *                       eg: click on home hyperlink,redirecting to aboutus page.  
 *             issue=> feature/functionality is missing.
 *  
 *  2. Allows us to write/record log messages to different destinations like console,files,dbs/w,mailserver etc. 
 *  3. Allows us to format log messages using different layouts like (HTML layout, XMLLayout...) 
 *  4. Allows to retreive log messages using filters ALL<DEBUG<INFO<WARN<ERROR<FATAL<OFF  
 *  Note: In realtime for every app 2 log-files will be maintained 
 *            a. Common log files(records all logs messages end to end) 
 *            b. Exception log files(records only ERROR and FATAL level log messages.. useful when system/project is down) 
 *  5. Can change the inputs of the app related to log4j either using properties file or xml files. 
 *  6. Log4j can write log messages to files/console/other destination as parallel process. 
 *  7. It is industry standard.           
 *  
 *  
 *  
 */
public class ToolsNotes3 {

	
	
}
