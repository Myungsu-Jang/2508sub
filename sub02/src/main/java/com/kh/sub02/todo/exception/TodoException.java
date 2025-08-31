package com.kh.sub02.todo.exception;

public class TodoException extends RuntimeException{

    public TodoException() {
    }

    public TodoException(String message) {
        super(message);
    }
}
