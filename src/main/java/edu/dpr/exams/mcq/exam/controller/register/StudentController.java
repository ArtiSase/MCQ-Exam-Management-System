/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.dpr.exams.mcq.exam.controller.register;

import edu.dpr.exams.mcq.exam.dto.register.StudentDTO;
import edu.dpr.exams.mcq.exam.dto.register.SubjectDTO;
import edu.dpr.exams.mcq.exam.service.impl.register.StudentServiceImpl;
import edu.dpr.exams.mcq.exam.service.register.StudentService;
import java.util.List;

/**
 *
 * @author jct
 */
public class StudentController {
    StudentService studentService=new StudentServiceImpl();
    
    public boolean studentregister(StudentDTO studentDTO){
        
        boolean isStudentregister=false;
       isStudentregister =  studentService.studentregister(studentDTO);
        return isStudentregister;
    }
    public List<StudentDTO> getAllSubjectByClgId(int id){
        List<StudentDTO> liststudentDTO = studentService.getAllSubjectByClgId(id);
        return liststudentDTO;
    }
  
}
