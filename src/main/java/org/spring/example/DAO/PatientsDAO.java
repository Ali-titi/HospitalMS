package org.spring.example.DAO;

import org.spring.example.Models.Patients;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

@Repository
public class PatientsDAO {
    @Autowired
    Connection connection;

    public void createPatients(Patients patients) throws SQLException{
        String sql= "insert into patients(id,firstName,lastName,dateOfBirth,gender,phoneNumber,email,createdAt) values (?,?,?,?,?,?,?,?)";
        PreparedStatement preparedStatement = connection.prepareStatement(sql);
    }

}
