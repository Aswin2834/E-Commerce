package com.example.Auth_service.Service;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.Auth_service.DTO.LoginRequest;
import com.example.Auth_service.DTO.LoginResponse;
import com.example.Auth_service.DTO.RegisterRequest;
import com.example.Auth_service.Entity.User;
import com.example.Auth_service.Repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService 
{
	    private final UserRepository userRepository;
	    private final PasswordEncoder passwordEncoder;
	    private final AuthenticationManager authenticationManager;
	    private final JWTService jwtService;
	    public void register(RegisterRequest request) {

	        if (userRepository.existsByUsername(request.getUsername())) {
	            throw new RuntimeException("Username already exists");
	        }

	        User user = User.builder().username(request.getUsername())	                
	                .password(passwordEncoder.encode(request.getPassword()))
	                .role(request.getRole() == null ? "CUSTOMER" : request.getRole()).build();

	        userRepository.save(user);
	    }

	    public LoginResponse login(LoginRequest request) {

	        authenticationManager.authenticate(
	                new UsernamePasswordAuthenticationToken(
	                        request.getUsername(),
	                        request.getPassword()));
	                
	        User user = userRepository
	                .findByUsername(request.getUsername())
	                .orElseThrow(() ->
	                        new RuntimeException("User not found"));

	        String accessToken =
	                jwtService.generateToken(
	                        user.getUsername(),
	                        user.getRole());
	                
	        return LoginResponse.builder().accessToken(accessToken)
	        		.username(user.getUsername())
	                .role(user.getRole())
	                .build();
	          	                
	    }
}
