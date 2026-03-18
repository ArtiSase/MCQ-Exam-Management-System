/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.dpr.exams.mcq.exam.service.impl.register;

import edu.dpr.exams.mcq.exam.dao.impl.register.UnitDaoImpl;
import edu.dpr.exams.mcq.exam.dao.register.UnitDao;
import edu.dpr.exams.mcq.exam.dto.register.UnitDTO;
import edu.dpr.exams.mcq.exam.service.register.UnitService;
import java.util.List;

/**
 *
 * @author jct
 */
public class UnitServiceImpl implements UnitService{
    
    UnitDao unitDao = new UnitDaoImpl();
    
    public boolean registerUnit(UnitDTO unitDTO){
      
    boolean isUnitRegister=unitDao.registerUnit(unitDTO);
        return isUnitRegister;
    }

    @Override
    public List<UnitDTO> getAllUnitsBySubjectId(int id) {
       return unitDao.getAllUnitsBySubjectId(id);
    }
    
}
