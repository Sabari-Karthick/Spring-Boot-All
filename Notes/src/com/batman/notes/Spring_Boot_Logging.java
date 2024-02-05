package com.batman.notes;
/**
 * @author _karthick
 * 
 * SpringBoot using Log4j:
 *    Logger levels of SL4J are 
 *       -> debug<info<trace<warn<error= 
 *       -> By default SpringBoot uses SL4J with log4j to generate the log messages
 *   
 *   
 *   By default the level is from info if we need to change use:
 *                    logging.level.<class>=DEBUG
 *   
 *   Spring boot take care of the appender and layout part 
 *   
 *   to keep the log in file with some pattern : 
 *   logging.file.name=log.txt 
 *   logging.pattern.file=%c %r %t %p %m %d %n 
 *   logging.pattern.console=%30c %r [%t] %p %m %d %L %F %n
 * 
 * resources/log4j2-spring.xml ->by keeping the logger configuration in this xml spring boot is capable of picking from that 
 * tomcat uses pattern layout  and daily filerolling appender
 * 
 */
public class Spring_Boot_Logging {

}
