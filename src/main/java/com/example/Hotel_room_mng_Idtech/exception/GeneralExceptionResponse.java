package com.example.Hotel_room_mng_Idtech.exception;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class GeneralExceptionResponse  {


    private String message;
    private String code;
}
