

package edu.dpr.exams.mcq.exam.dao.impl.register;

import edu.dpr.exams.mcq.exam.dao.impl.register.UserDaoImpl;
import edu.dpr.exams.mcq.exam.dao.register.QuestionDao;
import edu.dpr.exams.mcq.exam.dto.register.QuestionDTO;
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
public class QuestionDaoImpl  implements QuestionDao{
       public boolean registerQuestion(QuestionDTO questionDTO){
              int  count = 0;
              Connection connection= DataBaseConnection.getDBStatements();
             
       String query="insert into questions (question_name,option_a,option_,option_c,option_d,correct_ans,remark,unit_id) values(?,?,?,?,?,?,?)";   
           try {
                connection.beginRequest();
           PreparedStatement prepareStatement =  connection.prepareStatement(query);
           prepareStatement.setInt(1, questionDTO.getquestionId());
             prepareStatement.setString(2, questionDTO.getQuestionName());
            prepareStatement.setString(3, questionDTO.getOptionA());
              prepareStatement.setString(4, questionDTO.getOptionB());
prepareStatement.setString(5, questionDTO.getOptionC());
prepareStatement.setString(6, questionDTO.getOptionD());
prepareStatement.setInt(7, questionDTO.getCorrectAns());
prepareStatement.setString(8, questionDTO.getRemark());
prepareStatement.setInt(9, questionDTO.getUnitId());


           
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
       
    
        public  List<QuestionDTO>getAllSubjectsByClassId(int id){
            List<QuestionDTO> listquestionnDTO=new ArrayList<>();
        Connection connection=DataBaseConnection.getDBStatements();
        String query ="select * from questions ";
        
        try{
            connection.beginRequest();
            PreparedStatement PreparedStatement=connection.prepareStatement(query);
            
            ResultSet rs=PreparedStatement.executeQuery(query);
          while(rs.next()){
             QuestionDTO questionDTO=new QuestionDTO(); 
             questionDTO.setquestionId(rs.getInt(1));
             questionDTO.setQuestionName(rs.getString(2));
             questionDTO.setOptionA(rs.getString(3));
             questionDTO.setOptionB(rs.getString(4));
             questionDTO.setOptionC(rs.getString(5));
questionDTO.setOptionD(rs.getString(6));
questionDTO.setCorrectAns(rs.getInt(7));
questionDTO.setRemark(rs.getString(8));
questionDTO.setUnitId(rs.getInt(9));


             listquestionnDTO.add(questionDTO);
             
          }
            
        }
        catch(Exception e){
            
            
        }
        return listquestionnDTO;
    }

}
        


