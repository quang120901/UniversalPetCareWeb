package com.springboot.universalpetcare.ultis;

import java.util.Calendar;
import java.util.Date;

public class SystemUtils {
    private static final int EXPIRATION_TIME = 10;
    
    public static Date getExpirationTime() {
        Calendar calendar = Calendar.getInstance();
        calendar.getTimeInMillis(new Date().getTime());
        calendar.add(Calendar.MINUTE, EXPIRATION_TIME);
        return new Date(calendar.getTime().getTime());
    }
}
