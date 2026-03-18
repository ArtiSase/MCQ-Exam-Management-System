/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package edu.dpr.exams.mcq.exam.service.register;

import edu.dpr.exams.mcq.exam.dto.register.ClassDTO;
import edu.dpr.exams.mcq.exam.dto.register.SubjectDTO;
import java.util.List;

/**
 *
 * @author jct
 */
public interface SubjectService {

   public boolean registerSubject(SubjectDTO subjectDTO );
                public  List<SubjectDTO>getAllSubjectsByClassId(int classId);

    
}
