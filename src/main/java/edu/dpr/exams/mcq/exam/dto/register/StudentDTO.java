/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.dpr.exams.mcq.exam.dto.register;

/**
 *
 * @author jct
 */
public class StudentDTO {
    private Integer studentId;
    private String studentName;
    private String stuedentContact;
    private Integer classId;
    
    
    public Integer getStudentId(){
        return this.studentId;
    }
  
     public void setStudentId(Integer studentId){
         this.studentId =studentId;
    }
  
    public String getStudentName(){
        return this.studentName;
    }
    public void setStudentName(String studentName){
         this.studentName=studentName;
    }
    public String getStuedentContact(){
        return this.stuedentContact;
    }
    public void setStuedentContact(String stuedentContact){
        this.stuedentContact=stuedentContact;
    }
    public Integer getClassId(){
        return this.classId;
    }
    public void setClassId(Integer classId ){
        this.classId=classId;
    }
}
