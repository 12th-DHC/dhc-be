package project.dhc.global.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum ErrorCode {
	ERR_TEMPLATE(200, "ERR_TEMPLATE", "에러 템플릿입니다."),

	NOT_VALID_DTO_ERR(400, "NOT_VALID_DTO_ERR", "유효하지 않은 요청입니다."),
	VALIDATION_FAILED(400, "VALIDATION_FAILED", "요청 값이 올바르지 않습니다."),
	INVALID_WEEK_START_DATE(400, "INVALID_WEEK_START_DATE", "주 시작일은 월요일이어야 합니다."),

	INVALID_PASSWORD(401, "INVALID_PASSWORD", "비밀번호가 올바르지 않습니다."),
	INVALID_REFRESH_TOKEN(401, "INVALID_REFRESH_TOKEN", "존재하지 않거나 유효하지 않는 refresh Token입니다."),

	FORBIDDEN(403, "FORBIDDEN", "접근 권한이 없습니다."),

	NOT_FOUND(404, "NOT_FOUND", "리소스를 찾을 수 없습니다."),
	ADMIN_NOT_FOUND(404, "ADMIN_NOT_FOUND", "관리자 계정이 존재하지 않습니다."),
	ROOM_NOT_FOUND(404, "ROOM_NOT_FOUND", "존재하지 않는 호실입니다."),
	REFRESH_TOKEN_NOT_FOUND(404, "REFRESH_TOKEN_NOT_FOUND", "존재하지 않는 refresh Token입니다."),
	CLEANING_SEARCH_NOT_FOUND(404, "CLEANING_SEARCH_NOT_FOUND", "존재하지 않는 청소결과 입니다."),

	METHOD_NOT_ALLOWED(405, "METHOD_NOT_ALLOWED", "지원하지 않는 HTTP 메서드입니다."),

	NOTIFICATION_DATA_INCOMPLETE(409, "NOTIFICATION_DATA_INCOMPLETE", "전체 알림 대상의 이름, 이메일과 해당 날짜의 검사 결과를 확인해주세요."),
	INTERNAL_SERVER_ERR(500, "INTERNAL_SERVER_ERR", "서버 측 오류가 발생했습니다.");
	private Integer statusCode;
	private String errorCode;
    private String errorMessage;
}
