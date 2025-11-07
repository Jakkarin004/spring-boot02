package com.jakkarin.temp.dtos;

public class LoginResponseDto {
    private String token;
    private String name;
    private String email;
    private String message;
   

    public LoginResponseDto(String token,String name,String email,String message){
        this.token = token;
        this.name = name;
        this.email = email;
        this.message = message;
    }

    public String getToken(){
        return token;
    } 

    public String getName(){
        return name;
    }

    public String getEmail(){
        return email;
    }

    public String getMessage(){
        return message;
    }

    
}
