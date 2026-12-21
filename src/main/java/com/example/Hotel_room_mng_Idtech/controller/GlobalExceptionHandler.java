package com.example.Hotel_room_mng_Idtech.controller;

import com.example.Hotel_room_mng_Idtech.exception.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    /// //////////////////////////////////////////////////////////////////////////////////
    /// //////////////////EXCEPTION HANDLER AREA////////////////////////////////
    /// /////////////////////////////////////////////////////////////////////////////
    @ExceptionHandler(BookingCancelException.class)
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public GeneralExceptionResponse bookingCancellation(BookingCancelException ex)
    {

        return GeneralExceptionResponse.builder()
                .message(ex.getMessage())
                .code("BOOKING_CANCEL_EXCEPTION")
                .build();
    }


    @ExceptionHandler(BookingNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public GeneralExceptionResponse bookingNotFound(BookingNotFoundException ex)
    {

        return GeneralExceptionResponse.builder()
                .message(ex.getMessage())
                .code("BOOKING_NOT_FOUND EXCEPTION")
                .build();
    }

    @ExceptionHandler(RoomNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public GeneralExceptionResponse roomIdNotFound(RoomNotFoundException ex)
    {


        return GeneralExceptionResponse.builder()
                .message(ex.getMessage())
                .code("ROOM_ID_NOT_FOUND_EXCEPTION")
                .build();
    }


    @ExceptionHandler(RoomMaintenanceException.class)
    @ResponseStatus(HttpStatus.OK)
    public GeneralExceptionResponse maintenanceException(RoomMaintenanceException ex)
    {
        return GeneralExceptionResponse.builder()
                .message(ex.getMessage())
                .code("ROOM_MAINTENANCE_EXCEPTION")
                .build();
    }



    @ExceptionHandler(ItemReportNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public GeneralExceptionResponse itemReportNotFoundException( ItemReportNotFoundException ex)
    {
        return GeneralExceptionResponse.builder()
                .message(ex.getMessage())
                .code("REPORT_EXCEPTION")
                .build();
    }


    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.NOT_ACCEPTABLE)
    public GeneralExceptionResponse inputDateFormatException(MethodArgumentNotValidException ex)
    {
        return GeneralExceptionResponse.builder()
                        .message(ex.getMessage())
                        .code("JSON data format incorrect")
                        .build();
            }



/// /////////////SHOULD BE LAST IN THE CODE/////////////////////////
    @ExceptionHandler(RuntimeException.class)
    @ResponseStatus(HttpStatus.OK)
    public GeneralExceptionResponse unexpectedServerError( RuntimeException ex)
    {
        return GeneralExceptionResponse.builder()
                .message(ex.getMessage())
                .code("UNEXPECTED_SERVER_EXCEPTION")
                .build();
    }

}



