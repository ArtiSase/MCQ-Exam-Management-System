/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.dpr.exams.mcq.exam.dto.register;

/**
 *
 * @author jct
 */
public class QuestionDTO {
   private Integer questionId;
   private String questionName;
   private String optionA;
   private String optionB;
   private String optionC;
   private String optionD;
   private Integer correctAns;
   private String remark;
   private Integer unitId;
   
   public Integer getquestionId()
   {
       return this.questionId; 
   }
   public void setquestionId(Integer questionId){
       this.questionId=questionId;
   }
   public String getQuestionName(){
       return this.questionName;
   }
   public void setQuestionName( String questionName){
       this.questionName=questionName;
   }
    public String getOptionA(){
       return this.optionA;
   }
   public void setOptionA( String optionA){
       this.optionA=optionA;
   } 
    public String getOptionB(){
       return this.optionA;
   }
   public void setOptionB( String optionB){
       this.optionB=optionB;
   } 
    public String getOptionC(){
       return this.optionC;
   }
   public void setOptionC( String optionC){
       this.optionC=optionC;
       
   } 
    public String getOptionD(){
       return this.optionD;
   }
   public void setOptionD( String optionD){
       this.optionD=optionD;
   }
    public Integer getCorrectAns(){
       return this.correctAns;
   }
   public void setCorrectAns( Integer correctAns){
       this.correctAns=correctAns;
   }
   
    public String getRemark(){
       return this.remark;
   }
   public void setRemark( String remark){
       this.remark=remark;
   }

     public Integer getUnitId(){
       return this.unitId;
   }
   public void setUnitId( Integer unitId){
       this.unitId=unitId;
   }
}
