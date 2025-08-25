package com.xworkz.hibernatevalidatorapp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDto {
    @NotNull(message = "Name should not be null")
    @NotBlank(message = "Name should not be Blank")
    @NotEmpty(message = "Name should not Empty")
    @Length(min = 2,max = 7)
   private String name;

    @Email
   private String email;



}

