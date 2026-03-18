/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.dpr.exams.mcq.exam.service.impl.register;

import edu.dpr.exams.mcq.exam.dao.impl.register.UserDaoImpl;
import edu.dpr.exams.mcq.exam.dao.register.UserDao;
import edu.dpr.exams.mcq.exam.dto.register.UserDTO;
import edu.dpr.exams.mcq.exam.service.register.UserService;

/**
 *
 * @author jct
 */
public class UserServiceImpl implements UserService{
    UserDao userDao = new UserDaoImpl();
    
    public boolean registerUser(UserDTO userDTO){
        boolean isUserRegister=false;
        if(userDTO.getUserPassword().equals(userDTO.getComformPassword())){
                   isUserRegister= userDao.registerUser(userDTO);
 
        }
        else{
            System.out.println("Password and ConformPassword are not same");
        }
        return isUserRegister;
    }

     public boolean validateUser(UserDTO userDTO){
      UserDTO ud =  userDao.validateUser(userDTO);
         
      if(userDTO.getUserId().equals(ud.getUserId()) && userDTO.getUserPassword().equals(ud.getUserPassword())){
          return true;
      }else{
         return false;
     }
     }
}
