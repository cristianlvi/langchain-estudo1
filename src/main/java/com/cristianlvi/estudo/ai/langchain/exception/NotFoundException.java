package com.cristianlvi.estudo.ai.langchain.exception;

public class NotFoundException extends RuntimeException
{
    public NotFoundException(String message) {
        super(message);
    }
}
