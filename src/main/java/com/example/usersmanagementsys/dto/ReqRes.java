package com.example.usersmanagementsys.dto;

import com.example.usersmanagementsys.entity.OurUsers;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.util.List;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)//all null fields are HIDDEN from response.
@JsonIgnoreProperties(ignoreUnknown = true)// If extra fields come in the JSON request that are NOT in the DTO, IGNORE them.Do NOT throw an erro
public class ReqRes {  //We use DTO class to send and receive in APIs, not the entity. to avoid exposing the Entity directly

    private int statusCode;
    private String error;
    private String message;
    private String token;
    private String refreshToken;
    private String expirationTime;
    private String name;
    private String city;
    private String role;
    private String email;
    private String password;
    private OurUsers ourUsers;
    private List<OurUsers> ourUsersList;

}
