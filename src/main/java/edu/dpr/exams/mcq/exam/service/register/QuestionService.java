/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package edu.dpr.exams.mcq.exam.service.register;

import edu.dpr.exams.mcq.exam.dto.register.QuestionDTO;
import edu.dpr.exams.mcq.exam.service.impl.register.QuestionServiceImpl;
import java.util.List;

/**
 *
 * @author jct
 */
public interface QuestionService {
        public boolean registerQuestion(QuestionDTO questionDTO); 
             public  List<QuestionDTO>getAllSubjectsByClassId(int id);
      
}
