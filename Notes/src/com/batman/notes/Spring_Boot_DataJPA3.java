package com.batman.notes;
/**
 * 
 * @author _karthick
 * 
 * LOB  
 *     a.BLOB(Binary Large Object ===> audio file,video file, image file,pdf and etc) 
 *     b.CLOb(Character Large Object ===> Text file,Rich Text file,CSV file and etc) 
 *  
 *  To work with LOB's we need to map entity class to DBTable using annotations 
 *      BLOB => Take a byte[] property in Entity class and mark the annotation called @Lob 
 *      CLOB => Take a char[] property in Entity class and mark the annotation called @Lob 
 *      The boolean property data(true/false) of Entity class object will be stored in db table as bit column which holds the value 0 or 1,
 * 
 * 
 * Working with @Query methods:
 * 
 * The method parameter values will be bounded with named param values automatically if there names are matching, otherwise we need to use @Param explicitly.
 * 
 * 
 * 
 * 
 * 
 */
public class Spring_Boot_DataJPA3 {

}
