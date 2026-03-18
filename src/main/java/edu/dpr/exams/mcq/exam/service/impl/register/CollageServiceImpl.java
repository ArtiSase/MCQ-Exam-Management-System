/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.dpr.exams.mcq.exam.service.impl.register;

import edu.dpr.exams.mcq.exam.dao.impl.register.CollageDaoImpl;
import edu.dpr.exams.mcq.exam.dao.register.CollageDao;
import edu.dpr.exams.mcq.exam.dto.register.CollageDTO;
import edu.dpr.exams.mcq.exam.service.register.CollageService;
import java.util.List;

/**
 *
 * @author jct
 */
public class CollageServiceImpl implements CollageService{
    
    CollageDao collageDao=new CollageDaoImpl();
     public boolean registerCollage(CollageDTO collageDTO ){
         
    boolean isclgRegister  =  collageDao.registerCollage(collageDTO);
        return isclgRegister ;
    }
    public List<CollageDTO> getCollageInfo( ){
        List<CollageDTO> listCollageDTO=collageDao.getCollageInfo();
         return listCollageDTO;
    }
     
     
}
