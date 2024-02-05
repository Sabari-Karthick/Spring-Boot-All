package com.batman.notes;
/**
 * @author _karthick
 * 
 *   SpringData MongoDB:
 *       => Spring data provides unified model to work with both SQL and NoSQL DB s/ws. 
 *       => SQL DB s/w are oracle, postgresql,mysql and etc(DB tables based) 
 *       => NoSQL Dbs/w are MongoDB,Cassendra,Couchbase,neo4j etc...(key-value based,document based,graph based etc...) 
 *       => If data is having fixed format and schema then we need to go SQL DB/sw. 
 *       => If data is dynamically growing and no fixed format then go for NoSQL DB/sw.
 *      
 *   MongoDB:
 *     => It is document-based NOSQL DB s/w. 
 *     => It internally maintains the data in the form of JSON Documents  
 *            JSON :: Java Script Object Notation    
 *            
 *   SQL Terminologies:
 *     Physical db software(like oracle,mysql)
 *                              |---> Logical db (SID)
 *                                        |=> db tables(rows and columns) 
 *     => Db table maintains records in the form of rows and columns
 *     
 *   NoSQL Terminologies:
 *      Physical DB software(like MongoDB) 
 *                           |=> Logical DB1 
 *                                  |=> Collection1(document1,document2,....)[JSON]
 *                                  
 *                                             
 *  Difference b/w SQL and No SQL:
 *                           Table <======> Collection 
 *                           Record <======> Document                  
 *                                             
 *   To list all logical DBs    -> cmd> show db
 *   To create a new logical DB ->cmd> use fsDB <dbname>
 *   To Create a collection with one document ->cmd> db.customer.insertOne({cno:7,cname:"dhoni",cadd:"CSK",avg:53}) -> here customer is the collection
 *   To list out documents of the collection  ->cmd> > db.customer.find().pretty() -> to display in a pretty fashion
 *   To insert many documents at once into collection -> db.customer.insertMany([{cno:19,cname:"dravid",cadd:"RCB"}, {cno:45,cname:"rohith"}])   
 *   To find docs of a collection with condition     -> db.customer.find({cname:'lara'}).pretty()
 *   To find in multiple values                      ->db.customer.find({"cadd":{$in :["rcb","csk"]}}).pretty()
 *   To find with And condition                      ->test> db.customer.find({"cadd":"rcb","cno":"17"}).pretty()
 *   To find with Or ondtion                         -> db.customer.find({$or:[{cno:"17"},{cno:{$lt :10}}]}).pretty()
 *   To delete                                       -> db.customer.deleteOne({cno:45})
 *   Update                                          -> db.customer.updateOne({"cno":18},{$set:{"nickname":"king"}})
 *   
 *                               
 *     DOC LINK : https://www.mongodb.com/docs/manual/reference/delete-methods/                          
 *            
 * 
 * 
 *  Spring data provides 2 approaches to perform curd operation and other operations on  mongodb 
 *          a. Using MongoRepository(recomended) b. Using MongoTemplate
 *  
 *  Working with MongoRepository:
 *               Repository(I) 
 *                   |extends 
 *               CrudRepository(I) 
 *                   |extends 
 *               PagingAndSortingRepository(I) 
 *                   |extends 
 *               MongoRepository(I)        
 *          
 *  Finder Methods:
 *   public List<Customer> findByBillAmtBetween(float start,float end); 
 *   public List<Customer>  findByCaddrInAndMobileNoIsNotNull(String ...address);        
 *
 *
 */
public class Spring_Boot_MongoDB {

}
