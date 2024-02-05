package com.batman.notes;
/**
 * 
 * @author _karthick
 * 
 * => Security is important for webapplication 
 * => To protect our application and application data we need to implement security. 
 * => Spring Security we can use to secure our webapplications. 
 * => To secure our springboot application, we need to add below starter in pom.xml 
 *    	<dependency> 
 *     		<groupId>org.springframework.boot</groupId> 
 *     		<artifactId>spring-boot-starter-security</artifactId> 
 *     		<scope>test</scope>
 *     </dependency> 
 *  
 *  => When we add this dependancy in pom.xml file then our application will be secured with basic authentication. 
 *  
 *  => We need to use below credentials to access our application
 *     	user     :: root
 *     password :: <copy pwd from console>
 *     
 *   => When we acess or application in browser,then it will display "Login form" to authenticate the request.
 *   => To access secured RestApi through POSTMAN,we need to set Auth values in POSTMAN and send the request.
 *
 * How to override SpringSecurity Random Password?
 *    To override random credentials, we can configure security credentials in application.properties/application.yml file
 *    
 *    spring.security.user.name=ineuron 
 *    spring.security.user.password=ineuron123
 * 
 *    How to secure specific URL Patterns? 
 *      -> When we add spring-boot-security in pom.xml file then by default springboot will apply security filters to all the url patterns binded to the methods of the RestController
 *      -> In reality we should not provide security for all the methods, it is required only for few methods.
 *    
 *     => In order to achieve the above requirement we neeed to Customize security Configuration in our project as shown below
 *     @Configuration 
 *     @EnableWebSecurity
 *     public class SecurityConfig { 
 *     
 *     @Bean
 *     public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
 *     		http.authorizeHttpRequests(
 *                request -> request
 *                 	          .antMatchers("/", "/login", "/about").permitAll()
 *                            .anyRequest().authenticated())
 *                            .formLogin();
 *               return http.build();
 *               }
 *             }
 *    
 */
public class Spring_Boot_Security {

}
