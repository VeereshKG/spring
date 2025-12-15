package com.xworkz.dependecnyapp.camera;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Data
@AllArgsConstructor
@Component
public class Camera {

    public Camera() {
        System.out.println("Camera default cons invoked");
    }

    @Value("10")
    private int cameraId;

    @Value("Canon")
    private String brand;

    @Autowired
    private Lens lens;
}
