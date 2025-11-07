package com.jakkarin.temp.dtos;

import jakarta.validation.constraints.NotBlank;

public class LoginRequestDto {
    @NotBlank(message = "Email is requiered")
    private String email; 

    @NotBlank(message = "Password is requiered")  
    private String password;  
    
    public LoginRequestDto(String email,String password){
        this.email = email;
        this.password = password;
    }

    public String getEmail(){
        return email;
    }

    public String getPassword(){
        return password;
    }

    public void setEmail(String email){
        this.email = email;
    }

    public void setPassword(){
        this.password = password;
    }
}
