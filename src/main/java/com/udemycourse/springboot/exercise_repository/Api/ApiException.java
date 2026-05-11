package com.udemycourse.springboot.exercise_repository.Api;

public class ApiException extends RuntimeException{
    public ApiException(String message){
        super(message);
    }
}
