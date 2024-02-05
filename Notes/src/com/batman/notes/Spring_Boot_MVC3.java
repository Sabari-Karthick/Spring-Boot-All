package com.batman.notes;
/**
 * 
 * @author _karthick
 * 
 * 
 * The possible parameters for Handler method arguments are 
 *      a. javax.servlet.ServletRequest 
 *      b. javax.servlet.ServletResponse 
 *      c. @PathVariable 
 *      d. @RequestParam
 *      e. @RequestHeader
 *      f. @RequestAttribute
 *      g. @ModelAttribute
 *      h. Errors,BindingResult
 *      i. @SessionAttribute
 *  The possible return types of Handler methods  
 *     a. String 
 *     b. View 
 *     c. Model 
 *     d. @ModelAttribute 
 *     e. ModelAndView
 *     f. void 
 * DataBinding and DataRendering: 
 *    
 *       DataBinding :: The process of writing input values(form data/request parameter data) to java class object is called "DataBinding". 
 *       DataRendering :: The process of giving controller generated/gathered results/outputs after executing buisness logic to viewcomponents through SharedMemory (BindingAwareModelMap object) is called  "DataRendering". 
 * Note: DataBinding => Binding the data from view component to controller in the form of java class object called Model class object. 
 *       DataRendering=> Passing data/results/outputs from Controller to view Component as ModelAttributes through SharedMemory called BindingAwareModelMap object.  
 *  
 *  Passing different types of results/ouputs/data in DataRendering 
 *      a. Passing simplevalues 
 *      b. Passing array/collections
 *      c. Passing collection of Model/Buisness Object
 *      d. Passing single Object of Model/Buisness Object/Entity class.
 *  Note: Model(I) comes from SpringFramework, where as Model is Bo/Entity class.
 *  
 *  => It is the process of passing data from controller class handler methods to view components through DispatcherServlet using Sharedmemory called "BindingAwareModelMap".
 *  
 *  DataBinding:
 *    => It is the process of giving the view comps supplied input values to handler methods of controller class  
 *          View to controller data passing :: Data Binding 
 *          Controller to View data passing :: Data Rendering
 *          
 *          
 *  Binding can be done in 2 ways:
 *            a. Binding form data to handler method of controller class as the Model/Command class Object using "@ModelAttribute".
 *                  It is also called as "FormBinding/RequestWrapping".
 *            b. Binding hyperlink generated additional request param values to handler method of Handler class using "@RequestParam".
 *                  It is also called as "RequestParam Binding". 
 *            a. Binding form data to handler method of controller class as the Model object using "@ModelAttribute".
 *    
 *  Model class/JavaBean class:
 *     => The java bean class whose object holds form component values of form page is called "Model class". 
 *         For form binding/data binding we need to follow the operations 
 *     => Count form components in form page and take same no of properties in Model class 
 *     => Make sure that form component names and Model class attributes names should match.  
 *     => Add getter and setter methods for the Properties of the Model class => Take Handler method in Handler class having @ModelAttribute<model class type> parameter.
 *  
 * 
 *  Internal Operations of FormBinding:
 *    1. End user fills up the formpage and submit the request 
 *    2. Dispatcher servlet traps and take the request 
 *    3. Dispatcher Servlet gets handler method signature through "RequestMappingInfo"component. 
 *    4. Dispatcher Servlet noticies @ModelAttribute("emp") Employee emp type parameter and it understands to perform Databinding/FormBinding by taking Employee class as the Model class. 
 *    5. Creates a Model class Object having the name given in the @ModelAttribute("emp") as the object name  
 *            Employee emp = new Employee() 
 *    Note: If @ModelAttribute is taken without param then it takes the Model 
 *     class name like Employee and create the Object having class name as the object name with the first letter lowercase. 
 *         eg: Employee employee = new Employee(); 
 *    6. Reads the data using request.getParameter("") and it performs the necessary conversion according to the Model class properties using PropertyEditors 
 *    7. Writes the received and converted form data to Model class object using setter methods 
 *    8. Dispatcher servlet creates another necessary objects like BindingAwareModelMap Object and calls handler method having those objects and Model class object(emp). 
 *  Note: 
 *      Generally we take two handler methods in Controller class with respect to form page operation 
 *           a. First Handler method in GET Mode to Lanuch Form page. 
 *           b. Second Handler method in POST mode to process from page submission request.
 *       For both the handler methods we can take same request path with different request mode(recomended) 
 *    If the above request handler methods are having two different requests path then the request mode are your choice. Taking same request path for both handler methods[Form launching and submit request  processing form page] 
 *        => Taking action attribute in <form ..> becomes optional. 
 *        => When form page is launched we take initial data from Model class object properties and We can display in form page components as initial values.[It is possible if form page is designed using spring suplied jsp tags]
 *  
 *  What is the difference b/w HTML Tags vs SpringMVC jsp tags? 
 *  
 *  HTML tags
 *    a. Supports one way binding(Form -> Model) 
 *    b. Given by W3C 
 *    c. Defult request method type is "GET" 
 *    d. These tags are executed by HTML interpreter 
 *    e. Not recomended to use in SpringMVC 
 *  SpringMVC jsp tags
 *     a. Supports two way binding(Form-> Model,Model-> Form) 
 *     b. Given by Pivotal team 
 *     c. Default request method type is "POST" 
 *     d. JSP tags will be converted to HTML tags having the values collected from Model object as th initial values 
 *     e. Recomended to use in SpringMVC
 *  
 *   DataBinding using @RequestParam:
 *   
 *     => The request param in the query string either directly or by using hyperlink can be bound to handler method params of controller class by using the support of "@RequestParam" Annotation.
 *   
 * 
 */
public class Spring_Boot_MVC3 {

}
