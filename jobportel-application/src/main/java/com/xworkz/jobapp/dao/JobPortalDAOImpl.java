package com.xworkz.jobapp.dao;

import com.xworkz.jobapp.constant.DBConstant;
import com.xworkz.jobapp.dto.UserRegisterDTO;
import lombok.SneakyThrows;
import org.springframework.stereotype.Component;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

@Component
public class JobPortalDAOImpl implements JobPortalDAO {


    @Override
    @SneakyThrows
    public boolean save(UserRegisterDTO dto) {


        Class.forName("com.mysql.cj.jdbc.Driver");

        String insertquery = "INSERT INTO job_seeker (first_name, last_name, email, phone_no, dob, gender, " +
                "qualification, specialization, college_name, year_of_passing, cgpa, " +
                "experience, skills, current_company, current_role, current_salary, technical_summary) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DriverManager.getConnection(DBConstant.URL.getPropertis(), DBConstant.USERNAME.getPropertis(), DBConstant.PASSWORD.getPropertis());
             PreparedStatement ps = con.prepareStatement(insertquery)) {

            ps.setString(1, dto.getFirstName());
            ps.setString(2, dto.getLastName());
            ps.setString(3, dto.getEmail());
            ps.setLong(4, dto.getPhoneNo());
            ps.setString(5, dto.getDob());
            ps.setString(6, dto.getGender());
            ps.setString(7, dto.getQualification());
            ps.setString(8, dto.getSpecialization());
            ps.setString(9, dto.getCollegeName());
            ps.setInt(10, dto.getYearOfPassing());
            ps.setString(11, dto.getCgpa());
            ps.setString(12, dto.getExperience());
            ps.setString(13, dto.getSkills());
            ps.setString(14, dto.getCurrentCompany());
            ps.setString(15, dto.getCurrentRole());
            ps.setString(16, dto.getCurrentSalary());
            ps.setString(17, dto.getTechnicalSummary());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    @SneakyThrows
    public UserRegisterDTO findByEmail(String email) {

        Class.forName("com.mysql.cj.jdbc.Driver");

        String searchquery = "SELECT * FROM job_seeker WHERE email=?";

        try (Connection con = DriverManager.getConnection(DBConstant.URL.getPropertis(), DBConstant.USERNAME.getPropertis(), DBConstant.PASSWORD.getPropertis());
             PreparedStatement ps = con.prepareStatement(searchquery)) {

            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                String firstname = rs.getString("first_name");
                String lastName = rs.getString("last_name");
                String email1 = rs.getString("email");
                long phone = rs.getLong("phone_no");
                String qualification = rs.getString("qualification");
                String experience = rs.getString("experience");
                String skills = rs.getString("skills");
                String company = rs.getString("current_company");
                String role = rs.getString("current_role");
                String salary = rs.getString("current_salary");


                UserRegisterDTO dto = new UserRegisterDTO(firstname, lastName, email1, phone, qualification, experience, skills, company, role, salary);
                return dto;
            }
        }
        return null;
    }

    @Override
    @SneakyThrows
    public boolean updateByEmail(UserRegisterDTO dto) {

        Class.forName("com.mysql.cj.jdbc.Driver");

        String updateQuery = "UPDATE job_seeker SET first_name=?, last_name=?, phone_no=?, " +
                "qualification=?, experience=?, skills=?, current_company=?, current_role=?, current_salary=? " +
                "WHERE email=?";

        try (Connection con = DriverManager.getConnection(DBConstant.URL.getPropertis(), DBConstant.USERNAME.getPropertis(), DBConstant.PASSWORD.getPropertis());
             PreparedStatement ps = con.prepareStatement(updateQuery)) {

            ps.setString(1, dto.getFirstName());
            ps.setString(2, dto.getLastName());
            ps.setLong(3, dto.getPhoneNo());
            ps.setString(4, dto.getQualification());
            ps.setString(5, dto.getExperience());
            ps.setString(6, dto.getSkills());
            ps.setString(7, dto.getCurrentCompany());
            ps.setString(8, dto.getCurrentRole());
            ps.setString(9, dto.getCurrentSalary());
            ps.setString(10, dto.getEmail());

            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    @SneakyThrows
    public boolean deleteByEmail(String email) {
        String sql = "DELETE FROM job_seeker WHERE email=?";
        try (Connection con = DriverManager.getConnection(DBConstant.URL.getPropertis(),
                DBConstant.USERNAME.getPropertis(), DBConstant.PASSWORD.getPropertis());
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, email);
            int rows = ps.executeUpdate();
            return rows > 0;
        }
    }
}

