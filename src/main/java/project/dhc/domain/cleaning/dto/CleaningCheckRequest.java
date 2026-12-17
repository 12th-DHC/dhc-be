package project.dhc.domain.cleaning.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import com.fasterxml.jackson.annotation.JsonIgnore;

import java.time.LocalDate;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class CleaningCheckRequest {

    @NotNull
    @JsonFormat(pattern="yyyy-MM-dd")
    private LocalDate date;

    @NotNull
    private Boolean aPassed;
    private String aNotpassReason;

    private Boolean aIndPassed;
    private String aIndNotpassReason;

    @NotNull
    private Boolean bPassed;
    private String bNotpassReason;

    private Boolean bIndPassed;
    private String bIndNotpassReason;

    @JsonIgnore
    public boolean isAFinalPassed() {
        return Boolean.TRUE.equals(aPassed) && !Boolean.FALSE.equals(aIndPassed);
    }

    @JsonIgnore
    public boolean isBFinalPassed() {
        return Boolean.TRUE.equals(bPassed) && !Boolean.FALSE.equals(bIndPassed);
    }
}
