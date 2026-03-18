/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.dpr.exams.mcq.exam.dto.register;

/**
 *
 * @author jct
 */
public class SubjectDTO {
    private Integer subjectId;
    private String subjectName;
    private Integer classId;
    public Integer getSubjectId(){
        return this.subjectId;
    }
    public void setSubjectId(Integer subjectId){
        this.subjectId=subjectId;
    }
    public String getSubjectName(){
        return this.subjectName;
    }
    public void setSubjectName(String subjectName){
        this.subjectName=subjectName;
        
    }
    public Integer getClassId(){
        return this.classId;
    }
    public void setClassId(Integer classId){
        this.classId=classId;
    }
}
