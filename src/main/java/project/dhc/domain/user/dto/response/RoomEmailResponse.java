package project.dhc.domain.user.dto.response;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class RoomEmailResponse {

    private Integer roomNumber;
    private String aEmail;
    private String bEmail;
}
