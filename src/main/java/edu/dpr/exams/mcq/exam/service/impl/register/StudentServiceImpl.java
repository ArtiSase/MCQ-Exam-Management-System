/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package edu.dpr.exams.mcq.exam.service.impl.register;

import edu.dpr.exams.mcq.exam.dao.impl.register.StudentdaoImpl;
import edu.dpr.exams.mcq.exam.dao.impl.register.SubjectDaoImpl;
import edu.dpr.exams.mcq.exam.dao.register.Studentdao;
import edu.dpr.exams.mcq.exam.dao.register.SubjectDao;
import edu.dpr.exams.mcq.exam.dto.register.StudentDTO;
import edu.dpr.exams.mcq.exam.dto.register.SubjectDTO;
import edu.dpr.exams.mcq.exam.service.register.StudentService;
import java.util.List;

/**
 *
 * @author jct
 */
public class StudentServiceImpl implements StudentService {
    
    Studentdao studentdao = new StudentdaoImpl();
     public boolean studentregister(StudentDTO studentDTO){
        
        boolean isStudentregister=false;
       isStudentregister = studentdao.studentregister(studentDTO);
        return isStudentregister;
    }
         public List<StudentDTO> getAllSubjectByClgId(int id){
List<StudentDTO> listStudentDTO = studentdao.getAllSubjectByClgId(id);
return listStudentDTO;
         }   
}
