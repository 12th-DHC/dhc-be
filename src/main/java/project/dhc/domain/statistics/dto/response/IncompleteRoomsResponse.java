package project.dhc.domain.statistics.dto.response;

import java.util.List;

public record IncompleteRoomsResponse(int status, String message, Data data) {

    public record Data(List<IncompleteRoom> rooms) {
    }

    public record IncompleteRoom(int roomNumber, List<String> students, long incompleteCount) {
    }
}
