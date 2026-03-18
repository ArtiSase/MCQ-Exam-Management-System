/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.dpr.exams.mcq.exam.dto.register;

/**
 *
 * @author jct
 */
public class ClassDTO {
   private Integer classId;
   private String clasName;
   private Integer clgId;
   public Integer getClassId(){
       return this.classId;
   }
   public void setClassId(Integer  classId){
       this.classId=classId;
   }
   public String getClassName(){
       return this.clasName;
   }
   public void setClassName(String className){
        this.clasName=className;
   }
   public Integer getClgId(){
       return this.clgId;
   }
   public void setClgId(Integer clgId){
       this.clgId=clgId; 
   }

    public boolean isclassRegister(ClassDTO classDTO) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
