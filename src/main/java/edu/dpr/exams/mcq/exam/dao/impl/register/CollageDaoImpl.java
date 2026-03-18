/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.dpr.exams.mcq.exam.dao.impl.register;

import edu.dpr.exams.mcq.exam.dao.register.CollageDao;
import edu.dpr.exams.mcq.exam.dto.register.CollageDTO;
import edu.dpr.exams.mcq.exam.util.register.DataBaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author jct
 */
public class CollageDaoImpl implements CollageDao{
         public boolean registerCollage(CollageDTO collageDTO ){
             int  count = 0;
              Connection connection= DataBaseConnection.getDBStatements();
             
       String query="insert into collage_info (clg_name,clg_address,clg_contact_num) values(?,?,?)";   
           try {
                connection.beginRequest();
           PreparedStatement prepareStatement =  connection.prepareStatement(query);
           prepareStatement.setString(1, collageDTO.getClgName());
             prepareStatement.setString(3, collageDTO.getClgContact());
            prepareStatement.setString(2, collageDTO.getClgAddress());
           
           count= prepareStatement.executeUpdate();
           System.out.print("val :: "+ count);
        } catch (SQLException ex) {
            Logger.getLogger(UserDaoImpl.class.getName()).log(Level.SEVERE, null, ex);
        }
       if(count > 0){
           return true;
       }else{
           return false;
       }     
         }

    public List<CollageDTO> getCollageInfo(){
        List<CollageDTO> listCollageDTO=new ArrayList<>();
        Connection connection=DataBaseConnection.getDBStatements();
        String query ="select * from collage_info ";
        
        try{
            connection.beginRequest();
            PreparedStatement PreparedStatement=connection.prepareStatement(query);
            
            ResultSet rs=PreparedStatement.executeQuery(query);
          while(rs.next()){
             CollageDTO collageDTO=new CollageDTO(); 
             collageDTO.setClgId(rs.getInt(1));
             collageDTO.setClgName(rs.getString(2));
             collageDTO.setClgAddress(rs.getString(3));
             collageDTO.setClgContact(rs.getString(4));
             listCollageDTO.add(collageDTO);
             
          }
            
        }
        catch(Exception e){
            
            
        }
        return listCollageDTO;
    }
}
