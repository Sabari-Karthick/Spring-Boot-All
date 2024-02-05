package com.batman.notes;
/**
 * 
 * @author _karthick
 * 
 *  Keypoints about SpringBootMVC application:
 *  
 *   => SpringBoot MVC can be developed as Standalone webapp or deployable webapplication in webserver/Application Server. 
 *   => SpringBoot MVC Standalone web application means nothing but webapplication that uses "tomcat embeded server" so no need of arranging any external server explicitly[Good in development,testing environment] 
 *   => This application comes as a jar file,here SpringApplication.run() itself creates tomcat embeded server along with IOC container creation and DispatcherServlet Registration, no need of sepearte ServletInitializer class. 
 *   => SpringBootMVC deployable webapplication is nothing but webapplication that is deployable in any webserver as normal war file. 
 *   => Here Seperate ServletInitializer class is required extending from SpringBootServlet Initializer to create IOCcontainer and register DispatcherServlet dynamically. => In both the cases IOC container created is "AnnotationConfigWebApplicationContext".
 * 
 * 
 * Note:: While creating Spring-boot-mvc project if we select the type as "war", then the starter files will create 2 java files 
 *     a. Main class cum Configuration class having @SpringBootApplication 
 *        => The main() class is not required if we are running our App as Deployable webapplication using External Tomcatserver/any other server 
 *     b. ServletInitializer extending SpringBootServletInitializer 
 *        => This class is not required if we are running our application as standalone webapplication using embeded server. 
 *        
 *        
 *        BootMVCProj1-DisplayingHomePage 
 *                |=> src/main/java 
 *                               |=> in.ineuron 
 *                               |=> BootMvcProj1DisplayingHomePageApplication(@SpringBootApplication) 
 *                               |=> ServletInitializer(extends SpringBootServletInitializer) 
 *  Note: If we run springboot application as standalone app,then the SpringApplication.run() method takes care of multiple activities like 
 *       a. Creating an Embeded tomcat server 
 *       b. Creating an IOC container 
 *       c. Creating an DispatcherServlet having IOC-container 
 *       d. Creating an ErrorFilter classes objects 
 *       e. Registering DispatcherServlet,ErrorFilters dynamically with Servlet  Container so on..... 
 *    => By default SpringBootMVC Apps runs without ContextPath, To provide ContextPath for those Apps we need to add one special entry in application.properties
 *
 * 
 *  Note: Embeded tomcat server is not taking index.jsp as the default welcome file, but external tomcat server will take Only standalone execution of springbootmvc app takes the cfg "ContextPath" from application.properites file 
 *     The deployable webapplication execution in external server takes the project name as the "ContextPath". 
 *     If we are running SpringBootMVC app as a deployable app in external server, then we can comment main() of @SpringBootApplication class 
 *     If we are running SpringBootMVC app as a standalone app using embeded server then we can remove "ServletInitalizer" class.
 *     
 *      
 *  In order to get welcomepage/home page of the spring mvc app without typing index.jsp in the browser address(stanadlone webapp) or to avoid index.jsp,we need to take the handler method that give LVN of home page having request path="/".
 *  
 *  Working with Handler Methods:
 *          => If the handlerMapping method return type is "String" then it returns only "LVN" to dispatcher Servlet. 
 *          => If the handlerMapping method return type is "ModelAndView" then it return "Model Attributes" and "LogicalViewName" to DispatcherServlet.
 *          => If the DispatcherServlet receives ModelAndView Class Object from the Handler method then it makes the model attribute as the request scope data and it gives the recieved LVN to ViewResolver. 
 *          => Taking ModelAndView is a legacy approach, go for alternative.
 *              
 *   If the handler method return type is void,it takes the incoming request path as excluding("/") as LVN by using "RequestToViewNameTranslator" concept internally.
 *               eg:: incoming reuqest is "/wish", then it takes "wish" as LVN.
 *               
 *               
 *   Behind the scenes:
 *    
 *    => DispatcherServlet creates one SharedMemory called "BindingAwareModelMap" object to maintain model attributes having request scope. 
 *    => By exposing this BindingAwareModelMap objects to handler methods as a parameter we can add model data attributes to it (default scope is request) 
 *    => All view components belonging to same request scope can read and use model attributes data. 
 *    Note: If we are using InternalResourceViewResolver in SpringMVC applications, then all the view components must be in the same location (prefix) and in same technology(suffix). 
 *       To keep different view comps in different locations and in different technologies take the support of Multiple view resolvers.
 *  
 *  Sending the response directly to the browser without using DispatcherServlet:
 *   Since the DS creates the httpservletreq, httpservletresponse we can directly use the response object and return to the browser but it break the architecture so nvever use it
 *   These type of handler methods are so useful when we perform "FileDownloading" activities.               
 * 
 * Taking Model as the return type of HandlerMethod is a bad practise,because of the following reasons 
 *       a. We should know the process of Creation Model object explicitly 
 *       b. Internally created SharedMemory(BindingAwareModelMap) will be wasted 
 *       c. There is no control on LVN, we are forced to take the request uri as the logical name. 
 *  Taking Model as the parameter of the HandlerMethod is a good practise,because of the following reasons 
 *        a. Full Control of LVN. 
 *        b. Creating BindingAwareModelMap object as the sharedmemory is taken care by DispatcherServlet 
 *        c. Creating parameter type reference variable pointing to the sharedmemory is also taken care by DispatcherServlet. 
 *        d. Internally created SharedMemory(BindingAwareModelMap) will not be wasted.  
 *        e. Taking Parameter type as HashMap or Map we make Handler methods as "Non-Invasive".
 * 
 * 
 * We need to consider the following points while giving requestpath to handler methods of Controller class
 * 
 * a. The request path of handler method must start with "/". 
 * b. The request path of handler method is caseSensitive.
 * c. Multiple request have same request path with different request methods like POST/GET
 * 
 * Note:: Instead of using @RequestMapping by specifiying requestmode GET/POST we can directly use "@PostMapping" and "GetMapping". 
 * d. Taking @RequestMapping without requestpath takes "/" as default path
 * e. One Handler class can have multiple request path
 * f. RequestMapping with Mode should be unique with respect to controller class.
 * g. In SpringMVC max two methods can be taken without requestpath(One with GET request and another one with POST request)
 * h. If two controller class have two handler methods with same request type and request mode then we need to differentiate them at the Controller level using "global request path"
 * j. We cannot take ServletContext,ServletConfig object as a parameter of handler method becoz they are global objects which go for @Autowired injections more over they are not valid parameter types for handler methods,but we can take HttpSession type parameter in handler methods.
 * 
 * 
 */
public class Spring_Boot_MVC2 {

}
