/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.dpr.exams.mcq.exam.util.register;

import java.sql.Connection;
import java.sql.DriverManager;

/**
 *
 * @author jct
 */
public class DataBaseConnection {
    
  public static Connection getDBStatements(){
      Connection connection = null;
      try{  
Class.forName("com.mysql.jdbc.Driver");  
 connection=DriverManager.getConnection(  
"jdbc:mysql://localhost:3306/exam","root","tiger");  
//here sonoo is database name, root is username and password  
 
}catch(Exception e){
    System.out.println(e);
}
    return connection;
}
  
}