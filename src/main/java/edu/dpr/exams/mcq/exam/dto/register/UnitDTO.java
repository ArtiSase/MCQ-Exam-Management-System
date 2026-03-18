/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.dpr.exams.mcq.exam.dto.register;

/**
 *
 * @author jct
 */
public class UnitDTO {
    private Integer unitId;
    private String unitName;
    private Integer subjectId;
    
    public Integer getUnitId()
    {
    return this.unitId;
    }
    public void setUnitId(Integer unitId){
        this.unitId=unitId;
    }
    public String getUnitName(){
        return this.unitName;
    }
    public void setUnitName(String unitName){
        this.unitName=unitName;
    }
    public Integer getSubjectId(){
        return this.subjectId;
    }
    public void setSubjectId(Integer subjectId){
        this.subjectId=subjectId;
    }
            
}
