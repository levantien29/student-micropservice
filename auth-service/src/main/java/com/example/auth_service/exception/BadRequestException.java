package com.example.auth_service.exception;

    import lombok.Getter;

    @Getter
    public class BadRequestException extends RuntimeException{
        private final String field;
        public BadRequestException(String message, String field){
            super(message);
            this.field = field;
        }
    }
