package project.dhc.global.exception;

import java.time.LocalDateTime;

public record ErrorResponse(
        LocalDateTime timestamp,
        String errorCode,
        String message,
        Integer status
) {
    public static ErrorResponse from(ErrorCode errorCode) {
        return new ErrorResponse(
                LocalDateTime.now(),
                errorCode.getErrorCode(),
                errorCode.getErrorMessage(),
                errorCode.getStatusCode()
        );
    }
}
