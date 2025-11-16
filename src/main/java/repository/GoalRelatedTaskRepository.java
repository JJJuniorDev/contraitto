package repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import model.GoalRelatedTask;
import model.LeadershipGoal;

@Repository
public interface GoalRelatedTaskRepository extends JpaRepository<GoalRelatedTask, Long> {
    
    // Trova tutte le tasks per un goal
    @Query("SELECT t FROM GoalRelatedTask t WHERE t.goal.id = :goalId ORDER BY t.createdAt ASC")
    List<GoalRelatedTask> findByGoalId(@Param("goalId") Long goalId);
    
    // Trova tasks per goal e status
    @Query("SELECT t FROM GoalRelatedTask t WHERE t.goal.id = :goalId AND t.status = :status")
    List<GoalRelatedTask> findByGoalIdAndStatus(@Param("goalId") Long goalId, @Param("status") String status);
    
    // Conta tasks completate per un goal
    @Query("SELECT COUNT(t) FROM GoalRelatedTask t WHERE t.goal.id = :goalId AND t.status = 'COMPLETED'")
    Long countCompletedTasksByGoalId(@Param("goalId") Long goalId);
    
    // Trova tasks per utente (verifica ownership)
    @Query("SELECT t FROM GoalRelatedTask t WHERE t.id = :taskId AND t.goal.user.id = :userId")
    GoalRelatedTask findByIdAndUserId(@Param("taskId") Long taskId, @Param("userId") Long userId);

	Optional<GoalRelatedTask> findByGoalAndDueDate(LeadershipGoal goal, LocalDate now);
}