package com.batman.notes;
/**
 * 
 * @author _karthick
 * 
 * Note:: In Bi-Directional Association instead of specifying foreign key column using 
 *                      @JoinColumn in both parent and child class, we can specify only at one side with the support of "mappedBy" param. 
 *         In OnetoMany Association we need to specify mappedby at Oneside(Parent class). 
 *         In ManytoMany Association we can specify mappedBy at any side(Parent class).
 * 
 * When using a @OneToMany mapping, we can use the mappedBy parameter to indicate that the given column is owned by another entity
 * 
 * 1. @JoinColumn(name="PERSON_ID",referenceColumnName = "pid")  
 *                 PERSON_ID 
 *                 ;;;; 
 *          
 * 2. @OnetoMany(targetEntity=PhoneNumber.class,cascade=CascadeType.all,mappedBy="person")  
 *                   person_pid 
 *                   ;;;;; 
 *        
 *                   
 *                   
 *                   
 *         @Entity 
 *          public class Employee { 
 *          @Id 
 *          private Long id;
 *          @OneToMany(fetch = FetchType.LAZY, mappedBy = "employee")
 *          private List<Email> emails;
 *          } 
 *          
 *          @Entity 
 *          public class Email { 
 *          
 *          @ManyToOne(fetch = FetchType.LAZY) 
 *          @JoinColumn(name = "employee_id")
 *          private Employee employee;
 *          
 *          }          
 *                   
 *                   
 *                   
 *     In a One-to-Many/Many-to-One relationship, 
 *            the owning side is usually defined on the many side of the relationship. It’s usually the side that owns the foreign key.              
 *                   
 *    The @JoinColumn annotation defines the actual physical mapping on the owning sides.
 *                   
 * To make this association bidirectional, all we’ll have to do is to define the referencing side. The inverse or the referencing side simply maps to the owning side. 
 *     We can easily use the mappedBy attribute of @OneToMany annotation to do so. 
 *     
 *     So, let’s define our Employee entity:          
 *                 the value of mappedBy is the name of the association-mapping attribute on the owning side.
 *    
 *     On the other hand, the referencing side is defined using the mappedBy attribute of the @OneToMany annotation.                
 *                    
 *                    
 *   Note:: In Association Mapping the cascading type are related to non-select operation, 
 *              which indicates any non-select operation done on main object(Parent) will be cascaded/propogated to the associated child objects
 * 
 * 
 * In Association Mapping,
 *   the fetch types are related to select operation which indicates the associated child objects should be loaded along with the Parent objects or not. 
 *   
 *      FetchType.EAGER => child objects will loaded along with parent object 
 *      FetchType.LAZY => Parent objects will loaded normally,but associated child objects will be loaded lazily on demand basis. 
 *           => Default fetch type for OnetoMany,OnetoOne,ManytoMany Association :: LAZY 
 *           => Defalut fetch type for Many to One Association :: EAGER
 * 
 * Delete Operation in Association Mapping:
 * 
 *  Delete Parent object, so Deletion of Child object also should happen. 
 *  Delete child object, but parent object should not be deleted.
 *  
 *  
 *  Joins:
 *  
 *  => Joins are given to get data from two db table of association having some implicit condition 
 *  => We can also add new condition on top of implicit condition 
 *  => In SQL to work with joins the two db table need not be in relationship, whereas in HQL/JPQL the two dbtalbles needs to be in association to apply joins 
 *  => To work with HQL/JPQL we need to keep dbtables and their entity class in relationship using association mapping concepts. 
 *  
 *  Syntax:: 
 *    select <parent class propertiye>,<child class properties> from <parent class><alias name> <join type> <parent class HAS-A property><aliasname> <additional condition>
 * 
 * 
 * 
 * 
 */
public class Spring_Boot_DataJPA6_BidirectionalMapping {
}
