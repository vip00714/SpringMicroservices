package com.project.userService.exceptions;

public class NoElementException extends RuntimeException{


    public NoElementException() {
        super("UserID not found");
    }

    public NoElementException(String message) {
        super(message);
    }

}
