/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.dpr.exams.mcq.exam.dto.register;

/**
 *
 * @author jct
 */
public class TeacherDTO {
    private Integer teacherId;
    private String teacherName;
    private String teacherContact;
    private Integer clgId;
    
    public Integer getTeacherId(){
        return this.teacherId;
    }
    public void setTeacherId(Integer teacherId ){
        this.teacherId = teacherId;
    }
       
    public String getTeacherName(){
        return this.teacherName;
    }
    public void setTeacherName(String teacherName ){
        this.teacherName = teacherName;
    }
    public String getTeacherContact(){
            return this.teacherContact;
    }
    public void setTeacherContact(String teacherContact){
        this.teacherContact = teacherContact;
    }
    public Integer  getClgId(){
        return this.clgId;
    }
    public void setClgId(Integer clgId){
        this.clgId=clgId;
    }
    
}
