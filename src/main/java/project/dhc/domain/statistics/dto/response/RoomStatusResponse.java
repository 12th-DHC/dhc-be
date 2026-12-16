package project.dhc.domain.statistics.dto.response;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class RoomStatusResponse {
    private Integer roomNumber;
    private String aName;
    private String bName;
    private String status;
    private Long incompleteCount;
}