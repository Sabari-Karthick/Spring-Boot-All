package com.batman.notes;

/**
 *
 *  During the execution if any exception occurs like entering wrong username or wrong password it would redirect to "access_denied.jsp" page.
 *  
 *  
 *  Limitations of Basic Mode Authentication  
 *      1. Dialog box asks for username and password,but it can't be customzied 
 *      2. It doesn't allow the features like 
 *           a. logout b. remember me c. SessionMaxActiveCount Limit ....  
 *           
 *  To resolve this problem we need to go for  
 *         a. httpBasic() -> gives basic mode of Authentication 
 *         b. formLogin() -> gives FORM mode of Authentication.
 *
 *
 *
 *   Another filter  
 *        a. and().rememberMe()
 *        
 *        => It adds another filter called "Remember Me Authentication".
 *        => Internally it uses persistent cookies to remember the given username and password with "48 hours expiry time". 
 *        => In this 48 hours after successfull login, if u close the browser by the taking the url from browser address bar and again if we login we can use the same URL to get bak the page without performing signin activity.
 *        
 *        b. and().logout()
 *            => It adds another filter called Logout". 
 *            => it helps us to provide sign up activity having the url with request path "/logout" by defualt.
 *            
 *        c. and().sessionManagement().maximumSession(2).maxSessionPreventsLogin(true) 
 *             => it adds another filter to control the no of sessions for each user to operate the application.
 *
 *
 *
 *  Session  
 *      If login is successfull it creates a session 
 *            HttpSession session = request.getSession(true) 
 *            
 *      To access the existing session 
 *            HttpSession session =request.getSession(false) 
 *            
 *      To stop the seesion 
 *              session.invalidate() 
 *              
 *      To specify the maxinactive interval period of session 
 *              session.maxInactiveInterval(20)
 *
 * 
 *
 *
 *
 *
 */
public class Spring_Boot_Security3 {

}
