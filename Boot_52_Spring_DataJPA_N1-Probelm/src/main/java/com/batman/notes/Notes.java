package com.batman.notes;
/**
 * 
 * 
 * 
 * 
 *  The N+1 problem is the situation when, for a single request, for example, fetching Users, we make additional requests for each User to get their information. 
 *  Although this problem often is connected to lazy loading, it’s not always the case. 
 *  We can get this issue with any type of relationship. However, it usually arises from many-to-many or one-to-many relationships.
 * 
 * 
 * In most cases, eager loading can help us with the N+1 problem. However, the result depends on the relationships between our entities
 * 
 * 
 * 
 */
public class Notes {

}
