package com.springboot.universalpetcare.email;

import lombok.Data;

@Data
public class EmailProperties {
    public static final String DEFAULT_HOST = "smtp.gmail.com";
    public static final int DEFAULT_PORT = 587;
    public static final String DEFAULT_SENDER = "test@gmail.com";
    public static final String DEFAULT_USERNAME = "test@gmail.com";
    public static final String DEFAULT_PASSWORD = "123456789";
    public static final boolean DEFAULT_AUTH = true;
    public static final boolean DEFAULT_STARTTLS = true;
}
