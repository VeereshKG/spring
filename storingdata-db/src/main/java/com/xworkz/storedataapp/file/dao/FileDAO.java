package com.xworkz.storedataapp.file.dao;


import com.xworkz.storedataapp.file.dto.FileDTO;

public interface FileDAO {
    boolean save(FileDTO fileDTO);
}
