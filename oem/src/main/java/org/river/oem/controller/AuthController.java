package org.river.oem.controller;

import org.river.oem.dto.LoginRequest;
import org.river.oem.dto.LoginResponse;
import org.river.oem.dto.RegisterRequest;
import org.river.oem.enums.ROLE;
import org.river.oem.entity.User;
import org.river.oem.repository.UserRepository;
import org.river.oem.service.UserService;
import org.river.oem.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private UserService userService;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest req) {
        return ResponseEntity.ok(userService.createUser(req));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest req) {

        User user = userRepository.findByName(req.loginId())
                .orElseGet(() ->
                        userRepository.findByPhoneNumber(req.loginId())
                                .orElseThrow(() ->
                                        new BadCredentialsException("Invalid credentials")));

        if (!passwordEncoder.matches(req.password(), user.getPasswordHash()))
            throw new BadCredentialsException("Invalid credentials");

        String token = jwtUtil.generateToken(user.getPhoneNumber(), user.getRole().name());
        LoginResponse loginResponse= userService.createLoginResponse(user,token);
        return ResponseEntity.ok(loginResponse);
    }

    @GetMapping("/users")
    public ResponseEntity<?> getUsers(){
        return ResponseEntity.ok(userService.findAllUsers());
    }

    @GetMapping("/executive-users")
    public ResponseEntity<?> getExecutiveUsers(Authentication authentication){
        return ResponseEntity.ok(userService.findExecutiveUsers(authentication.getName()));
    }

    @GetMapping("/roles")
    public ResponseEntity<?> getRoles(){
        return ResponseEntity.ok(Arrays.stream(ROLE.values()).filter(x->!x.name().equalsIgnoreCase(ROLE.ADMIN.toString())).collect(Collectors.toList()) );
    }

}