/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.dpr.exams.mcq.exam.dto.register;

/**
 *
 * @author jct
 */
public class ExamDTO {
    private Integer examId;
    private String examName;
    private String examtType;
    private Integer totalQues;
    
    public Integer getExamId(){
        return this.examId;
    }
    public void setExamId(Integer examId){
        this.examId=examId;
    }
    public String getExamName(){
        return this.examName;
    }
    public void setExamName(String examName){
        this.examName=examName;
    }
    public String getExamtype(){
        return this.examtType;
    }
    public void setExamttype(String examtType){
        this.examtType=examtType;
    }
    public Integer getTotalQues(){
        return this.totalQues;
    }
    public void setTotalQues(Integer totalQues){
        this.totalQues=totalQues;
    }
    
}
