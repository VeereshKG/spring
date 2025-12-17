package com.xworkz.storedataapp.drivinglicence;


import com.xworkz.storedataapp.config.ProjectConfiguration;
import com.xworkz.storedataapp.drivinglicence.dto.DrivingLicenceDTO;
import com.xworkz.storedataapp.drivinglicence.service.DrivingLicenceService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class LicenceRunner {
    public static void main(String[] args) {
        ApplicationContext applicationContext = new AnnotationConfigApplicationContext(ProjectConfiguration.class);

        DrivingLicenceDTO dto = new DrivingLicenceDTO();

        dto.setName("hanumantha");
        dto.setAge(55);
        dto.setAddress("mysore");
        dto.setAadhar(789654789624L);
        dto.setMobile(7412589635L);




        DrivingLicenceService service = applicationContext.getBean(DrivingLicenceService.class);

        service.validate(dto);
    }
}
