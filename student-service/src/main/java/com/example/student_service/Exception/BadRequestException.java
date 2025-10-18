package com.example.student_service.Exception;

    import lombok.Getter;

    @Getter
    public class BadRequestException extends RuntimeException{
        private final String field;
        public BadRequestException(String message, String field){
            super(message);
            this.field = field;
        }
    }
