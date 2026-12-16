package project.dhc.domain.user.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import project.dhc.domain.user.dto.response.RoomEmailResponse;
import project.dhc.domain.user.entity.Room;
import project.dhc.domain.user.repository.RoomRepository;
import project.dhc.global.exception.exceptions.RoomNotFoundException;

@Service
@RequiredArgsConstructor
public class RoomEmailService {

    private final RoomRepository roomRepository;

    // 호실 번호로 등록 이메일 조회
    public RoomEmailResponse getRoomEmails(Integer roomNumber) {

        // 호실 조회
        Room room = roomRepository.findByRoomNumber(roomNumber)
                .orElseThrow(() -> RoomNotFoundException.EXCEPTION);

        // 최종 응답
        return RoomEmailResponse.builder()
                .roomNumber(room.getRoomNumber())
                .aEmail(room.getAEmail())
                .bEmail(room.getBEmail())
                .build();
    }
}
