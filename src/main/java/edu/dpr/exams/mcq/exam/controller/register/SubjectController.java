/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.dpr.exams.mcq.exam.controller.register;

import edu.dpr.exams.mcq.exam.dto.register.ClassDTO;
import edu.dpr.exams.mcq.exam.dto.register.SubjectDTO;
import edu.dpr.exams.mcq.exam.dto.register.UnitDTO;
import edu.dpr.exams.mcq.exam.service.impl.register.SubjectServiceImpl;
import edu.dpr.exams.mcq.exam.service.register.SubjectService;
import java.util.List;

/**
 *
 * @author jct
 */
public class SubjectController {
   SubjectService subjectService= new SubjectServiceImpl() ;
       
       
            
            public boolean registerSubject(SubjectDTO subjectDTO) {
                boolean isSubjectRegister=false;
       isSubjectRegister = subjectService.registerSubject(subjectDTO);
        return isSubjectRegister;
       }
             public  List<SubjectDTO>getAllSubjectsByClassId(int classId){
       List<SubjectDTO> listSubjectDTO= subjectService.getAllSubjectsByClassId(classId);

       return  listSubjectDTO; 
   } 
}
           
   
    
