package com.batman.notes;

/**
 * https://www.jessym.com/articles/stateless-oauth2-social-logins-with-spring-boot#stateless-authentication-one-time
 * https://rj93.medium.com/spring-webflux-and-oauth-2-0-47e0c32c0a7a
 *
 * JWT(JSON Web Tokens) 
 * 
 *   
 *    => While implementing security in client-server application(either webapplication or distrubuted application) the client authentication is very important. 
 *    => What is clientAuthentication? 
 *         Ans.Making the enduser to submit credentials or identity to the server application and making server app validating those details is called "Client-Authentication". 
 *             eg: Logging by submitting username and password for any applications. 
 *                 Logging by using faceid 
 *                 Logging by using otp etc...
 *   
 *   Client Authentication in Client-Server application can be done in 2 ways 
 *         a. Stateful Authentication 
 *              => Working with HttpSession based SessionManagement, Session Tracking technique Server will hold the client state during a session.
 *            => state reprsents the data,like client data(username,password) that is stored at the server app and it will be used across multiple requests. 
 *            Since the server remembers the data we say such type of authentication as "Stateful Authentication". 
 *            => On a webapplication, if we apply session tracking then webapplicaion remembers and stores the clientdata(state) across multiple requests. 
 *            This makes a webapplication a "StateFul" WebApplication.
 *    
 *         b. Stateless Authentication => Working with Tokens, Generating the token we can get the Support of JSON WEB Tokenizer(JWT) 
 *            Server doesn't hold client state in any angle.
 *            (this is not accurate in terms of jwt -> refer another JWT notes)
 *            => The server app will generate token, which goes to client and the token will be stored at the client side. 
 *            => This token will be sent to Server along with every request, Generally token will have an expriy time. 
 *            => Once the token is expired at the server side, the client sent token will fail in token validation and the response will be sent as "login page/error page". 
 *            => Here no state(user,pwd) of Client are stored in server app so we say a "StateLess Authentication".
 *   
 *   
 *   Q> Where should Stateful Authentication and Where should we use Stateless Authentication?
 *         Regular webapplication which interacts with enduser directly uses "Stateful Authentication". 
 *         
 *         eg: Facebook.com,amazon.com,ineuron.com,redbus.com,gmail.com,flipkart.com (SessionTracking)
 *         
 *         In Server to Server communication nothing but restful services interaction we need to go for "Stateless Authentication" 
 *              eg: flipkart interacting with paytm or gpay or phonepe.
 *  
 *   Different places where Stateless Authentication will be used:
 *       1. Server to Server Communication(B2B) 
 *       2. While enabling the horizontal scaling for the aplicaon(Microservices) 
 *       3. While Implementing Resource Grant Security(OAuth Application)
 *       
 *       
 *  Benefits of Working with Stateless Authentication 
 *       a. Since it is stateless concept, it doesn't allocate any memory at the server side, so no burden on the server 
 *       b. It is very good for Distrubuted and also for Microservices based applicatio development.
 *       
 *  Limitations 
 *      a. The token is validated on evey request. 
 *      b. If the token is passed on to other users,they can access the entire client information and perform all operations as a Authorized client.
 *      
 *                
 *  To implement this token based authorization, we need to generate and validate the tokens by using the support of "JWT". 
 *  JWT is an OpenSource API, that supports generating the tokens based on the given client details and secrete-key(password)
 *  
 *                
 *   JWT  
 *         => it is used for stateless authentication, which is capable of generating tokens.
 *         => Information is :: https://jwt.io/
 *         => The content which is not readable is called "Encoded Content". 
 *         => JWT token message is "Encoded Content". 
 *         => Decoding the content means => getting readable content from the encoded content. 
 *         
 *    => JWT toke contains 3 parts 
 *         a. HEAD : JWT Specific information like algorithm,type, etc.. 
 *         b. PAYLOAD : Claims info like clienid,clientname,issuername,expirydata 
 *         c. SIGNATURE : BASE64Encoded(header) + BASE64Encoded(body/payload) mixed with Secrete-key.
 *         
 * To generate the token and to get the claims information from generated token we use "JWT" API. 
 *    
 *      maven depenancy 
 *      a. jjwt 
 *      b. jaxb-api                     
 *                      
 *            
 *   
 */
public class Spring_Boot_Security6_JWT {

}
