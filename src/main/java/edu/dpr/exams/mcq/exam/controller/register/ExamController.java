/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.dpr.exams.mcq.exam.controller.register;

import edu.dpr.exams.mcq.exam.dto.register.ExamDTO;
import edu.dpr.exams.mcq.exam.dto.register.QuestionDTO;
import edu.dpr.exams.mcq.exam.service.impl.register.ExamServiceImpl;
import edu.dpr.exams.mcq.exam.service.impl.register.QuestionServiceImpl;
import edu.dpr.exams.mcq.exam.service.register.ExamService;
import edu.dpr.exams.mcq.exam.service.register.QuestionService;
import java.util.List;

/**
 *
 * @author jct
 */
public class ExamController {
     ExamService examService= new ExamServiceImpl() ;
          public boolean registerExam(ExamDTO examDTO) {
                boolean isExamRegister=false;
       isExamRegister = examService.registerExam(examDTO);
        return isExamRegister;
       }
             public  List<ExamDTO>getAllExamBySubjectId(int id){
       List<ExamDTO> listExamDTO= examService.getAllExamBySubjectId(id);

       return  listExamDTO; 
   } 

    public List<ExamDTO> getAllExamBySubjectId() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

   
}
