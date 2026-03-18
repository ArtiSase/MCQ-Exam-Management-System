/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package edu.dpr.exams.mcq.exam.service.register;

import edu.dpr.exams.mcq.exam.dto.register.UserDTO;

/**
 *
 * @author jct
 */
public interface UserService {
    
    public boolean registerUser(UserDTO ud);
         public boolean validateUser(UserDTO ud);
    
    
}
