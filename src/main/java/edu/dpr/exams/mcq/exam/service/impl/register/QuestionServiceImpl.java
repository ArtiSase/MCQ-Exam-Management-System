/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.dpr.exams.mcq.exam.service.impl.register;



import edu.dpr.exams.mcq.exam.dao.impl.register.QuestionDaoImpl;
import edu.dpr.exams.mcq.exam.dao.register.QuestionDao;
import edu.dpr.exams.mcq.exam.dto.register.QuestionDTO;
import edu.dpr.exams.mcq.exam.service.register.QuestionService;
import java.util.List;

/**
 *
 * @author jct
 */
public class QuestionServiceImpl implements QuestionService{
     QuestionDao questionDao= new QuestionDaoImpl() ;
          public boolean registerQuestion(QuestionDTO questionDTO) {
                boolean isQuestionRegister=false;
       isQuestionRegister = questionDao.registerQuestion(questionDTO);
        return isQuestionRegister;
       }
             public  List<QuestionDTO>getAllSubjectsByClassId(int id){
       List<QuestionDTO> listQuestionDTO= questionDao.getAllSubjectsByClassId(id);

       return  listQuestionDTO; 
   } 
}
    

