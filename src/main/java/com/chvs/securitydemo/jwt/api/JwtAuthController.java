package com.chvs.securitydemo.jwt.api;

import com.chvs.securitydemo.jwt.core.AuthRequest;
import com.chvs.securitydemo.jwt.core.AuthService;
import com.chvs.securitydemo.jwt.core.TokenResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@RestController
@RequiredArgsConstructor
@RequestMapping("jwt")
public class JwtAuthController {

    private final AuthService authService;

    @GetMapping("image")
    public ResponseEntity<InputStreamResource> jwt() throws IOException {
        var imageResource = new ClassPathResource("images/img.png");

        return ResponseEntity.ok()
                .contentType(MediaType.IMAGE_PNG)
                .body(new InputStreamResource(imageResource.getInputStream()));
    }

    @PostMapping("sign-in")
    public TokenResponse auth(@RequestBody AuthRequest authRequest) {
        return authService.authenticate(authRequest);
    }
}
