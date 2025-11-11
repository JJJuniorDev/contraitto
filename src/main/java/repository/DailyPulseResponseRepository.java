package repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import model.DailyPulse;
import model.DailyPulseResponse;
import model.User;

@Repository
public interface DailyPulseResponseRepository extends JpaRepository<DailyPulseResponse, Long> {
    
    boolean existsByUserAndQuestionAndPulseDate(User user, DailyPulse question, LocalDate pulseDate);
    
    List<DailyPulseResponse> findByUserIdAndPulseDate(Long userId, LocalDate pulseDate);
    
    @Query("SELECT r FROM DailyPulseResponse r WHERE r.user.id = :userId AND r.pulseDate BETWEEN :startDate AND :endDate")
    List<DailyPulseResponse> findUserResponsesInDateRange(@Param("userId") Long userId, 
                                                         @Param("startDate") LocalDate startDate, 
                                                         @Param("endDate") LocalDate endDate);
}