package repository;

import java.awt.print.Pageable;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import enums.GoalCategory;
import model.DailyPulse;
import model.LeadershipGoal;

@Repository
public interface DailyPulseRepository extends JpaRepository<DailyPulse, Long> {
    
	  // Trova pulse random per categoria
    @Query(value = "SELECT * FROM leadership.daily_pulses dp WHERE dp.goal_category = :category ORDER BY RANDOM() LIMIT :limit", nativeQuery = true)
    List<DailyPulse> findRandomByGoalCategory(@Param("category") String category, @Param("limit") int limit);
    
    // Trova pulse per categoria (non random)
    List<DailyPulse> findByGoalCategory(GoalCategory category);
    
    // Trova pulse per utente e data
    List<DailyPulse> findByUserIdAndPulseDate(Long userId, java.time.LocalDate pulseDate);
    
    @Query("SELECT lg FROM LeadershipGoal lg WHERE lg.user.id = :userId AND lg.status = 'ACTIVE'")
    List<LeadershipGoal> findActiveGoalsByUserId(@Param("userId") Long userId);
}