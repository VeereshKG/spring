package com.xworkz.storedataapp.file.service;


import com.xworkz.storedataapp.file.dto.FileDTO;

public interface FileService {
    boolean validAndSave(FileDTO fileDTO);
}
