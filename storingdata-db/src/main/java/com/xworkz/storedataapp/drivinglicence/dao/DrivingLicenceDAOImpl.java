package com.xworkz.storedataapp.drivinglicence.dao;

import com.xworkz.storedataapp.constant.DBConstant;
import com.xworkz.storedataapp.drivinglicence.dto.DrivingLicenceDTO;
import org.springframework.stereotype.Component;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

@Component
public class DrivingLicenceDAOImpl implements DrivingLicenceDAO {

    @Override
    public void save(DrivingLicenceDTO dto) {

        String insert = "INSERT INTO driving_licence (name, age, address, aadhar, mobile) VALUES (?,?,?,?,?)";
        try (Connection con = DriverManager.getConnection(DBConstant.URL.getPropertis(),
                DBConstant.USERNAME.getPropertis(),
                DBConstant.PASSWORD.getPropertis());
             PreparedStatement preparedStatement = con.prepareStatement(insert)) {

            preparedStatement.setString(1, dto.getName());
            preparedStatement.setInt(2, dto.getAge());
            preparedStatement.setString(3, dto.getAddress());
            preparedStatement.setLong(4, dto.getAadhar());
            preparedStatement.setLong(5, dto.getMobile());

            int rows = preparedStatement.executeUpdate();
            System.out.println("RowsAffected --> " + rows);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
