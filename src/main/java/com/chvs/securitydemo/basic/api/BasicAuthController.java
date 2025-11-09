package com.chvs.securitydemo.basic.api;

import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RestController
@RequestMapping("basic")
public class BasicAuthController {

    @GetMapping("image")
    public ResponseEntity<InputStreamResource> basicAuth() throws IOException {
        var imageResource = new ClassPathResource("images/img.png");

        return ResponseEntity.ok()
                .contentType(MediaType.IMAGE_PNG)
                .body(new InputStreamResource(imageResource.getInputStream()));
    }
}
