/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package edu.dpr.exams.mcq.exam.service.register;

import edu.dpr.exams.mcq.exam.dto.register.ExamDTO;
import edu.dpr.exams.mcq.exam.dto.register.QuestionDTO;
import java.util.List;

/**
 *
 * @author jct
 */
public interface ExamService {
    public boolean registerExam(ExamDTO examDTO);
    public  List<ExamDTO>getAllExamBySubjectId(int id);
    
}
