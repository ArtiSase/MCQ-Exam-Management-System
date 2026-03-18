/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.dpr.exams.mcq.exam.controller.register;

import edu.dpr.exams.mcq.exam.dto.register.CollageDTO;
import edu.dpr.exams.mcq.exam.service.impl.register.CollageServiceImpl;
import edu.dpr.exams.mcq.exam.service.register.CollageService;
import java.util.List;

/**
 *
 * @author jct
 */
public class CollageController {
    
    CollageService collageService=new CollageServiceImpl(); 
    
    public boolean registerCollage(CollageDTO collageDTO ){
        boolean isclgRegister=false;
       isclgRegister = collageService.registerCollage(collageDTO);
        return isclgRegister;
    }
    public List<CollageDTO> getCollageInfo(){
        List<CollageDTO> listCollageDTO = collageService.getCollageInfo();
        return listCollageDTO;
    }
}
