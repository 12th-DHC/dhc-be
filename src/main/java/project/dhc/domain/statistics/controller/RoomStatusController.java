package project.dhc.domain.statistics.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import project.dhc.domain.statistics.dto.response.RoomStatusResponse;
import project.dhc.domain.statistics.service.AdminStatisticsService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/admin/rooms")
public class RoomStatusController {

    private final AdminStatisticsService adminStatisticsService;

    // 전체 호실 현황 조회
    @GetMapping
    public List<RoomStatusResponse> getRoomStatuses() {
        return adminStatisticsService.getRoomStatuses();
    }
}