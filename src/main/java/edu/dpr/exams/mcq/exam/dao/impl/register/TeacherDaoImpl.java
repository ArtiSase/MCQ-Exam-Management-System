/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.dpr.exams.mcq.exam.dao.impl.register;

import edu.dpr.exams.mcq.exam.dao.register.TeacherDao;
import edu.dpr.exams.mcq.exam.dto.register.TeacherDTO;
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
public class TeacherDaoImpl implements TeacherDao{

    @Override
    public boolean teacherRegister(TeacherDTO teacherDTO) {
          int  count = 0;
              Connection connection= DataBaseConnection.getDBStatements();
             
       String query="insert into teacher_info (teacher_name,teacher_contact,clg_id) values(?,?,?)";   
           try {
                connection.beginRequest();
           PreparedStatement prepareStatement =  connection.prepareStatement(query);
           prepareStatement.setString(1, teacherDTO.getTeacherName());
            prepareStatement.setString(2, teacherDTO.getTeacherContact());
            prepareStatement.setInt(3, teacherDTO.getClgId());

           
           count= prepareStatement.executeUpdate();
           System.out.print("val by id :: "+ count);
        } catch (SQLException ex) {
            Logger.getLogger(TeacherDaoImpl.class.getName()).log(Level.SEVERE, null, ex);
        }
           if(count > 0){
               return true;
           }else{
               return false;
           }
    }

    @Override
    public List<TeacherDTO> getAllTeacherByClgId(int id) {
         List<TeacherDTO>  listTeacherDTO = new ArrayList<>();
              Connection connection= DataBaseConnection.getDBStatements();
             
       String query="select * from teacher_info where clg_id =?";
           try {
                connection.beginRequest();
           PreparedStatement prepareStatement =  connection.prepareStatement(query);
             prepareStatement.setInt(1, id);
                     
           ResultSet rs = prepareStatement.executeQuery();
           while(rs.next()){
               TeacherDTO teacherDTO = new TeacherDTO();
               teacherDTO.setTeacherName(rs.getString(1));
               teacherDTO.setTeacherContact(rs.getString(2));
               teacherDTO.setClgId(rs.getInt(3));
               
               listTeacherDTO.add(teacherDTO);
           }
          
        } catch (SQLException ex) {
            Logger.getLogger(UserDaoImpl.class.getName()).log(Level.SEVERE, null, ex);
        }
         return listTeacherDTO;
    }
    
}
