package project.dhc.domain.cleaning;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import project.dhc.domain.cleaning.dto.CleaningCheckRequest;
import project.dhc.domain.user.entity.Room;
import project.dhc.global.exception.exceptions.CleaningSearchNotFoundException;
import project.dhc.global.exception.exceptions.RoomNotFoundException;
import project.dhc.domain.admin.repository.AdminRepository;
import project.dhc.domain.user.repository.RoomRepository;

import java.time.LocalDate;

@Service
@Transactional
@RequiredArgsConstructor
public class CleaningCheckService {
    private final CleaningCheckRepository cleaningCheckRepository;
    private final AllCleaningCheckRepository allCleaningCheckRepository;
    private final RoomRepository roomRepository;
    private final AdminRepository adminRepository;

    public void registerCleaningCheck(Integer roomNumber, CleaningCheckRequest request) {
        Room room = roomRepository.findByRoomNumber(roomNumber)
                .orElseThrow(() -> RoomNotFoundException.EXCEPTION);

        cleaningCheckRepository
                .findByRoomRoomNumberAndDate(roomNumber, request.getDate())
                .ifPresentOrElse(
                        check -> check.update(request),
                        () -> {
                            CleaningCheck check = CleaningCheck.builder()
                                    .date(request.getDate())
                                    .aPassed(request.isAFinalPassed())
                                    .aNotpassReason(request.getANotpassReason())
                                    .aIndPassed(request.getAIndPassed())
                                    .aIndNotpassReason(request.getAIndNotpassReason())
                                    .bPassed(request.isBFinalPassed())
                                    .bNotpassReason(request.getBNotpassReason())
                                    .bIndPassed(request.getBIndPassed())
                                    .bIndNotpassReason(request.getBIndNotpassReason())
                                    .room(room)
                                    .build();

                            cleaningCheckRepository.save(check);
                        }
                );
        allCleaningCheckRepository
                .findByRoomRoomNumberAndDate(roomNumber, request.getDate())
                .ifPresentOrElse(
                        check -> check.update(request),
                        () -> {
                            AllCleaningCheck check = AllCleaningCheck.builder()
                                    .date(request.getDate())
                                    .aPassed(request.isAFinalPassed())
                                    .aNotpassReason(request.getANotpassReason())
                                    .aIndPassed(request.getAIndPassed())
                                    .aIndNotpassReason(request.getAIndNotpassReason())
                                    .bPassed(request.isBFinalPassed())
                                    .bNotpassReason(request.getBNotpassReason())
                                    .bIndPassed(request.getBIndPassed())
                                    .bIndNotpassReason(request.getBIndNotpassReason())
                                    .room(room)
                                    .build();

                            allCleaningCheckRepository.save(check);
                        }
                );
    }
    public CleaningSearch getCleaningSearch(int roomNumber, LocalDate date)
    {
        return cleaningCheckRepository.findCleaningSearch(roomNumber, date)
                .orElseThrow(() -> CleaningSearchNotFoundException.EXCEPTION);
    }
}
