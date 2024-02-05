package com.batman.notes;
/**
 * @author _karthick
 *  
 *     
 * Profiles in SpringBoot:
 *   -> Both Spring and SpringBoot supports profiles 
 *   -> In all approaches of Spring app development we can use profiles 
 *           a. xml driven 
 *           b. annotation driven 
 *           c. 100% code configuration 
 *           d. springboot =>Environment means the setup which is required for executing the app/project 
 *                                  it contains compiled code + server + dbs/w + jar files + properties/yml etc.... 
 *   -> From the development to production of the project we come across multiple environment where code needs to be executed for different purpose.
 *   This environment is called "Profile". 
 *        a. Dev environment/Dev profile 
 *        b. test environment/Test profile 
 *        c. uat environment/uat profile 
 *        d. prod environment/prod profile
 *        
 *   In our SpringApp/project 
 *       a. To make Sterotype annotation based spring class participating only on certain profiles activation we use  
 *               "@Profile" on top of Spring bean class like @Profile("dev") or  @Profile({"dev","test"}) 
 *          note: if no @Profile is specified the spring bean is available for all the profiles.
 *       b. To make @Bean method of @Configuration class returned a java class object which represents a sprint bean working on certain profiles 
 *                                         then @Profile annotation should be used on top of @Bean method
 *                                         
 *       => To keep application.properties/yml file into specific one profile, we create seperate properties file for that profile as shown below 
 *               syntax:: application-<profile>.properties/yml 
 *               application.properties 
 *               application-dev.properties/yml 
 *               application-uat.properties/yml 
 *               application-pro.properties/yml 
 *               application-dev.properties/yml
 *  How to activate the specific profile 
 *   a. In application.properites/yml 
 *          spring.profiles.active = dev  
 *   b. using -Dspring.profiles.active = dev(system property with value) 
 *  Note: if any give profile related properties file is not available then it will use application.properties file as fallbackproperties file.                                          
 *     
 *   
 *  Runners in springboot:
 *      -> Runners are java classes which would act like Spring bean of SpringBoot which are implementin XxxxRunners directly or indirectly. 
 *      -> Every runner class contains run() dealing with onetime executing logic and those logics will execute where SpringApplication.run() is about to complete 
 *                                  ->all its startup activities(right after creating a ApplicationContext object and completing preinstantiation and injections)
 *  
 *      ->The run() of every Runner class will be executed automatically by IOC container  only for one time as a part of ApplicationStartup process that takes place in SpringApplication.run() method. 
 *      ->There are 2 types of Runners in SpringBoot 
 *             a. CommandLineRunner(I) 
 *             b. ApplicationRunner(I)
 *             
 *       Note: Both the runner are giving run() as the callback method[becoz it get called by underlying IOC container automatically] 
 *       Both the runner run() method gets the command line arguments as the parameter values but the way they get them is different.           
 *           
 *           
 *       
 *       
 */
public class Spring_Boot_Notes4 {

}
