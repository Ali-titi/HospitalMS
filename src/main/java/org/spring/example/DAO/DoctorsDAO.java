package org.spring.example.DAO;

import org.spring.example.Models.Doctors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

@Repository
public class DoctorsDAO {

    @Autowired
    private Connection connection;

public void createDoctors(Doctors doctors) throws SQLException {

    String sql="insert into doctors(id,firstName,lastName,specialty,phoneNumber,email,createdAt) values (?,?,?,?,?,?,?)";
    PreparedStatement preparedStatement= connection.prepareStatement(sql);

    preparedStatement.setInt(1, doctors.getId());
    preparedStatement.setString(2, doctors.getFirstName());
    preparedStatement.setString(3, doctors.getLastName());
    preparedStatement.setString(4, doctors.getSpecialty());
    preparedStatement.setString(5, doctors.getPhoneNumber());
    preparedStatement.setString(6, doctors.getEmail());

    preparedStatement.executeUpdate();







}
}
