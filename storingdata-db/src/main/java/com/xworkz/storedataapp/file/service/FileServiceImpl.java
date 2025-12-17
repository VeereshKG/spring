package com.xworkz.storedataapp.file.service;


import com.xworkz.storedataapp.file.dao.FileDAO;
import com.xworkz.storedataapp.file.dto.FileDTO;
import lombok.ToString;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
@ToString
public class FileServiceImpl implements FileService {
    @Autowired
    FileDAO fileDAO;
    @Override
    public boolean validAndSave(FileDTO fileDTO) {
        boolean saved= fileDAO.save(fileDTO);
        return saved;
    }
}
