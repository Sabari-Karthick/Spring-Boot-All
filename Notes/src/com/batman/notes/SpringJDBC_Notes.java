package com.batman.notes;


/**
 * @author _karthick
 * 
 * SpringJDBC(SpringDAO):
 *   -> It provides abstraction on plain jdbc technology and simplifies jdbc style persistence logic development by avoiding boiler plate code.
 *   
 * PlainJDBC:
 *    a. load the driver 
 *    b. establish the connection 
 *    c. create JDBC Statement object 
 *    d. send and exeucte query 
 *    e. gather results and process results  
 *    f. perform exception handling 
 *    g. perform transaction management 
 *    h. close jdbc objects 
 *  In the above steps d,e specifies application logic whereas remaining steps corresponds to boiler plate code.
 *  
 *  -> In case of SpringJDBC application the boiler plate is take care by SpringJDBC API's. 
 *     a. Inject JdbcTemplate class having DataSource object.  
 *     [Steps :: a,b,c,f,g,h] boiler plate code will  be taken care by JdbcTemplate  
 *     b. Send and execute the query 
 *     c. Gather results and process results [Application specific logic should be taken  care by programmers]
 *  
 *  SpringJDBC Advantages:
 *     1. Supports both positional(?) and named argument(:=name) 
 *     2. we can get "select query" results in different format directly with the support of  query()queryxXXX(),queryForList(),queryForMap(),queryForObject().... 
 *     3. customization of Result is bit easy because it uses "CallBackInterface". 
 *     4. Provides abstration on plain jdbc and avoids boiler plate code(common logic will be generated automatically) 
 *     5. Give detailed exception class hierarchy which is called "DataAccessException"class hierarchy  
 *              a. Exceptions are made as unchecked excpetion. 
 *              b. Excpetion handling is optional. 
 *              c. Supports exception propogation by default. 
 *              d. These are exceptions which are common for SpringORM,SpringDataJPA  modules also.   
 *              e. Spring JDBC internally uses Exception rethrowing concept to convert  all the checked exceptions to uncheckedExceptions. 
 *     6. Simplifies the call of StoredProcedure 
 *     7. Gives the great support to work with Generics and var-args 
 *     8. It can generate insert sql query dynamically based on the given dbtablename,colname,and colvalues.
 *     
 * Different approaches of developing persistence logic:
 *   a. using JdbcTemplate 
 *   b. using NamedParameterJdbcTemplate 
 *   c. Using SimpleJdbcInsert,SimpleJdbcCall 
 *   d. MappingSQLOperation as subclass
 *
 * JdbcTemplate with CallBackInterfaces:
 *  1.RowMapper<T> -->gives the resultset to map the columns to get the object -- We should do explicit mapping //
 *      ->But the advantage is the mapRow(ResultSet rs,int rowNum) of the interface gets called the no of record times with the help of the rowNum 
 *      ->No need to seperately add to the list just use query method and give the implementation mapping the rest will be taken care 
 *  2.ResultSetExtractor-->It has  extractData(ResultSet rs) -> which gives the resultset with this we need to process by the normal way
 *  3.RowCallBackHandler
 *  
 *  
 *  
 *  
 *  ------------------------------------------------------------------------------------------------------------------------------------------------------------------
 *  
 *  Note: 
 *      While performing retrieval operation, to convert the data from ResultSet Object to Buisness Object,SpringJDBC environment has provided a predefined interface in the form of "RowMapper".
 *  
 *  default implementation class is :: BeanPropertyRowMapper. 
 *  This class will take care of copying the record from ResultSet to BO. 
 *  Expectation : colnames in dbTable and BO properties/fieldname should be  same.
 *  
 *  
 *  -> A RowCallbackHandler object is typically stateful, it keeps the result state with in the object, to be available for later inspection.
 * ResultSetExtractor(I) 
 *    -> it is stateless in nature ->we cannot keep track of the record retrieving
 *    -> extractData(,) call back method,but executes only once.
 *    -> involves only one ResultSet 
 *    -> Good in performance 
 *    -> Support of Generics 
 *    -> Readymade implementation class is available. 
 * RowCallBackHandler(I) 
 *    -> it is stateful in nature 
 *    -> processRow(,) call back method,executes for multiple times. 
 *    -> Involves mulitple ResultSet(n+1) in the entire process 
 *    -> Bad in performance => No support of generics 
 *    -> No ready made implementation class.
 *    
 *    
 *  NamedParameterJDBCTemplate:
 *  
 *    It is similar to JdbcTemplate only,but it works with named parameter. 
 *    NamedParameterJdbcTemplate supports both positional(?) and named parameter(:) 
 *    eg: select empno,ename,job,sal from employee where empno>=? and empno<=? (positional parameter)
 *        select empno,ename,job,sal from employee where empno>=:no1 and empno<=:no2 (named parameter)
 *  
 *  Setting the value to NamedParameterJdbcTemplate:
 *     a. using Map<String,Object> obj 
 *     b. Using SQlParameterSource(I) implementation 
 *           a. MapSqlParameterSource(c) -> it uses addValue(,,) takes param name and value as the arguments. 
 *           b. BeanPropertySqlParameterSource(c) -> it allows to set javabean object values as the namedparameter values 
 *                                      condition: propertyname and parameter name should match.
 *                                      
 *                                      
 *  SimpleJdbcCall:
 *   -> It is a multithreaded,reusable object representing a call to stored procedure. 
 *   -> It provides meta data for processing to simplify the code needed to access basic storedprocedures. 
 *   -> All we need to do is provide the name of storedprocedure and map containing the parameters when you execute the call. 
 *   -> The names of supplied parameters will be matched with IN and OUT parameters declared when the stored procedure is created.
 *                                       
 *                                       
 *  
 *  SimpleJdbcCall jdbc = new SimpleJdbcCall(dataSource).withProcedureName("P_GET_PRODUCT_BY_NAME").returningResultSet("products", new  BeanPropertyRowMapper<ProductBO>(ProductBO.class)); Map<String, Object> out = jdbc.execute(Map.of("name1", name1, "name2", name2)); List<ProductBO> listProducts = (List<ProductBO>) out.get("products");
 *  
 *
 */
public class SpringJDBC_Notes {

}
