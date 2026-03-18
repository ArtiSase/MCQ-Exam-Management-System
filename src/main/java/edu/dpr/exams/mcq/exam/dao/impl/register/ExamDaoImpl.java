package edu.dpr.exams.mcq.exam.dao.impl.register;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import edu.dpr.exams.mcq.exam.dao.impl.register.UserDaoImpl;
import edu.dpr.exams.mcq.exam.dao.register.ExamDao;
import edu.dpr.exams.mcq.exam.dto.register.ExamDTO;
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
public class ExamDaoImpl implements ExamDao{
    public boolean registerExam(ExamDTO examDTO){
              int  count = 0;
              Connection connection= DataBaseConnection.getDBStatements();
             
       String query="insert into exam_info (exam_name,exam_type,total_ques)values(?,?,?)";   
           try {
                connection.beginRequest();
           PreparedStatement prepareStatement =  connection.prepareStatement(query);
           
           prepareStatement.setString(1, examDTO.getExamName());
             prepareStatement.setString(2, examDTO.getExamtype());
            prepareStatement.setInt(3, examDTO.getTotalQues());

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
        

public  List<ExamDTO>getAllExamBySubjectId(int id){
 List<ExamDTO> listExamDTO=new ArrayList<>();
    return listExamDTO;
       


}
} 