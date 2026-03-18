/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.dpr.exams.mcq.exam.dao.impl.register;

import edu.dpr.exams.mcq.exam.dao.register.ClassDao;
import edu.dpr.exams.mcq.exam.dto.register.ClassDTO;
import edu.dpr.exams.mcq.exam.dto.register.CollageDTO;
import edu.dpr.exams.mcq.exam.util.register.DataBaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.sql.ResultSet;

/**
 *
 * @author jct
 */
public class ClassDaoImpl implements ClassDao{
    public boolean registerClass(ClassDTO classDTO ){
             int  count = 0;
              Connection connection= DataBaseConnection.getDBStatements();
             
       String query="insert into classes_info (class_name,clg_id) values(?,?)";   
           try {
                connection.beginRequest();
           PreparedStatement prepareStatement =  connection.prepareStatement(query);
           ;
             prepareStatement.setString(1, classDTO.getClassName());
            prepareStatement.setInt(2, classDTO.getClgId());
           
           count= prepareStatement.executeUpdate();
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
    public  List<ClassDTO>getAllSubjectsByCollageId(int clgId){
        int  count = 0;
        List<ClassDTO> listClassDTO = new ArrayList<>();
              Connection connection= DataBaseConnection.getDBStatements();
             
       String query="select * from classes_info where clg_id=?";   
           try {
                connection.beginRequest();
           PreparedStatement prepareStatement =  connection.prepareStatement(query);
           
            
            prepareStatement.setInt(1, clgId);
           
           ResultSet rs = prepareStatement.executeQuery();
           
           while(rs.next()){
              ClassDTO classDTO = new ClassDTO();
              classDTO.setClassId(rs.getInt(1));
              classDTO.setClassName(rs.getString(2));
              classDTO.setClgId(rs.getInt(3));
              
             listClassDTO.add(classDTO);
           }
           
           System.out.print("val :: "+ count);
        } catch (SQLException ex) {
            Logger.getLogger(UserDaoImpl.class.getName()).log(Level.SEVERE, null, ex);
        }
           return listClassDTO;
       
    }

        
}
