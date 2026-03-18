/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.dpr.exams.mcq.exam.service.register;

import edu.dpr.exams.mcq.exam.dto.register.CollageDTO;
import java.util.List;

/**
 *
 * @author jct
 */
public interface CollageService {
    
     public boolean registerCollage(CollageDTO collageDTO );
     public List<CollageDTO> getCollageInfo( );
     
     
    
}
