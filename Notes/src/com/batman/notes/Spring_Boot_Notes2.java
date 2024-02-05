package com.batman.notes;
/**
 * @author _karthick
 *  
 *  There are 2 different ways to perform injection to spring bean properties 
 *    a. @Value => It can be used to inject each value to spring bean properties 
 *    b. @ConfigurationProperties => It can be used to perform bulk injection.
 *
 *  What is the difference b/w @Value and @CofigurationProperties? 
 *   @Value: 
 *     -> It is given by Spring framework,so it can be used in Spring and SpringBoot applications. 
 *     -> Support single value injection to Spring bean property 
 *     -> It performs field level injection(setters not required)
 *     -> Common prefix of all keys are not required in application.properties/application.yml file 
 *     -> Keys in properties file and property names need not match. 
 *     -> If specified key is not present then it would result in "IllegalArgumentException". 
 *   @ConfigurationProperties 
 *      -> It is given by SpringBoot framework,so it can be used only SpringBoot  applications.
 *      -> Support bulk operation 
 *      -> It perform setter level injection internally, so setters are mandatory 
 *      -> Common prefix of all keys are required in application.properties/application.yml file. 
 *      -> keys in properties file and property names should match 
 *      -> If the matching key is not found then it would neglect the injection.
 *  Note: While working with @ConfigurationProperties, it is always suggested to add configuarationProcessor inside pom.xml file 
 *  <dependency> 
 *     <groupId>org.springframework.boot</groupId> 
 *     <artifactId>spring-boot-configuration-processor</artifactId> 
 *     <optional>true</optional> 
 *  </dependency> 
 *  Note: If we try to inject different values to spring bean property using both Field level(@value) and @ConfigurationProperties annotations, which one will be injection? 
 *   Answer:: Since @ConfigurationProperties uses setter injection,so the values injected at field level(@Value) will be overridden with  Setter level
 *
 *
 * Injecting values to different types like Arrays,List,Set,Map,HAS-A Property of SpringBean using Properties/.yml file
 *       -> The allowed special characters in properties file is ".","-","[]". 
 *       -> To work with Array,List,Set we need to use prefix.
 *                   <propertyName>[index]=value //index should be sequential 
 *       -> To work with Map<K,V> we need to use prefix.<propertyName>.<key>=<value>.
 *       
 *       
 *   YML/YAML Injection:
 *       -> It stands for Yet Another MarkUp Language. 
 *       -> The extension of the file is .yml or .yaml 
 *       -> The biggest limitation of properties file is :
 *                nodes/level will be repeated in mulitple keys,especially while working with common prefix concepts like 
 *                                               collection,HAS-A property to support bulk injection using @ConfigurationProperties. 
 *       -> SpringFramework doesnot support yml file/where as SpringBoot support yml injection 
 *       -> SpringBoot framework internally use snakeyml<ver>.jar for processing the yml file.
 *       
 * Rules while writing yml file:
 *       -> same nodes/level in the key should not be duplicated 
 *       -> replace "." of each node/level with ":" and write new node in next line with proper indentation(minimum single space is required) 
 *       -> replace "=" symbol with ":" before placing value having minimum single space. 
 *       -> To replace Array,List,Set elements use "-". 
 *       -> Take Map collection keys and HAS-A property subkeys as the new nodes/levels. 
 *       -> use #symbol for Commenting.
 *       
 *       
 *  What is the difference b/w properties file and .yml file?
 *  Property:
 *  -> no rules and guideliness to develop properties file,just Key=Value 
 *  -> it can be used only in java 
 *  -> No way related to json format 
 *  -> can be used in both Spring and SpringBoot project 
 *  -> nodes/level in the keys can be duplicated. 
 *  -> it is not a hierarchial data 
 *  -> Custom properties file can be injected to bean using @PropertySource 
 *  -> While working with profiles in springboot we can't place multiple profiles in single properties file.   
 *  -> Spring/SpringBoot directly loads and reads the content of properties file. 
 *  -> use properties file when no of keys are minimal and nodes/level in the key are not duplicated.  
 *  
 * YML file:
 *  -> specification/rule and guideliness given by www.yml.org 
 *  -> can be used in .java,.ruby,.python etc 
 *  -> Super set of JSON 
 *  -> Supported only by SpringBoot 
 *  -> nodes/level in the keys can't be duplicated. 
 *  -> Its a hierarchial data 
 *  -> Custom files will be configured using @PropertySource and specifying PropertySource class is required. 
 *  -> we can place multiple profiles in single yml file having seperation with "--". 
 *  -> every yml file will be converted to property files before loading. 
 *  -> use yml file when no of keys are more and nodes/level in the key are repeating. 
 *  
 *       
 *       
 */
public class Spring_Boot_Notes2 {

}
