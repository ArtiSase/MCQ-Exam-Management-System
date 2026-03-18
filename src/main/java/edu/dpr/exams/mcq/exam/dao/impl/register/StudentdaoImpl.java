/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.dpr.exams.mcq.exam.dao.impl.register;

import edu.dpr.exams.mcq.exam.dao.register.Studentdao;
import edu.dpr.exams.mcq.exam.dto.register.StudentDTO;
import edu.dpr.exams.mcq.exam.dto.register.SubjectDTO;
import edu.dpr.exams.mcq.exam.util.register.DataBaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author jct
 */
public class StudentdaoImpl implements Studentdao {
     public boolean studentregister(StudentDTO studentDTO){
          int  count = 0;
              Connection connection= DataBaseConnection.getDBStatements();
             
       String query="insert into student_info (student_name,student_contact,class_id) values(?,?,?)";   
           try {
                connection.beginRequest();
           PreparedStatement prepareStatement =  connection.prepareStatement(query);
           prepareStatement.setString(1, studentDTO.getStudentName());
            prepareStatement.setString(2, studentDTO.getStuedentContact());
            prepareStatement.setInt(3, studentDTO.getClassId());

           
           count= prepareStatement.executeUpdate();
           System.out.print("val by id :: "+ count);
        } catch (SQLException ex) {
            Logger.getLogger(StudentdaoImpl.class.getName()).log(Level.SEVERE, null, ex);
        }
           if(count > 0){
               return true;
           }else{
               return false;
           }
     }
     
      

    
    public List<StudentDTO> getAllSubjectByClgId(int id) {
          List<StudentDTO>  listStudentDTO = new ArrayList<>();
              Connection connection= DataBaseConnection.getDBStatements();
             
       String query="select * from student_info where class_id =?";
           try {
                connection.beginRequest();
           PreparedStatement prepareStatement =  connection.prepareStatement(query);
             prepareStatement.setInt(1, id);
                     
           ResultSet rs = prepareStatement.executeQuery();
           while(rs.next()){
               StudentDTO studentDTO = new StudentDTO();
               studentDTO.setStudentName(rs.getString(1));
               studentDTO.setStuedentContact(rs.getString(2));
               studentDTO.setClassId(rs.getInt(3));
               
               listStudentDTO.add(studentDTO);
           }
          
        } catch (SQLException ex) {
            Logger.getLogger(UserDaoImpl.class.getName()).log(Level.SEVERE, null, ex);
        }
         return listStudentDTO;
          
    }
    }

    
    

