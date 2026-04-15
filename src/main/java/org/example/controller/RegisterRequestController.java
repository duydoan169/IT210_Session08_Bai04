package org.example.controller;

import jakarta.validation.Valid;
import org.example.dto.RegisterRequestDto;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/register")
public class RegisterRequestController {
    @GetMapping
    public String home(Model model){
        model.addAttribute("registerRequestDto", new RegisterRequestDto());
        return "register-form";
    }
    @PostMapping
    public String processRegister(
            @Valid @ModelAttribute("registerRequestDto") RegisterRequestDto registerRequestDto,
            BindingResult bindingResult,
            Model model
    ) {

        if (bindingResult.hasErrors()) {

            return "register-form";
        }


        return "redirect:/login?success";
    }
}
