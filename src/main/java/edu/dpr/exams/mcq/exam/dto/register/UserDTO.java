/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.dpr.exams.mcq.exam.dto.register;

/**
 *
 * @author jct
 */
public class UserDTO {
   private String userId;
   private String userPassword;
   private String comformPassword;
   private String userType;
   public String getUserId(){
      return this.userId;
   }
   public void setUserId(String userId){
            this.userId=userId;
   } 
   public String getUserPassword(){
      return this.userPassword;
   }
   public void setUserPassword(String userPassword){
       this.userPassword=userPassword;
   }
   public String getComformPassword(){
      return this.comformPassword;
   }
   public void setConformPassword(String comformPassword){
       this.comformPassword=comformPassword;
   }
   public String getUserType(){
      return this.userType;
   }
   public void setUserType(String userType){
       this.userType=userType;
   }
}
