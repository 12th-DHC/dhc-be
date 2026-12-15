
package project.dhc.domain.statistics.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import project.dhc.domain.cleaning.CleaningCheck;
import project.dhc.domain.cleaning.CleaningCheckRepository;
import project.dhc.domain.statistics.dto.request.StatisticsRequest;
import project.dhc.domain.statistics.dto.response.WeeklyUserStatisticsResponse;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserStatisticsService {

    private final CleaningCheckRepository cleaningCheckRepository;

    // 주차별 미완료 통계 조회
    @Transactional(readOnly = true)
    public List<WeeklyUserStatisticsResponse> getWeeklyStatistics(
            String roomNumberString,
            StatisticsRequest request
    ) {
        // JWT에서 방 번호 가져오기
        Integer roomNumber = Integer.valueOf(roomNumberString);

        // 선택한 월의 1일
        LocalDate firstDay = LocalDate.of(
                request.getYear(),
                request.getMonth(),
                1
        );

        // 해당 날짜가 속한 주의 월요일
        LocalDate firstMonday = firstDay.with(
                TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY) // 현재 날짜 기준으로 가장 최근에 지난 월요일의 날짜를 계산
        );

        // 선택한 월의 마지막 날
        LocalDate lastDay = firstDay.with(
                TemporalAdjusters.lastDayOfMonth()
        );

        // 마지막 주의 일요일
        LocalDate lastSunday = lastDay.with(
                TemporalAdjusters.nextOrSame(DayOfWeek.SUNDAY)
        );

        // 전체 주차 수 계산 (6주차까지 자동 처리)
        int weekCount = (int) ChronoUnit.WEEKS.between(
                firstMonday,
                lastSunday.plusDays(1)
        );

        List<CleaningCheck> checks =
                cleaningCheckRepository.findByRoomRoomNumberAndDateBetween(
                        roomNumber,
                        firstMonday,
                        lastSunday
                ); // 해당 방의 청소 검사 결과 한번에 조회

        List<WeeklyUserStatisticsResponse> result = new ArrayList<>();

        // 해당 월에 걸쳐 있는 전체 주차 계산
        for (int week = 1; week <= weekCount; week++) {
            LocalDate startDate = firstMonday.plusWeeks(week - 1); // 해당 주 월요일
            LocalDate endDate = startDate.plusDays(6); // 해당 주 일요일

            // 미완료 개수
            int incompleteCount = (int) checks.stream()
                    .filter(check ->
                            !check.getDate().isBefore(startDate)
                                    && !check.getDate().isAfter(endDate)
                    )
                    .filter(check ->
                            !Boolean.TRUE.equals(check.getAPassed())
                                    || !Boolean.TRUE.equals(check.getBPassed())
                    )
                    .count();

            result.add(new WeeklyUserStatisticsResponse(
                    week,
                    incompleteCount
            ));
        }

        return result;
    }
}
