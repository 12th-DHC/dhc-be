package project.dhc.domain.statistics.controller;


import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import project.dhc.domain.statistics.dto.request.StatisticsRequest;
import project.dhc.domain.statistics.dto.response.DailyStatisticsResponse;
import project.dhc.domain.statistics.dto.response.IncompleteRoomsResponse;
import project.dhc.domain.statistics.dto.response.RoomNumbersResponse;
import project.dhc.domain.statistics.dto.response.WeeklyStatisticsResponse;
import project.dhc.domain.statistics.service.AdminStatisticsService;

@RestController // 통계 API를 처리하는 controller
@RequiredArgsConstructor // final 필드 생성자 자동 생성
@RequestMapping("/admin/statistics")
public class AdminStatisticsController {

    private final AdminStatisticsService adminStatisticsService;

    @GetMapping("/rooms")
    public RoomNumbersResponse getRoomNumbers(@RequestParam("prefix") String prefix) {
        return new RoomNumbersResponse(
                HttpStatus.OK.value(),
                "호실 목록 조회 성공",
                adminStatisticsService.getRoomNumbers(prefix)
        );
    }

    @GetMapping("/incomplete-rooms")
    public IncompleteRoomsResponse getIncompleteRooms() {
        return new IncompleteRoomsResponse(
                HttpStatus.OK.value(),
                "미완료 호실 조회 성공",
                adminStatisticsService.getIncompleteRooms()
        );
    }

    // 오늘 통계 조회
    @GetMapping("/today")
    public DailyStatisticsResponse getTodayStatistics() {
        return adminStatisticsService.getTodayStatistics();
    }

    // 주차별 통계 조회
    @PostMapping("/weekly")
    public WeeklyStatisticsResponse getWeeklyStatistics(
            @RequestBody StatisticsRequest request
            ) {
        return adminStatisticsService.getWeeklyStatistics(request);
    }
}
