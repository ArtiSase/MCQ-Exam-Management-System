/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.dpr.exams.mcq.exam.dao.impl.register;

import edu.dpr.exams.mcq.exam.dao.register.UserDao;
import edu.dpr.exams.mcq.exam.dto.register.UserDTO;
import edu.dpr.exams.mcq.exam.util.register.DataBaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author jct
 */
public class UserDaoImpl implements UserDao {
    public boolean registerUser(UserDTO userDTO){
         int count =0;
       Connection connection = DataBaseConnection.getDBStatements();
      
       String query="insert into user_info values('"+ userDTO.getUserId()+"','"+userDTO.getUserPassword()+"','"+userDTO.getUserType()+"')";   
        try {
             connection.beginRequest();
            PreparedStatement prepareStatement = connection.prepareStatement(query);
           count =  prepareStatement.executeUpdate();
           System.out.print("val :: "+ count);
        } catch (SQLException ex) {
            Logger.getLogger(UserDaoImpl.class.getName()).log(Level.SEVERE, null, ex);
        }
        if(count > 0){
            return true;
        }else{
            return false;
        }

    }
    
    public UserDTO validateUser(UserDTO userDTO){
        UserDTO ud=new UserDTO();
         
     Connection connection = DataBaseConnection.getDBStatements();
       String query="select user_id,ueser_pwd,user_type from user_info where user_id = '"+ userDTO.getUserId()+"'";   
        try {
            connection.beginRequest();
            PreparedStatement prepareStatement = connection.prepareStatement(query);
            ResultSet rs = prepareStatement.executeQuery();
        rs.next();
           ud.setUserId(rs.getString(1));
           ud.setUserPassword(rs.getString(2));
           ud.setUserType(rs.getString(3));
            
        } catch (SQLException ex) {
            Logger.getLogger(UserDaoImpl.class.getName()).log(Level.SEVERE, null, ex);
        }
           return ud;

    }
    }

