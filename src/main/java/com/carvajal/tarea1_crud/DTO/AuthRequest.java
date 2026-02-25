package com.carvajal.tarea1_crud.DTO;

import lombok.Data;

@Data
public class AuthRequest {
    private String username;
    private String password;
}