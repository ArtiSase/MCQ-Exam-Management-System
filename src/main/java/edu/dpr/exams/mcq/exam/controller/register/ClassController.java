/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.dpr.exams.mcq.exam.controller.register;

import edu.dpr.exams.mcq.exam.dto.register.ClassDTO;
import edu.dpr.exams.mcq.exam.dto.register.ClassDTO;
import edu.dpr.exams.mcq.exam.service.impl.register.ClassServiceImpl;
import edu.dpr.exams.mcq.exam.service.register.ClassService;
import java.util.List;

/**
 *
 * @author jct
 */
public class ClassController {
    ClassService classService =new ClassServiceImpl();
    
   public boolean registerClass(ClassDTO classDTO ){
        boolean isclassRegister=false;
       isclassRegister = classService.registerClass(classDTO);
        return isclassRegister;
    }
   public  List<ClassDTO>getAllSubjectsByCollageId(int clgId){
       List<ClassDTO> listCollageDTO= classService.getAllSubjectsByCollageId(clgId);

       return listCollageDTO; 
   }
 
    
}
