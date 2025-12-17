package com.xworkz.storedataapp.file.dao;


import com.xworkz.storedataapp.constant.DBConstant;
import com.xworkz.storedataapp.file.dto.FileDTO;
import lombok.ToString;
import org.springframework.stereotype.Component;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;


@Component
@ToString
public class FileDAOImpl implements FileDAO {
    String insertsql =
            "INSERT INTO file_details(file_Name,file_Size) VALUES (?, ?)";

    @Override
    public boolean save(FileDTO fileDTO) {

        try (Connection connection = DriverManager.getConnection(
                DBConstant.URL.getPropertis(),
                DBConstant.USERNAME.getPropertis(),
                DBConstant.PASSWORD.getPropertis())) {

            PreparedStatement ps = connection.prepareStatement(insertsql);


            ps.setString(1, fileDTO.getFileName());
            ps.setString(2, fileDTO.getFileSize());

            int row = ps.executeUpdate();
            System.out.println("Rows updated: " + row);
            return row > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }

    }
}
