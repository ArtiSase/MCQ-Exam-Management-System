/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.dpr.exams.mcq.exam.dto.register;

/**
 *
 * @author jct
 */
public class CollageDTO {
    private Integer clgId;
    private String clgName;
    private String ClgAddress;
    private String clgContact;
    public Integer getClgId(){
        return this.clgId;
    }
    public void setClgId(Integer clgId)
    {
        this.clgId=clgId;
    }
    public  String getClgName(){
         return this.clgName;
    }
    public void setClgName(String clgName){
        this.clgName=clgName;
    }
    public String getClgAddress(){
        return this.ClgAddress;
    }
    public void setClgAddress(String clgAddress){
        this.ClgAddress=clgAddress;
    }
    public String getClgContact(){
        return this.clgContact;
    }
    public void setClgContact(String clgContact){
        this.clgContact=clgContact;
    }
    
}
