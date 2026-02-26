//package com.example.Springsecurity.controller;
//
//import com.example.Springsecurity.service.Keycloakservice;
//import org.keycloak.representations.AccessTokenResponse;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.*;
//
//@RestController
//@RequestMapping("/auth")
//public class Authcontroller {
//    @Autowired
//    Keycloakservice keycloakservice;
//     @PostMapping("/token")
//     AccessTokenResponse gettoken(@RequestParam String username,@RequestParam String password){
//         return keycloakservice.gettoken(username,password);
//     }
//
//}
