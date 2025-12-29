package com.xworkz.jobapp.controller;


import com.xworkz.jobapp.dto.UserRegisterDTO;
import com.xworkz.jobapp.service.JobPortalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/")
public class JobPortalController {

    @Autowired
    private JobPortalService service;

    public JobPortalController() {
        System.out.println("JobPortalController object is created");
    }


    @PostMapping("saveForm")
    public String saveJobSeeker(UserRegisterDTO dto) {
        System.out.println(dto);
        boolean saved = service.validateAndSave(dto);
        System.out.println(saved);
        if (saved) {
            return "Success";
        } else {
            return "Error";
        }
    }

    @GetMapping("/search")
    public String searchByEmail(@RequestParam("email") String email, Model model) {
        System.out.println(email);
        UserRegisterDTO dto = service.findByEmail(email);
        System.out.println(dto);
        if (dto != null) {

            model.addAttribute("job", dto);
        } else {
            model.addAttribute("error", "User Not Found");
        }

        return "Search";
    }

    @GetMapping("/editProfile")
    public String editProfile(@RequestParam("email") String email, Model model) {

        UserRegisterDTO dto = service.findByEmail(email);

        model.addAttribute("job", dto);
        return "Update";
    }

    @PostMapping("/update")
    public String updateProfile(UserRegisterDTO dto, Model model) {

        boolean updated = service.updateByEmail(dto);

        if (updated) {
            return "Success";
        }
        return "Error";
    }

    @GetMapping("/deleteProfile")
    public String deleteProfile(@RequestParam("email") String email, Model model) {
        boolean deleted = service.deleteByEmail(email);

        if (deleted) {
            model.addAttribute("success", "User deleted successfully");
        } else {
            model.addAttribute("error", "User not found or deletion failed");
        }
        return "Search";
    }

}
