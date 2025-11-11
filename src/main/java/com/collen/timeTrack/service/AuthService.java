package com.collen.timeTrack.service;

import com.collen.timeTrack.Dao.UserRepo;
import com.collen.timeTrack.Exception.UserErrors;
import com.collen.timeTrack.configs.util.PasswordValidator;
import com.collen.timeTrack.dto.AuthRequest;
import com.collen.timeTrack.dto.AuthResponse;
import com.collen.timeTrack.dto.UserDto;
import com.collen.timeTrack.entities.Member;
import com.collen.timeTrack.entities.ROLE;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtTokenService jwtTokenService;
    @Autowired
    private @Lazy BCryptPasswordEncoder bCryptEncoder;
    @Autowired
    UserRepo userRepo;



    public AuthResponse authenticate(AuthRequest authRequest) {
        var token = new UsernamePasswordAuthenticationToken(authRequest.getUsername(), authRequest.getPassword());
        Authentication authentication = authenticationManager.authenticate(token);

        String jwtToken = jwtTokenService.generateToken(authentication);
        Long expiresAt = jwtTokenService.extractExpirationTime(jwtToken);

        return new AuthResponse(jwtToken, authentication.getName(), expiresAt);
    }
    public Object getLoggedInUserDetails() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && authentication.isAuthenticated()) {
            Object principal = authentication.getPrincipal();
            if (principal instanceof UserDetails) {
                return (UserDetails) principal; // Cast to UserDetails for custom user information
            } else {
                return principal; // Principal might be a String if no UserDetails is used
            }
        }
        return null;
    }

    public String createUser(UserDto member){
        var mem = new Member();
        var username = userRepo.findByUsername(member.getUsername().toLowerCase());
        if(username.isPresent())
           throw new  UserErrors("username taken");
        mem.setUsername(member.getUsername().toLowerCase());
        var email = userRepo.findByEmail(member.getEmail().toLowerCase());
        if(email.isPresent())
            throw new UserErrors("email already exist");

        mem.setEmail(member.getEmail().toLowerCase());


        if(member.getPassword() == null || member.getPassword().isEmpty())
            throw new UserErrors("Password must not be empty");

        var isPassValid = PasswordValidator.isValidPassword(member.getPassword());
        if(!isPassValid.isValid())
            throw new UserErrors(String.join(" ,", isPassValid.errors()));

        mem.setPassword(bCryptEncoder.encode(member.getPassword()));
        Set<ROLE> roles = new HashSet<>();
        roles.add(ROLE.APP);
        roles.add(ROLE.USER);
        mem.setRoles(roles);
        userRepo.save(mem);
        return "user created";


    }
}