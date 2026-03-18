/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package edu.dpr.exams.mcq.exam.dao.register;

import edu.dpr.exams.mcq.exam.dto.register.UnitDTO;
import java.util.List;

/**
 *
 * @author jct
 */
public interface UnitDao {
    public boolean registerUnit(UnitDTO unitDTO);

    public List<UnitDTO> getAllUnitsBySubjectId(int id);
   
    
}
