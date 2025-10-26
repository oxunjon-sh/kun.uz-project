package org.example.kunuz.region.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.kunuz.region.dto.RegistrationDTO;
import org.example.kunuz.region.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private  final AuthService authService;


    @PostMapping("/registration")
    public ResponseEntity<String> registration(@Valid @RequestBody RegistrationDTO dto){
        return ResponseEntity.ok(authService.registration(dto));
    }
}
