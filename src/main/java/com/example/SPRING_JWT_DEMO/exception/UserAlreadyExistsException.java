package com.example.SPRING_JWT_DEMO.exception;

public class UserAlreadyExistsException extends  RuntimeException{
public UserAlreadyExistsException(String message)
{
    super(message);
}
}
