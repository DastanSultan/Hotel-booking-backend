package com.example.Hotel.exception.dto;

import java.time.LocalDate;
import java.util.List;

public class ValidationError{
    private LocalDate localDate = LocalDate.now();
    private int status;
    private List<ErrorResponse> errorResponses;

    public ValidationError(int status, List<ErrorResponse> errorResponses){
        this.status = status;
        this.errorResponses = errorResponses;
    }

    public LocalDate getLocalDate( ){
        return localDate;
    }

    public int getStatus( ){
        return status;
    }

    public List<ErrorResponse> getErrorResponses( ){
        return errorResponses;
    }
}
