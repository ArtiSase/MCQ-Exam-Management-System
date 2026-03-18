/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.dpr.exams.mcq.exam.dao.impl.register;

import edu.dpr.exams.mcq.exam.dao.register.UnitDao;
import edu.dpr.exams.mcq.exam.dto.register.SubjectDTO;
import edu.dpr.exams.mcq.exam.dto.register.UnitDTO;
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
public class UnitDaoImpl implements UnitDao{
     public boolean registerUnit(UnitDTO unitDTO){
          int  count = 0;
              Connection connection= DataBaseConnection.getDBStatements();
             
       String query="insert into unit_details (unit_name,subject_id) values(?,?)";   
           try {
                connection.beginRequest();
           PreparedStatement prepareStatement =  connection.prepareStatement(query);
           prepareStatement.setString(1, unitDTO.getUnitName());
            prepareStatement.setInt(2, unitDTO.getSubjectId());

           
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

    @Override
    public List<UnitDTO> getAllUnitsBySubjectId(int id) {
         List<UnitDTO>  listUnitDTO = new ArrayList<>();
              Connection connection= DataBaseConnection.getDBStatements();
             
       String query="select * from unit_details where subject_id = ? ";   
           try {
                connection.beginRequest();
           PreparedStatement prepareStatement =  connection.prepareStatement(query);
             prepareStatement.setInt(1, id);
                     
           ResultSet rs = prepareStatement.executeQuery();
           while(rs.next()){
               UnitDTO unitDTO = new UnitDTO();
               unitDTO.setUnitId(rs.getInt(1));
               unitDTO.setUnitName(rs.getString(2));
               unitDTO.setSubjectId(rs.getInt(3));
               
               listUnitDTO.add(unitDTO);
           }
          
        } catch (SQLException ex) {
            Logger.getLogger(UserDaoImpl.class.getName()).log(Level.SEVERE, null, ex);
        }
         return listUnitDTO;
    }

   

   
}
