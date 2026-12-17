package project.dhc.domain.cleaning;

import jakarta.persistence.*;
import lombok.*;
import project.dhc.domain.cleaning.dto.CleaningCheckRequest;
import project.dhc.domain.user.entity.Room;

import java.time.LocalDate;

@Entity
@Table(name ="btl_AllCleaningCheck")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Builder

public class AllCleaningCheck {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    @Column(name="record_id")
    private Long recordId;

    @Column(name = "date", nullable=false)
    private LocalDate date;

    @Column(name = "a_passed", nullable = false)
    private Boolean aPassed;

    @Column(name = "a_notpass_reason")
    private String aNotpassReason;

    @Column(name = "a_ind_passed")
    private Boolean aIndPassed;

    @Column(name = "a_ind_notpass_reason")
    private String aIndNotpassReason;

    @Column(name = "b_passed", nullable = false)
    private Boolean bPassed;

    @Column(name = "b_notpass_reason")
    private String bNotpassReason;

    @Column(name = "b_ind_passed")
    private Boolean bIndPassed;

    @Column(name = "b_ind_notpass_reason")
    private String bIndNotpassReason;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "room_number", referencedColumnName = "room_number",nullable = false)
    private Room room;
    public void update(CleaningCheckRequest request) {
        this.date = request.getDate();
        this.aPassed = request.isAFinalPassed();
        this.aNotpassReason = request.getANotpassReason();
        this.aIndPassed = request.getAIndPassed();
        this.aIndNotpassReason = request.getAIndNotpassReason();
        this.bPassed = request.isBFinalPassed();
        this.bNotpassReason = request.getBNotpassReason();
        this.bIndPassed = request.getBIndPassed();
        this.bIndNotpassReason = request.getBIndNotpassReason();
    }
}