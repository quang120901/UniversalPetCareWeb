package com.springboot.universalpetcare.respone;

import lombok.Data;

@Data
public class JwtResponse {
    private String message;
    private Object data;
}
