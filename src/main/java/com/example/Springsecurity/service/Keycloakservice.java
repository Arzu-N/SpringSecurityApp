//package com.example.Springsecurity.service;
//
//import org.keycloak.OAuth2Constants;
//import org.keycloak.admin.client.Keycloak;
//import org.keycloak.admin.client.KeycloakBuilder;
//import org.keycloak.representations.AccessTokenResponse;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Service;
//
//@Service
//public class Keycloakservice {
//    @Value("${keycloak.oauth-server-url}")
//    private String serverurl;
//    @Value("${keycloak.realm}")
//    private String realm;
//    @Value("${keycloak.resources}")
//    private String clientid;
//    @Value("${keycloak.credentials.secret}")
//    private String clientsecret;
//    public AccessTokenResponse gettoken(String username, String password){
//        Keycloak keycloak = KeycloakBuilder.builder()
//                .serverUrl(serverurl).realm(realm).grantType(OAuth2Constants.PASSWORD).clientId(clientid).clientSecret(clientsecret)
//                .username(username).password(password).build();
//       return  keycloak.tokenManager().getAccessToken();
//    }
//
//}