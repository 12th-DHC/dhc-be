package project.dhc.domain.statistics.dto.response;

import java.util.List;

public record RoomNumbersResponse(int status, String message, Data data) {

    public record Data(List<Integer> roomNumbers) {
    }
}
