package project.dhc.domain.user.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import project.dhc.domain.user.dto.response.RoomEmailResponse;
import project.dhc.domain.user.service.RoomEmailService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/admin/rooms")
public class RoomEmailController {

    private final RoomEmailService roomEmailService;

    // 호실별 등록 이메일 조회
    @GetMapping("/{roomNumber}/emails")
    public ResponseEntity<RoomEmailResponse> getRoomEmails(
            @PathVariable Integer roomNumber
    ) {
        RoomEmailResponse response =
                roomEmailService.getRoomEmails(roomNumber);

        return ResponseEntity.ok(response);
    }
}
