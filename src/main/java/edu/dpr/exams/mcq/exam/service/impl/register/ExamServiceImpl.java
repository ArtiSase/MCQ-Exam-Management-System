/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.dpr.exams.mcq.exam.service.impl.register;

import edu.dpr.exams.mcq.exam.dao.impl.register.ExamDaoImpl;
import edu.dpr.exams.mcq.exam.dao.register.ExamDao;
import edu.dpr.exams.mcq.exam.dto.register.ExamDTO;
import edu.dpr.exams.mcq.exam.dto.register.QuestionDTO;
import edu.dpr.exams.mcq.exam.service.register.ExamService;
import java.util.List;

/**
 *
 * @author jct
 */
public class ExamServiceImpl implements ExamService{
     ExamDao examDao= new ExamDaoImpl() ;
          public boolean registerExam(ExamDTO examDTO) {
                boolean isExamRegister=false;
       isExamRegister = examDao.registerExam(examDTO);
        return isExamRegister;
       }
             public  List<ExamDTO>getAllExamBySubjectId(int id){
       List<ExamDTO> listExamDTO= examDao.getAllExamBySubjectId(id);

       return  listExamDTO; 
   } 
    }
