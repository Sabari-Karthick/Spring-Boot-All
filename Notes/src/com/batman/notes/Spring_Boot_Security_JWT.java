package com.batman.notes;
/**
 * 
 * @author _karthick
 *
 * JWT --> JSON Web Token
 * To create a standard way for two parties to communicate securely
 * It is open industry standard specification given by RFC 7519
 * 
 *  Authorization Strategies:
 *  
 *  Using Tokens: ->They have one limitation which is the HTTP because of its stateless nature 
 *  
 *  
 *  1.  Session Token -->Reference Tokens -> refer to state
 *           -->Once Signed In a token will be generated which indicated the session created which remembers the user until the session is closed
 *           -->Most common approach is save the sessionID in the cookie so that for next requests the id will be attached in the cookie header
 *           -->EG: Like registering and give them back the ID
 *              SessionID + cookie
 *   
 *    With modern web apps this approach will not be good
 *    In micro-service architecture the loadbalancer will decide whih server to handle the load
 *    so the session id created in one server may not be available for others
 *    so a caching mechanism may be implemented like redis cache but it results in single point-off  failure as if redis may get down 
 *     
 *    But another approach is the use of sticky session algorithm for which the all request are forwarded to that server which manages the authorization,which created the session
 *           -> But this is not scalable
 *           
 *     Simply session information cannot be shared with multiple micro service instances           
 *       
 *       
 * 2.  JWT:--> Value Tokens
 *     It is not for authentication it is for future authorization --> to remember the user
 *    Instead of returning the Id it return the entire user response as a signed JSON payload
 *    EG: Like the letter with the information with a officer sign so it can be used anywhere in the office
 *    Every time the client sends the subsequent request the client send the JWT along with it , so the server no nee'd to save anything
 *    the security is maintained/handled by returning the JSON  in special signed format that is with a signature 
 *    It can be also send using cookies
 *    It doesn't look like JSON
 *    
 *   They have one limitation which is the HTTP because of its stateless nature 
 *    
 *    
 *  Structure Of JWT:
 *  
 *    Token with JSON value
 *    Most JWT's are separated into three different parts:
 *          Main Part:Payload--> Encrypted -> B64
 *          Top:Header --> how the JWT is signed -> contains which algorithm is used to verify the signature
 *          End:Signature -> it is not for encryption/decryption it is for the server to validate the header+ payload is correct
 *          
 *          the signature String can only be computed by the server which signed and issused  the token
 *          
 *          if the details of  the payload is modified the signature won;t match as the signature is created for the original data hence it identifies the wrong/malicious request
 *          
 *    How signature is created and verified:
 *         The signature is created by an algorithm which is mentioned in the header
 *         An server can have multiple algorithm
 *         Even though the algorithm is exposed in the header the signature cannot be created
 *            because the creature of the signature requires a secret key which is only known to the server
 *            
 *            Signatuer= HMACSHA64( base64(header)+"."+base64(paylooad)+"."+secretkey)
 *     
 *     
 *     Flow:
 *     
 *     USERID+PASSWORD ---> SERVER
 *                             |
 *                             |
 *                         Authenticates----->Created JWT-------Sends------>CLIENT
 *                                                                            |
 *                                                                            |
 *                                                                      Saved on Client Side                (HTTP Header is K,V pair)     
 *                                                                        (Local Storage or Cookie)---------JWT IN HTTP Header---------->SERVER
 *                                                                                                          (Authorization:Bearer JWT)
 *    
 *    
 *    
 *    It Decryptes the header and payload and compute  the signature by using the algorithm and matches with the signature of the server
 *    
 *    JWT's can be stealable that is anyone have the valid JWT can use it
 *    So it is recommended to use JWT with other mechanisms
 *    The common way is to use with OAuth to prevent from stealing of JWT
 *    
 *    
 *    
 *    
 *    Disadvantages:
 *     It is not private
 *     If the sessionID is leaked it can be terminated or made expired so recovery after stealing is possible
 *     But JWT  does not have any error recovery mechanism , still it supports expiry of JWT but managing it is tricky as there is no end process in server
 *     We can make the JWT invalid but the server needs to keep the list  of backlisted JWT 
 *     No immediate sign out feature 
 *    
 */
public class Spring_Boot_Security_JWT {

}
