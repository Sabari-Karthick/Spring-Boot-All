package com.batman.notes;
/**
 * @author _karthick
 * 
 * @SpringBootApplication 
 *   ->@EnableAutoConfiguration(It enables AutoConfiguration) 
 *   ->@ComponentScan(Scan for the stereo type annotations in the given package and sub-package) 
 *   ->@Configuration(Marking the class as Configuration class) 
 *   ->SpringApplication.run() internally uses AnnotationConfigApplicationContext class to create an IOC container by taking java class as @Configuration class(in fact it takes current class nothing but ClientApp cum ConfigurationClass) 
 *   Note: By default all the components are of Singleton, we can explicitly make it as other scopes using the annotation called @Scope(value="")
 * 1. Spring
 *     -> It is a framework for JEE technologies/Application framework 
 *     -> The main feature is DependancyInjection and DependancyLookUp. 
 *     -> It supports XML driven configuration as a inputs to the IOC-Container.  
 *     -> Programmer creates IOC container explicitly.Allows to develop spring apps using  
 *             a. XML 
 *             b. XML + Annotation 
 *             c. Pure Java(No XML)  
 *     -> Doesn't give embeded server to use in webapplications. 
 *     -> Doesn't give embeded database/inMemory Database 
 *     -> It is light weight because no autoconfiguration. 
 *     -> No support for "Microservices architecture" based application development. 
 * 2. SpringBoot
 *     -> It provides abstraction for Spring framework and simplifies SpringApp development. 
 *     -> The main feature is AutoConfiguration(giving common things automatically) 
 *     -> Doesn't support XML driven configuration as a inputs to the IOC-Container. 
 *     -> Programmer doesn't create IOC container explicitly it gets created automatically using  SpringApplication.run().  
 *     -> Supports only one style of configuration that is AutoConfiguration where inputs are supplied through application.properties/.yml file. 
 *     -> It gives embeded server(tomcat server,jetty server) to use in web applications. 
 *     -> It gives embeded database/InMemory database called "H2". 
 *     -> It is heavy weight because of AutoConfiguration. 
 *     ->Support of Microservices architecture is extensively avilable.
 *
 *
 *
 */
public class Spring_Boot_Notes {

}
