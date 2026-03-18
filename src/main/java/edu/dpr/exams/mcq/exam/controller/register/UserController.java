/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.dpr.exams.mcq.exam.controller.register;

import edu.dpr.exams.mcq.exam.dto.register.UserDTO;
import edu.dpr.exams.mcq.exam.service.impl.register.UserServiceImpl;
import edu.dpr.exams.mcq.exam.service.register.UserService;

/**
 *
 * @author jct
 */
public class UserController {
    UserService userService=new UserServiceImpl();
    
    
    public boolean registerUser(UserDTO userDTO){
        boolean isUserRegister=false;
      userService.registerUser(userDTO);
        return isUserRegister;

}
    public boolean validateUser(UserDTO userDTO){
      boolean validUser=   userService.validateUser(userDTO);
     
     
        return validUser; 
    }
   
}
