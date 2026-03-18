/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.dpr.exams.mcq.exam.dao.impl.register;

import edu.dpr.exams.mcq.exam.dao.impl.register.UserDaoImpl;
import edu.dpr.exams.mcq.exam.dao.register.SubjectDao;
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
public class SubjectDaoImpl implements SubjectDao
{

    
    public boolean registerSubject(SubjectDTO subjectDTO) {
        int  count = 0;
              Connection connection= DataBaseConnection.getDBStatements();
             
       String query="insert into subject_details (subject_name,class_id) values(?,?)";   
           try {
                connection.beginRequest();
           PreparedStatement prepareStatement =  connection.prepareStatement(query);
           prepareStatement.setString(1, subjectDTO.getSubjectName());
            prepareStatement.setInt(2, subjectDTO.getClassId());

           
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
      
        
    
    
 
      public  List<SubjectDTO> getAllSubjectsByClassId(int classId) {
          List<SubjectDTO>  listSubjectDTO = new ArrayList<>();
              Connection connection= DataBaseConnection.getDBStatements();
             
       String query="select * from subject_details where class_id = ? ";   
           try {
                connection.beginRequest();
           PreparedStatement prepareStatement =  connection.prepareStatement(query);
             prepareStatement.setInt(1, classId);
                     
           ResultSet rs = prepareStatement.executeQuery();
           while(rs.next()){
               SubjectDTO subjectDTO = new SubjectDTO();
               subjectDTO.setClassId(rs.getInt(3));
               subjectDTO.setSubjectId(rs.getInt(1));
               subjectDTO.setSubjectName(rs.getString(2));
               
               listSubjectDTO.add(subjectDTO);
           }
          
        } catch (SQLException ex) {
            Logger.getLogger(UserDaoImpl.class.getName()).log(Level.SEVERE, null, ex);
        }
         return listSubjectDTO;
          
    }
}


        


