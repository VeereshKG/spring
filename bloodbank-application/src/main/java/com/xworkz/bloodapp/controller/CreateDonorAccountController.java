package com.xworkz.bloodapp.controller;

import com.xworkz.bloodapp.dto.DonorAccountDTO;
import com.xworkz.bloodapp.service.DonorAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/")
public class CreateDonorAccountController {

    @Autowired
    private DonorAccountService service;

    public CreateDonorAccountController() {
        System.out.println("CreateDonorAccountController object is Created");
    }

    @PostMapping("createAccount")
    public String createDonorAccount(DonorAccountDTO dto) {
        System.out.println(dto);
        if (service.validateAndSave(dto)) {
            return "Response";
        } else return "Error";
    }

    @GetMapping("searchByUserName")
    public String searchByUserName(String userName, Model model) {

        DonorAccountDTO dto = service.findByUserName(userName);

        if (dto != null) {
            model.addAttribute("donor", dto);
        } else {
            model.addAttribute("error", "User Not Available");
        }

        return "SearchByUserName";
    }


    @GetMapping("edit")
    public String editDonor(String userName, Model model) {
        DonorAccountDTO dto = service.findByUserName(userName);
        model.addAttribute("donor", dto);
        return "UpdateDonorDetails";
    }

    @PostMapping("update")
    public String updateDonorDetails(DonorAccountDTO dto, Model model) {
        boolean updated = service.updateDonor(dto);
        if (updated) {
            return "Response";
        } else return "Error";
    }


    @GetMapping("/delete")
    public String deleteByUserName(@RequestParam String userName) {

        boolean deleted = service.deleteByUserName(userName);

        if (deleted) {
            return "Response";
        } else {
            return "Error";
        }
    }
}
