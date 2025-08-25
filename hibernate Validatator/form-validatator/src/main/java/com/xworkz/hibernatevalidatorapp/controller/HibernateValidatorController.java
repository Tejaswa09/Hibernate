package com.xworkz.hibernatevalidatorapp.controller;

import com.xworkz.hibernatevalidatorapp.dto.UserDto;
import org.springframework.stereotype.Component;

import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.validation.Valid;
import java.util.ArrayList;
import java.util.List;

@Component
@RequestMapping("/")
public class HibernateValidatorController {
    @GetMapping("register")
    public String save(@Valid UserDto dto , BindingResult bindingResult , Model model){
        if(bindingResult.hasErrors()){
            List<String> errors = new ArrayList<>();
            for (ObjectError error : bindingResult.getAllErrors()){
                System.out.println(error.getDefaultMessage());
                errors.add(error.getDefaultMessage());
            }

            model.addAttribute("errors",errors);

            return "errors.jsp";
        }
        return "response.jsp";
    }
}
