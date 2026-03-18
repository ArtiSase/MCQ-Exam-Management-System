/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.dpr.exams.mcq.exam.dto.register;

/**
 *
 * @author jct
 */
public class ExamPaperDTO {
    private Integer examId;
    private Integer questionId;
    private Integer studentId;
    private Integer studentAns;
    
    public Integer getExamId(){
        return this.examId;
    }
    public void setExamId(Integer examId ){
        this.examId = examId;
    }
    public Integer getQuestionId(){
        return this.questionId;
    }
    public void setQuestionId(Integer questionId){
        this.questionId = questionId;
    }
    public Integer getStudentId(){
        return this.studentId;
    }
    public void setStudentId(Integer studentId){
        this.studentId = studentId;
    }
    public Integer getStudentAns(){
        return this.studentAns;
    }
    public void setStudentAns(Integer studentAns ){
        this.studentAns = studentAns;
    }
}
