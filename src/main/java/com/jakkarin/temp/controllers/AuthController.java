package com.jakkarin.temp.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.bind.annotation.GetMapping;

import com.jakkarin.temp.dtos.LoginRequestDto;
import com.jakkarin.temp.dtos.UserResponseDto;
import com.jakkarin.temp.utils.JwtUtil;
import com.jakkarin.temp.dtos.LoginResponseDto;
import com.jakkarin.temp.dtos.RegisterRequestDto;
import com.jakkarin.temp.models.UserModel;
import com.jakkarin.temp.repositories.UserRepository;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;

@RestController
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    AuthController(UserRepository userRepository, PasswordEncoder passwordEncoder,JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/register")
    public String register(@Valid @RequestBody RegisterRequestDto registerRequestDto) {
        UserModel user = new UserModel(registerRequestDto.getName(), registerRequestDto.getEmail()
        ,passwordEncoder.encode(registerRequestDto.getPassword()));
        userRepository.save(user);
        return "Register successful";
    }

    // @PostMapping("/register")
    // public String register(@Valid @RequestBody RegisterRequestDto registerRequestDto) {
    //     try {
    //         UserModel user = new UserModel(registerRequestDto.getName(), registerRequestDto
    //                 .getEmail(), passwordEncoder.encode(registerRequestDto.getPassword()));
    //         userRepository.save(user);
    //     }catch(Exception e){
    //         System.out.println(e.getClass());
    //         throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage());
    //     }
    //     return "Register successful";
    // }

    // @PostMapping("/register")
    // public String register(@Valid @RequestBody RegisterRequestDto registerRequestDto) {
    //     try {
    //         UserModel user = new UserModel(registerRequestDto.getName(), registerRequestDto
    //                 .getEmail(), passwordEncoder.encode(registerRequestDto.getPassword()));
    //         userRepository.save(user);
    //     }catch(DataIntegrityViolationException e){
    //         System.out.println(e.getClass());
    //         throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage());
    //     }
    //     return "Register successful";
    // }

    @PostMapping("/login")
    public LoginResponseDto login(@Valid @RequestBody LoginRequestDto loginRequestDto) {
        UserModel user = userRepository.findByEmail(loginRequestDto.getEmail())
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Invalid Email or Password(1)"));
        if(!passwordEncoder.matches(loginRequestDto.getPassword(),user.getPassword())){
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Invalid Email or Password(2)");
        }

        String token = jwtUtil.generateToken(user.getEmail());
        return new LoginResponseDto(token, user.getEmail(),user.getName(),"Login successful");
    }

    // GET profile
    // @GetMapping("/profile")
    // public UserResponseDto profile(HttpServletRequest request){
    //     String email = (String) request.getAttribute("email");
    //     return new UserResponseDto(1l,email);  
    // }

    @GetMapping("/profile")
    public UserResponseDto profile(HttpServletRequest request) {
        String email = (String) request.getAttribute("email");
        UserModel user = userRepository.findByEmail(email)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Invalid email"));
        return new UserResponseDto(user.getId(), user.getName(), user.getEmail());
    }


    // @GetMapping("/profile")
    // public UserResponseDto profile(@RequestHeader("Authorization") String token){
    //     String email = jwtUtil.getEmailFromToken(token);
    //     UserModel user = userRepository.findByEmail(email)
    //     .orElseThrow(() ->  new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Invlid token"));
    //     return new UserResponseDto(user.getId(),user.getName());  
    // }
    
}
