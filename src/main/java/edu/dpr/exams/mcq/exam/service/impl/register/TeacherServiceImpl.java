/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.dpr.exams.mcq.exam.service.impl.register;


import edu.dpr.exams.mcq.exam.dao.impl.register.StudentdaoImpl;
import edu.dpr.exams.mcq.exam.dao.impl.register.TeacherDaoImpl;
import edu.dpr.exams.mcq.exam.dao.register.Studentdao;
import edu.dpr.exams.mcq.exam.dao.register.TeacherDao;
import edu.dpr.exams.mcq.exam.dto.register.StudentDTO;
import edu.dpr.exams.mcq.exam.dto.register.TeacherDTO;
import edu.dpr.exams.mcq.exam.service.register.TeacherService;
import java.util.List;

/**
 *
 * @author jct
 */
public class TeacherServiceImpl implements TeacherService{
      TeacherDao teacherDao  = new  TeacherDaoImpl();

     public boolean teacherRegister(TeacherDTO teacherDTO){
   boolean isTeacherRegister = false;
       isTeacherRegister =   teacherDao.teacherRegister(teacherDTO);
        return isTeacherRegister;
    }
    public List<TeacherDTO> getAllTeacherByClgId(int id){
        List<TeacherDTO> listTeacherDTO = teacherDao.getAllTeacherByClgId(id);
        return listTeacherDTO;
    }
}
         
         

