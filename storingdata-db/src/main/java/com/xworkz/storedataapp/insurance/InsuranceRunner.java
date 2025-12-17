package com.xworkz.storedataapp.insurance;

import com.xworkz.storedataapp.config.ProjectConfiguration;
import com.xworkz.storedataapp.insurance.dto.VehicleInsuranceDTO;
import com.xworkz.storedataapp.insurance.service.InsuranceService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class InsuranceRunner {

    public static void main(String[] args) {

        ApplicationContext applicationContext = new AnnotationConfigApplicationContext(ProjectConfiguration.class);

        VehicleInsuranceDTO dto = new VehicleInsuranceDTO();
        dto.setOwnerName("Giri");
        dto.setVehicleNumber("KA-01-AF-5544");
        dto.setVehicleType("auto");
        dto.setInsuranceType("damage");
        dto.setAmount(500.00);

        InsuranceService insuranceService =    applicationContext.getBean(InsuranceService.class);
        insuranceService.validate(dto);
    }
}
