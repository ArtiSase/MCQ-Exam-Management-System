/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.dpr.exams.mcq.exam.controller.register;

import edu.dpr.exams.mcq.exam.dto.register.TeacherDTO;
import edu.dpr.exams.mcq.exam.service.impl.register.TeacherServiceImpl;
import edu.dpr.exams.mcq.exam.service.register.TeacherService;
import java.util.List;

/**
 *
 * @author jct
 */
public class TeacherController {
    
    TeacherService teacherService = new TeacherServiceImpl();
    
    public boolean teacherRegister(TeacherDTO teacherDTO){
        
        boolean isTeacherRegister=false;
        
     isTeacherRegister =   teacherService.teacherRegister(teacherDTO);
        return isTeacherRegister;
    }
    public List<TeacherDTO> getAllTeacherByClgId(int id){
        List<TeacherDTO> listTeacherDTO = teacherService.getAllTeacherByClgId(id);
        return listTeacherDTO;
    }
}
