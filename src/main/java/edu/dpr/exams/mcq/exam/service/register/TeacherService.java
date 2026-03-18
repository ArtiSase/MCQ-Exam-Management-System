/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package edu.dpr.exams.mcq.exam.service.register;

import edu.dpr.exams.mcq.exam.dto.register.TeacherDTO;
import java.util.List;

/**
 *
 * @author jct
 */
public interface TeacherService {
    
     public boolean teacherRegister(TeacherDTO teacherDTO);
     
     public List<TeacherDTO> getAllTeacherByClgId(int id);
    
}
