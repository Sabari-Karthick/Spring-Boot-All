package com.batman.notes;
/**
 * @author _karthick
 * 
 * => Runners java classes cum springbeans of Springboot app implementing  xxxRunner(I) directly or indirectly. 
 * => EveryRunner class contains run()dealing with one time execution logic and 
 *                these logics will execute where SpringApplication.run() is about to complete all its startup activities
 *                       [Right after Creating ApplicationContext object and Completing Pre-Instantiation and Injections].
 * => The run() of every Runner class will be executed automatically by IOC container only for one time as a part of Application startup process 
 *                                                                                           that takes place in SpringApplication.run() method.
 * 
 *
 *  Two types of Runners in SpringBoot:
 *     1. CommandLineRunner(I)[1.0V] 
 *     2. ApplicationRunner(I)[1.3V]
 *
 *
 *  What is the difference b/w CommandLineRunner and ApplicationRunner? 
 *      Both the runners are giving run() as the callback method(Becoz it will be called by underlying IOC container automatically) 
 *      Both the runners run() method get command line args(programs args) as the parameter values,but the way they get them is different.
 *
 *
 *  CommandLineRunner(I) 
 *       |=> public void run(String... args) 
 *  ApplicationRunner(I) 
 *       |=> public void run(ApplicationArguments args)
 *       
 *       
 *  What is the usage of Runners in SpringBoot Apps? 
 *  => Executing the dbscripts and keeping table with row ready 
 *  => Perform some testing activities related to AutoConfiguration and its injections. 
 *  => Logging activities related to AutoConfiguration and startup activities 
 *  => To send email or sms alter messages to admin when imp services started during the startup process of Spring Boot application,start of server, initialization of buisness methods,smsgateway,payement gateway
 *  => Though there are multiple modules in Project, if u want to activate only certain modules we can take the support of Runners 
 *  => To create dummy/admin email ids,dummy or admin accounts during the startup process automaticlly we take support of Runners.     
 *       
 *
 * Note: In realtime project the main class(Configuration class main class that contains @SpringBootApplication) main() method contains only SpringApplication.run() method call. 
 * The remaining logics like getting SpringBean class object IOC container, invoking b.method and etc ...
 * Now this logic can be done from run() of runner class through various injections.
 * 
 * 
 * Note:: We can have multiple runners in our project, if mulitple runners are available then based on Alphabetical order of class names the runners will run. 
 * If we want a particular runner to run then we need to use @Order. 
 *        Syntax :: @Order(any-no)
 *        
 *        
 *   The difference b/w the above 2 runners is they vary in the way the arguments are collected. 
 *        
 *     ApplicationArguments:
 *       1. Option Arguments(inputs) 
 *       --key = val 
 *     2. Non Option Arguments(commands) 
 *         start 
 *         close  
 *         data 
 *         execute
 *         dump
 *         stop   
 *         
 *   Difference b/w CLR and APR? 
 *   Ans. Working process same, only difference is in inputs. 
 *       CLR reads inputs from main() and stores as ArrayFormat(String[])  
 *       ALR reads inputs from main() and converts into Option(--key=value) and Non- Option(only value) args and given to AR. 
 *       Note: ApplicationRunner can be used to override the value which are coming from application.properties file aslo.      
 *        
 *
 */
public class Spring_Boot_Runners {

}
