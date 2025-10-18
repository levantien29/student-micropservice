package com.example.student_service.Exception;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {
        // 400 validation
        @ExceptionHandler(MethodArgumentNotValidException.class)
        public ResponseEntity<ErrorResponse> handleValidation(MethodArgumentNotValidException ex,
                        HttpServletRequest request) {
                log.error("Validation error at [{}]: {}", request.getRequestURI(), ex.getMessage());
                Map<String, List<String>> fieldError = ex.getBindingResult().getFieldErrors()
                                .stream()
                                .collect(Collectors.groupingBy(
                                                err -> err.getField(),
                                                Collectors.mapping(err -> err.getDefaultMessage(),
                                                                Collectors.toList())));

                List<ErrorDetail> details = fieldError.entrySet().stream()
                                .map(entry -> ErrorDetail.builder()
                                                .field(entry.getKey())
                                                .message(entry.getValue())
                                                .code(ErrorCode.VALIDATION_ERROR.name())
                                                .build())
                                .collect(Collectors.toList());

                ErrorResponse response = ErrorResponse.builder()
                                .timestamp(Instant.now())
                                .status(HttpStatus.BAD_REQUEST.value())
                                .code(ErrorCode.VALIDATION_ERROR.name())
                                .path(request.getRequestURI())
                                .errors(details)
                                .build();

                return ResponseEntity.badRequest().body(response);
        }

        // 400 - Validation (RequestParam, PathVariable)
        @ExceptionHandler(ConstraintViolationException.class)
        public ResponseEntity<ErrorResponse> handleConstraintViolation(ConstraintViolationException ex,
                        HttpServletRequest request) {
                log.error("Constraint violation at [{}]: {}", request.getRequestURI(), ex.getMessage());
                Map<String, List<String>> fieldError = ex.getConstraintViolations()
                                .stream()
                                .collect(Collectors.groupingBy(
                                                v -> v.getPropertyPath().toString(),
                                                Collectors.mapping(v -> v.getMessage(), Collectors.toList())));

                List<ErrorDetail> details = fieldError.entrySet().stream()
                                .map(entry -> ErrorDetail.builder()
                                                .field(entry.getKey())
                                                .message(entry.getValue())
                                                .code(ErrorCode.CONSTRAINT_VIOLATION.name())
                                                .build())
                                .collect(Collectors.toList());

                ErrorResponse response = ErrorResponse.builder()
                                .timestamp(Instant.now())
                                .status(HttpStatus.BAD_REQUEST.value())
                                .code(ErrorCode.CONSTRAINT_VIOLATION.name())
                                .path(request.getRequestURI())
                                .errors(details)
                                .build();

                return ResponseEntity.badRequest().body(response);
        }

        @ExceptionHandler(BadRequestException.class)
        public ResponseEntity<ErrorResponse> handleBadRequest(BadRequestException ex, HttpServletRequest request) {
                log.error("BadRequest at [{}]: field={}, message={}", request.getRequestURI(), ex.getField(),
                                ex.getMessage());
                ErrorDetail detail = ErrorDetail.builder()
                                .field(ex.getField())
                                .message(List.of(ex.getMessage()))
                                .code(ErrorCode.BAD_REQUEST.name())
                                .build();

                ErrorResponse response = ErrorResponse.builder()
                                .timestamp(Instant.now())
                                .status(HttpStatus.BAD_REQUEST.value())
                                .code(ErrorCode.BAD_REQUEST.name())
                                .path(request.getRequestURI())
                                .errors(List.of(detail))
                                .build();

                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }

        @ExceptionHandler(ResourceNotFoundException.class)
        public ResponseEntity<ErrorResponse> handleNotFound(ResourceNotFoundException ex, HttpServletRequest request) {
                log.error("BadRequest at [{}]: field={}, message={}", request.getRequestURI(), ex.getField(),
                                ex.getMessage());
                ErrorDetail detail = ErrorDetail.builder()
                                .field(ex.getField())
                                .message(List.of(ex.getMessage()))
                                .code(ErrorCode.RESOURCE_NOT_FOUND.name())
                                .build();

                ErrorResponse response = ErrorResponse.builder()
                                .timestamp(Instant.now())
                                .status(HttpStatus.NOT_FOUND.value())
                                .code(ErrorCode.RESOURCE_NOT_FOUND.name())
                                .path(request.getRequestURI())
                                .errors(List.of(detail))
                                .build();

                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }

        // 500
        @ExceptionHandler(Exception.class)
        public ResponseEntity<ErrorResponse> handleException(Exception ex, HttpServletRequest request) {
                log.error("Unexpected error at [{}]: ", request.getRequestURI(), ex);
                ErrorDetail detail = ErrorDetail.builder()
                                .field(null)
                                .message(List.of("Internal Server Error..."))
                                .code(ErrorCode.INTERNAL_ERROR.name())
                                .build();

                ErrorResponse response = ErrorResponse.builder()
                                .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
                                .code(ErrorCode.INTERNAL_ERROR.name())
                                .path(request.getRequestURI())
                                .errors(List.of(detail))
                                .build();

                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }

        // 502 - Lỗi khi gọi service khác qua Feign
        @ExceptionHandler(feign.FeignException.class)
        public ResponseEntity<ErrorResponse> handleFeignException(feign.FeignException ex, HttpServletRequest request) {
                log.error("Feign error at [{}]: status={}, message={}", request.getRequestURI(), ex.status(),
                                ex.getMessage());

                String message;
                HttpStatus status;

                switch (ex.status()) {
                        case 400 -> {
                                message = "Dữ liệu gửi đến service khác không hợp lệ.";
                                status = HttpStatus.BAD_REQUEST;
                        }
                        case 404 -> {
                                message = "Không tìm thấy tài nguyên ở service được gọi.";
                                status = HttpStatus.NOT_FOUND;
                        }
                        case 503 -> {
                                message = "Service được gọi hiện không khả dụng (Service Unavailable).";
                                status = HttpStatus.SERVICE_UNAVAILABLE;
                        }
                        default -> {
                                message = "Lỗi khi giao tiếp với service khác (Feign error).";
                                status = HttpStatus.BAD_GATEWAY;
                        }
                }

                ErrorDetail detail = ErrorDetail.builder()
                                .field(null)
                                .message(List.of(message))
                                .code(ErrorCode.FEIGN_ERROR.name())
                                .build();

                ErrorResponse response = ErrorResponse.builder()
                                .timestamp(Instant.now())
                                .status(status.value())
                                .code(ErrorCode.FEIGN_ERROR.name())
                                .path(request.getRequestURI())
                                .errors(List.of(detail))
                                .build();

                return ResponseEntity.status(status).body(response);
        }

}
