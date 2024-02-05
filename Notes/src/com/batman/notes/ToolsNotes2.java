package com.batman.notes;


/**
 * @author _karthick
 * 
 * Maven features:
 * 1. properties  
 *    In pom.xml file we use properties feature to link to the version of Spring module version
 *    The main dependency's related dependency's should be of same version only.
 * 2.exclusion 
 *    In pom.xml file we can use exclusion to exclude particular dependant jar without excluding a main jar
 *
 *
 *  Creating a local repository in .m2 folder for oracle jar:
 *  
 *     -> mvn install:install-file -Dfile=C:\oraclexe\app\oracle\product\11.2.0\server\jdbc\lib\ojdbc6.jar -DgroupId=nitinineuron - DartifactId=nitinineuronoracleljar -Dversion=11.2 -Dpackaging=jar
 *     
 *  Maven Inheritance:
 *     Each project was identified by its GAV .
 *     We can extend a maven project by using <parent> Parent GAV</parent> in child thn maven take care of all jars'
 *     This is the base of spring boot where the spring starter is the parent which take care of all jars and their version when we jst mention the modules while creating.
 *  
 *  
 *  
 *  List out the dependency scope in Maven? 
 *  The various dependency scope used in Maven are: 
 *     Compile: It is the default scope, and it indicates what dependency is available in the classpath of the project 
 *     Provided: It indicates that the dependency is provided by JDK or web server or container at runtime 
 *     Runtime: This tells that the dependency is not needed for compilation but is required during execution 
 *     Test: It says dependency is available only for the test compilation and execution phases 
 *     System: it indicates you have to provide the system path 
 *     Import: This Indicates that the identified or specified POM should be replaced with  the dependencies in that POM’s section.
 *  
 *  
 *  mvn install -> this will convert our project and keep it as a jar in m2 repository
 *  tomcat7:run -> to use maven server
 *  
 *  
 *  
 *  Whatever project we created so far are single module projects. 
 *  The concept of Multi-Module Project is very simple.
 *  When various modules are part of a project and closely related to each other, then the project should be structured as a multi module project. 
 *  In a multi module project, Maven ensures that all sub modules are built in proper order before the main module build. 
 *  According to agile methodology, we take muitiple layers as multiple modules in a project. 
 *  All DAO classes together in one module, all service classes together in one module and all web components together in one module. 
 *  To develop such projects in maven, we can take maven multi-module project.
 *  
 *  
 *  Auto configuration So I will easily tell you spring boot internally uses maven inheritance and multi module project internally 
 *  through which you need not want to worry about dependencies and its version 
 *  You need not want to worry about what are the starter codes which you are doing from the scratch 
 *  when you customize it the container information through spring either XML or Annotation
 *  
 *  
 *  
 */
public class ToolsNotes2 {

}
