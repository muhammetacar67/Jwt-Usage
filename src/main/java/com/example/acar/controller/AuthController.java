package com.example.acar.controller;

import com.example.acar.service.JwtService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final JwtService jwtService;

    public AuthController(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public String login(@RequestParam String username) {
        return jwtService.generateToken(username);
        // bu üretilen token client tarafaından saklanır
        // jwt stateless olduğu için client saklar ve  buradan gelen isteklerin içinde olur
        // backend sadece doğrular ve sonraki işlemler devam eder // her requestte token gönderilir
        // token süresi bitene kadar geçerlidir

    }

}
