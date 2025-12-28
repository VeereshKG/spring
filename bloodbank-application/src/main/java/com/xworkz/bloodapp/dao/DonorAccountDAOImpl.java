package com.xworkz.bloodapp.dao;

import com.xworkz.bloodapp.constant.DBConstant;
import com.xworkz.bloodapp.dto.DonorAccountDTO;
import lombok.SneakyThrows;
import org.springframework.stereotype.Component;

import java.sql.*;

@Component
public class DonorAccountDAOImpl implements DonorAccountDAO {


    @Override
    @SneakyThrows
    public boolean save(DonorAccountDTO dto) {

        Class.forName("com.mysql.cj.jdbc.Driver");

        String insertquery = "INSERT INTO donor_account (email, dob, donor_id, first_name, last_name, zip_code, user_name, password) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection connection = DriverManager.getConnection(DBConstant.URL.getPropertis(), DBConstant.USERNAME.getPropertis(), DBConstant.PASSWORD.getPropertis());
             PreparedStatement ps = connection.prepareStatement(insertquery)) {


            ps.setString(1, dto.getDonorEmail());
            ps.setString(2, dto.getDonorDob());
            ps.setString(3, dto.getDonorId());
            ps.setString(4, dto.getDonorFirstName());
            ps.setString(5, dto.getDonorLastName());
            ps.setInt(6, dto.getDonorZipCode());
            ps.setString(7, dto.getDonorUserName());
            ps.setString(8, dto.getDonorPassword());

            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    @SneakyThrows
    public DonorAccountDTO findByUserName(String userName) {

        Class.forName("com.mysql.cj.jdbc.Driver");

        String searchquery = "SELECT * FROM donor_account WHERE user_name = ?";

        try (Connection connection = DriverManager.getConnection(DBConstant.URL.getPropertis(), DBConstant.USERNAME.getPropertis(), DBConstant.PASSWORD.getPropertis());
             PreparedStatement ps = connection.prepareStatement(searchquery)) {

            ps.setString(1, userName);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                String email = rs.getString("email");
                String dob = rs.getString("dob");
                String donorId = rs.getString("donor_id");
                String firstName = rs.getString("first_name");
                String lastName = rs.getString("last_name");
                int zipCode = rs.getInt("zip_code");
                String userName1 = rs.getString("user_name");


                DonorAccountDTO dto = new DonorAccountDTO(email, dob, donorId, firstName, lastName, zipCode, userName1);

                return dto;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    @Override
    @SneakyThrows
    public boolean updateDonorDetails(DonorAccountDTO dto) {

        String updatequery = "UPDATE donor_account SET email=?, dob=?, donor_id=?, first_name=?, last_name=?, zip_code=? WHERE user_name=?";

        try (Connection connection = DriverManager.getConnection(DBConstant.URL.getPropertis(), DBConstant.USERNAME.getPropertis(), DBConstant.PASSWORD.getPropertis());
             PreparedStatement ps = connection.prepareStatement(updatequery)) {

            ps.setString(1, dto.getDonorEmail());
            ps.setString(2, dto.getDonorDob());
            ps.setString(3, dto.getDonorId());
            ps.setString(4, dto.getDonorFirstName());
            ps.setString(5, dto.getDonorLastName());
            ps.setInt(6, dto.getDonorZipCode());
            ps.setString(7, dto.getDonorUserName());

            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();

        }
        return false;
    }

    @Override
    public boolean deleteByUserName(String userName) {

        String deleteQuery = "DELETE FROM donor_account WHERE user_name = ?";

        try (Connection connection = DriverManager.getConnection(
                DBConstant.URL.getPropertis(),
                DBConstant.USERNAME.getPropertis(),
                DBConstant.PASSWORD.getPropertis());
             PreparedStatement ps = connection.prepareStatement(deleteQuery)) {

            ps.setString(1, userName);

            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}