/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package edu.dpr.exams.mcq.exam.service.register;

import edu.dpr.exams.mcq.exam.dao.impl.register.UnitDaoImpl;
import edu.dpr.exams.mcq.exam.dao.register.UnitDao;
import edu.dpr.exams.mcq.exam.dto.register.UnitDTO;
import java.util.List;

/**
 *
 * @author jct
 */
public interface UnitService {
    
    public boolean registerUnit(UnitDTO unitDTO);

    public List<UnitDTO> getAllUnitsBySubjectId(int id);
   



    
    
}
