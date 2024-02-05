package com.batman.notes;
/**
 * @author _karthick
 *  
 *  @Named:: To configure java class as SpringBean and also to resolve ambiguity. 
 *  @Inject, @Resource :: They are alternative to @Autowired for Dependancy Injection. 
 *  @Resource can't be applied at constructor level  injection. 
 *  Note: Invasive(working to a company with bond) and Non-Invasive Programming(working to a company without bond) 
 *  SpringBean class with Spring supplied annotations like @Component,@Autowired,@Qualifier make spring bean class as "Invasive". 
 *  To make SpringBean class as non-invasive take the support of Java Config Annotation. 
 *  Note:As of now very limited java config are available,so it is practially impossible to develop entire spring or spring boot application using java config annotation. 
 *  so we prefer the following order 
 *       a. Java config annotation 
 *       b. Spring annotations 
 *       c. third party annotations 
 *       d. custom annotations
 *  
 *  => @Inject can be used at field level,construtor level,setter method level 
 *  => @Resource can be used at field level,setter method level. 
 *  => While working with @Inject we need to use another annotation called @Named to resolve the ambiguity problem. 
 *  => While working with @Resource only "name" param itself would resolve the problem.
 *  
 *  Note: 
 *      As of Springboot2.5+ version is using two Datasources as a part of AutoConfiguration if we add spring-boot-starter-jdbc 
 *          a. hikari cp(default)  
 *          b. Apache dbcp2 datasource(only when hikaricp jars are not there in the classpath) 
 *          c. tomcat-dbc(only when hikaricp jars are not there in the classpath) 
 *      Priority order for AutoConfiguration is 
 *           a. hikaricp(best choice) b. tomcat c. dbcp2
 *  
 *   When we need to use customized cp we need to explicitly create the datasource with @bean and need to put in a seperate class with @configuration and exclude datasourceac.class,jdbctemplate.class in @springbootApplication
 *   
 *     
 *           
 *           
 *       
 *       
 */
public class Spring_Boot_Notes3 {

}
