package repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import enums.LeadershipPath;
import model.LeadershipGoal;

public interface LeadershipGoalRepository extends JpaRepository<LeadershipGoal, Long>{
    // Trova goal attivi per utente
    @Query("SELECT lg FROM LeadershipGoal lg WHERE lg.user.id = :userId AND (lg.status = 'ATTIVO' OR status ='ACTIVE')")
    List<LeadershipGoal> findActiveGoalsByUserId(@Param("userId") Long userId);
    
    // Trova il goal attivo principale
    @Query("SELECT lg FROM LeadershipGoal lg WHERE lg.user.id = :userId AND (lg.status = 'ATTIVO'  OR status ='ACTIVE') ORDER BY lg.createdAt DESC")
    List<LeadershipGoal> findActiveGoalsByUserIdOrderByCreatedAt(@Param("userId") Long userId);

    @Query("SELECT lg FROM LeadershipGoal lg WHERE lg.user.id = :userId AND lg.leadershipPath = :leadershipPath")
    List<LeadershipGoal> findByUserIdAndLeadershipPath(@Param("userId") Long userId, 
                                                      @Param("leadershipPath") LeadershipPath leadershipPath);
    
 // Trova goal per utente e categoria
    @Query("SELECT lg FROM LeadershipGoal lg WHERE lg.user.id = :userId AND lg.category = :category")
    List<LeadershipGoal> findByUserIdAndCategory(@Param("userId") Long userId, @Param("category") String category);
    
    List<LeadershipGoal> findByUserId(Long userId);
}
