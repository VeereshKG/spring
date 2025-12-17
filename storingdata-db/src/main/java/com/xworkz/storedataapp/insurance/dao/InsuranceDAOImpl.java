package com.xworkz.storedataapp.insurance.dao;


import com.xworkz.storedataapp.constant.DBConstant;
import com.xworkz.storedataapp.insurance.dto.VehicleInsuranceDTO;
import org.springframework.stereotype.Component;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

@Component
public class InsuranceDAOImpl implements InsuranceDAO {



    @Override
    public void save(VehicleInsuranceDTO dto) {

        String insert = "INSERT INTO insurance (owner_name, vehicleNumber, vehicleType, insuranceType,  premium_Amount) VALUES (?,?,?,?,?)";
        try (Connection connection = DriverManager.getConnection(DBConstant.URL.getPropertis(),
                DBConstant.USERNAME.getPropertis(),
                DBConstant.PASSWORD.getPropertis());
             PreparedStatement preparedStatement = connection.prepareStatement(insert)) {
            preparedStatement.setString(1, dto.getOwnerName());
            preparedStatement.setString(2, dto.getVehicleNumber());
            preparedStatement.setString(3, dto.getVehicleType());
            preparedStatement.setString(4, dto.getInsuranceType());
            preparedStatement.setDouble(5, dto.getAmount());

            int rows = preparedStatement.executeUpdate();
            System.out.println(rows);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

}
