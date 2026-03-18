/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.dpr.exams.mcq.exam.service.impl.register;

import edu.dpr.exams.mcq.exam.dao.impl.register.ClassDaoImpl;
import edu.dpr.exams.mcq.exam.dao.register.ClassDao;
import edu.dpr.exams.mcq.exam.dto.register.ClassDTO;
import edu.dpr.exams.mcq.exam.dto.register.ClassDTO;
import edu.dpr.exams.mcq.exam.dto.register.CollageDTO;
import edu.dpr.exams.mcq.exam.service.register.ClassService;
import java.util.List;

/**
 *
 * @author jct
 */
public class ClassServiceImpl implements ClassService{
    
    ClassDao classDao=new ClassDaoImpl();
    
    public boolean registerClass(ClassDTO classDTO ){
         
    boolean isclassRegister  =  classDao.registerClass(classDTO);
        return isclassRegister;
    }
    
    public  List<ClassDTO>getAllSubjectsByCollageId( int clgId){
        
    
     
      List<ClassDTO> listCollageDTO=classDao.getAllSubjectsByCollageId(clgId);
      
      return listCollageDTO;
      
    }
}
