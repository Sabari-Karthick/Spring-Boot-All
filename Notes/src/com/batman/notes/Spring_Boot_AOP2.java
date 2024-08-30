package com.batman.notes;

/**
 * @author _karthick
 * 
 * 
 *  1.Aspect  2.Advice 3.PointCut  4.JoinPoint 5.Target 6.Weaving 7.Proxy
 *  
 *  Annotations:
 *  
 *  1.@Aspect 
 *  2.@Before,@After,@Around,@AfterReturning,@AfterThrowing 
 *  3.@PointCut =>@PointCut("execution(""))
 * 
 * PointCut:
 *  
 *  It is an Expression which selects Buisness class methods which needs advices. 
 *  PointCut can never specify which Advice is going to be selected.
 * 
 * Pointcut Syntax:
 *  
 *  Specifier ReturnType package.ClassName.methodName(parameterType) 
 *  Note: Symbols allowed in PointCut Expression : .(dot),*(star)
 * 
 * 
 * Note:: * in the return type doesn't select a method with void return type.
 * 
 * 
 * Case2: If exception occurs in buisness method and if that exception information has to be known by Advices then we need to use
 *      @AfterThrowing(value = "p1()",throwing = "exception")
 *      
 *  Case3: If there is a return type in buisness method and if that returned value has to be known by Advices then we need to use
 *        @AfterReturning(value="p1()",returning = "obj")
 *        
 *  
 *  JoinPoint => Combination of Advice + PointCut 
 *  @Around => It would be used combination of @After and @Before 
 *  ProceedingJoinPoint => This interface help us to make a call to buisness method(need to be called using proceed())
 *        
 *       Example: execution(* com.example.service.*.*(..))
This matches the execution of any method in any class within the com.example.service package.
Usage: Typically used when you want to apply an aspect to specific methods, regardless of where they are located.


Example: within(com.example.service..*)
This matches all join points (all methods) within the com.example.service package and its sub-packages.
Usage: Typically used when you want to apply an aspect to all methods within specific classes or packages.
 * 
 *
execution - for matching method execution join points, this is the primary pointcut designator you will use when working with Spring AOP

within - limits matching to join points within certain types (simply the execution of a method declared within a matching type when using Spring AOP)

this - limits matching to join points (the execution of methods when using Spring AOP) where the bean reference (Spring AOP proxy) is an instance of the given type

target - limits matching to join points (the execution of methods when using Spring AOP) where the target object (application object being proxied) is an instance of the given type

args - limits matching to join points (the execution of methods when using Spring AOP) where the arguments are instances of the given types


 
 */


public class Spring_Boot_AOP2 {

}
