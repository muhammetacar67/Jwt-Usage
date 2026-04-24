package com.example.acar.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/public")
    public String publicEndpoint() {
        return "Herkese açık";
    }

    @GetMapping("/user")
    public String userEndpoint() {
        return "USER erişti";
    }

    @GetMapping("/admin")
    public String adminEndpoint() {
        return "ADMIN erişti";
    }
    // bu istekleri postmanden atarken basic auth kullandığımız için
    // postmanden autheriztoin kısmında nbasic auth seçip kullanıcı adı: user, password :1234 veya kullancı adı : admin olacak şekilde deneyip at

}
