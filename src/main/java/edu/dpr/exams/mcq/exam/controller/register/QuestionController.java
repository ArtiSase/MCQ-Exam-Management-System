/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.dpr.exams.mcq.exam.controller.register;

import edu.dpr.exams.mcq.exam.dto.register.QuestionDTO;
import edu.dpr.exams.mcq.exam.dto.register.SubjectDTO;
import edu.dpr.exams.mcq.exam.service.impl.register.QuestionServiceImpl;
import edu.dpr.exams.mcq.exam.service.impl.register.SubjectServiceImpl;
import edu.dpr.exams.mcq.exam.service.register.QuestionService;
import edu.dpr.exams.mcq.exam.service.register.SubjectService;
import java.util.List;

/**
 *
 * @author jct
 */
public class QuestionController {
    
     QuestionService questionService= new QuestionServiceImpl() ;
       
       
            
            public boolean registerQuestion(QuestionDTO questionDTO) {
                boolean isQuestionRegister=false;
       isQuestionRegister = questionService.registerQuestion(questionDTO);
        return isQuestionRegister;
       }
             public  List<QuestionDTO>getAllSubjectsByClassId(int id){
       List<QuestionDTO> listQuestionDTO= questionService.getAllSubjectsByClassId(id);

       return  listQuestionDTO; 
   } 
}
    

