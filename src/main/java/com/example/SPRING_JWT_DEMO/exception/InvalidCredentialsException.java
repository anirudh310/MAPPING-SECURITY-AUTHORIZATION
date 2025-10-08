package com.example.SPRING_JWT_DEMO.exception;

public class InvalidCredentialsException extends RuntimeException{
public InvalidCredentialsException(String message)
{
    super(message);
}
}
