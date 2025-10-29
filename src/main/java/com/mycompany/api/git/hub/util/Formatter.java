package com.mycompany.api.git.hub.util;

import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class Formatter {

   
    public static String formatDate(String isoDate) {
        try {
            ZonedDateTime zdt = ZonedDateTime.parse(isoDate);
            return zdt.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
        } catch (Exception e) {
            return isoDate; 
        }
    }
}
