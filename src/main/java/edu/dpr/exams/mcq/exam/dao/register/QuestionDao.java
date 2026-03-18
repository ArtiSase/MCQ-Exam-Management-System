/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package edu.dpr.exams.mcq.exam.dao.register;

import edu.dpr.exams.mcq.exam.dto.register.QuestionDTO;
import java.util.List;

/**
 *
 * @author jct
 */
public interface QuestionDao {
    public boolean registerQuestion(QuestionDTO questionDTO);
            public  List<QuestionDTO>getAllSubjectsByClassId(int id);

}
