package com.xworkz.storedataapp.file;


import com.xworkz.storedataapp.config.ProjectConfiguration;
import com.xworkz.storedataapp.file.dto.FileDTO;
import com.xworkz.storedataapp.file.service.FileService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class FileRunner {
    public static void main(String[] args) {
        ApplicationContext applicationContext = new AnnotationConfigApplicationContext(ProjectConfiguration.class);

        FileDTO fileDTO = new FileDTO();

        fileDTO.setFileName("kiran");
        fileDTO.setFileSize("1mb");


        FileService fileService = applicationContext.getBean(FileService.class);

        fileService.validAndSave(fileDTO);
    }
}
