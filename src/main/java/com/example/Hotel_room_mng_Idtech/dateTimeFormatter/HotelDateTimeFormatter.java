package com.example.Hotel_room_mng_Idtech.dateTimeFormatter;

import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Component
public class HotelDateTimeFormatter {


    private  static DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("dd-MMM-yyyy / HH:mm");

    private static DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd-MMM-yyyy");


    public  String dateTimeToString(LocalDateTime localDateTime)
    {
        String date = localDateTime.format(dateTimeFormatter);

         return date;

    }


    public LocalDateTime stringToDateTime(String dateTimeS)
    {

        LocalDateTime dateTime = LocalDateTime.parse(dateTimeS,dateTimeFormatter);

        return dateTime;

    }

    public String dateToString(LocalDateTime localDateTime)
    {
        return localDateTime.format(dateFormatter);
    }


    public LocalDateTime stringToDate(String date)
    {
        return LocalDateTime.parse(date,dateFormatter);
    }


}
