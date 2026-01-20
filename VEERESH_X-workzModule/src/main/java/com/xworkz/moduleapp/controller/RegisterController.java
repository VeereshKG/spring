package com.xworkz.moduleapp.controller;

import com.xworkz.moduleapp.dto.RegisterDTO;
import com.xworkz.moduleapp.exception.UserNotFounException;
import com.xworkz.moduleapp.service.RegisterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.validation.Valid;

@Controller
@RequestMapping("/")
public class RegisterController {

    @Autowired
    RegisterService registerService;

    @GetMapping("/index")
    public String home() {
        return "index";
    }

    @GetMapping("/signin")
    public String showSingninPage() {
        return "Signin";
    }

    @GetMapping("/signup")
    public String showSignupPage() {
        return "Signup";
    }

    @GetMapping("/otp-login")
    public String showOtpEmailPage() {
        return "email";
    }

    @PostMapping("/signup")
    public String signup(@Valid RegisterDTO dto, BindingResult br, Model model) {

        model.addAttribute("dto", dto);

        if (br.hasErrors()) {

            if (br.hasFieldErrors("name"))
                model.addAttribute("nameError", br.getFieldError("name").getDefaultMessage());

            if (br.hasFieldErrors("email"))
                model.addAttribute("emailError", br.getFieldError("email").getDefaultMessage());

            if (br.hasFieldErrors("phone"))
                model.addAttribute("phoneError", br.getFieldError("phone").getDefaultMessage());

            if (br.hasFieldErrors("age"))
                model.addAttribute("ageError", br.getFieldError("age").getDefaultMessage());

            if (br.hasFieldErrors("gender"))
                model.addAttribute("genderError", br.getFieldError("gender").getDefaultMessage());

            if (br.hasFieldErrors("address"))
                model.addAttribute("addressError", br.getFieldError("address").getDefaultMessage());

            if (br.hasFieldErrors("password"))
                model.addAttribute("passwordError", br.getFieldError("password").getDefaultMessage());

            if (br.hasFieldErrors("confirmPassword"))
                model.addAttribute("confirmPasswordError", br.getFieldError("confirmPassword").getDefaultMessage());

            return "Signup";
        }

        if (!dto.getPassword().equals(dto.getConfirmPassword())) {
            model.addAttribute("confirmPasswordError", "Passwords do not match");
            return "Signup";
        }

        boolean saved = registerService.save(dto);

        if (saved) {
            model.addAttribute("msg", "Account created successfully");
            model.addAttribute("dto", new RegisterDTO());
        } else {
            model.addAttribute("error", "User Details already exists");
        }

        return "Signup";
    }

    @PostMapping("/signin")
    public String signIn(String email,String password, Model model) {

        try {
            RegisterDTO dto = registerService.checkUser(email, password);

            if (dto != null) {
                registerService.setCountToZero(email);
                model.addAttribute("user", dto);
                return "Dashboard";
            }

        } catch (UserNotFounException e) {

            int count = registerService.getCount(email);
            model.addAttribute("userEmail", email);

            if (count >= 2) {
                model.addAttribute("disableLogin", true);
                model.addAttribute("showForgot", true);
                model.addAttribute("errorMsg",
                        "3 times wrong password entered for " + email + ". Account has been blocked.");
                return "Signin";
            } else {
                registerService.updateCount(email);
                model.addAttribute("errorMsg", e.getMessage());
            }
        }

        return "Signin";
    }

}
