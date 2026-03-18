/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.dpr.exams.mcq.exam.controller.register;

import edu.dpr.exams.mcq.exam.dto.register.ClassDTO;
import edu.dpr.exams.mcq.exam.dto.register.SubjectDTO;
import edu.dpr.exams.mcq.exam.dto.register.UnitDTO;
import edu.dpr.exams.mcq.exam.service.impl.register.UnitServiceImpl;
import edu.dpr.exams.mcq.exam.service.register.UnitService;
import java.util.List;

/**
 *
 * @author jct
 */
public class UnitController {
    UnitService unitService=new UnitServiceImpl();
    
    public boolean registerUnit(UnitDTO unitDTO){
        boolean isUnitRegister=false;
        
        isUnitRegister=unitService.registerUnit(unitDTO);
        return isUnitRegister;
    }

    public List<UnitDTO> getAllUnitsBySubjectId(int id) {
        List<UnitDTO>  list = unitService.getAllUnitsBySubjectId(id);
        return list;
    }
   
    } 

