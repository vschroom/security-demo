package com.chvs.securitydemo.jwt.core;

import com.chvs.securitydemo.jwt.utils.JwtUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserDetailsService userDetailsService;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;

    public TokenResponse authenticate(AuthRequest authRequest) {
        var userDetails = userDetailsService.loadUserByUsername(authRequest.email());
        boolean matchesPass = bCryptPasswordEncoder.matches(authRequest.password(), userDetails.getPassword());
        if (!matchesPass) {
            throw new AccessDeniedException("Wrong password");
        }
        var token = JwtUtils.generateToken(userDetails.getUsername());

        return new TokenResponse(token);
    }
}
