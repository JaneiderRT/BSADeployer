package com.utils.date;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class DateManager {

    public static String getBackupDate() {
        LocalDate localDate = LocalDate.now();
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("ddMMyyyy");
        return localDate.format(dateTimeFormatter);
    }
}
