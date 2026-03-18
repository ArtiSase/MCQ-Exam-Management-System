/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.dpr.exams.mcq.exam.service.impl.register;

import edu.dpr.exams.mcq.exam.dao.impl.register.ClassDaoImpl;
import edu.dpr.exams.mcq.exam.dao.impl.register.SubjectDaoImpl;

import edu.dpr.exams.mcq.exam.dao.register.ClassDao;
import edu.dpr.exams.mcq.exam.dao.register.SubjectDao;
import edu.dpr.exams.mcq.exam.dto.register.SubjectDTO;
import edu.dpr.exams.mcq.exam.service.register.SubjectService;
import java.util.List;

/**
 *
 * @author jct
 */
public class SubjectServiceImpl implements SubjectService{
    SubjectDao subjectDao=new SubjectDaoImpl();
    
     public boolean registerSubject(SubjectDTO subjectDTO){
        boolean  isSubjectRegister =subjectDao .registerSubject(subjectDTO);
        return isSubjectRegister;
     }
         
       public List<SubjectDTO> getAllSubjectsByClassId(int classId){
           
          List<SubjectDTO> listSubjectDto = subjectDao.getAllSubjectsByClassId(classId);
          return listSubjectDto;
       }
     }

   
