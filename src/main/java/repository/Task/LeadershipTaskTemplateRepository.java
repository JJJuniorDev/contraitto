package repository.Task;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import enums.LeadershipPath;
import model.Task.LeadershipTaskTemplate;

@Repository
public interface LeadershipTaskTemplateRepository 
    extends JpaRepository<LeadershipTaskTemplate, Long> {
    
    Optional<LeadershipTaskTemplate> findByLeadershipPathAndDayNumber(
        LeadershipPath leadershipPath, Integer dayNumber);
    
    List<LeadershipTaskTemplate> findByLeadershipPath(LeadershipPath leadershipPath);
    
    List<LeadershipTaskTemplate> findByLeadershipPathAndPhase(
        LeadershipPath leadershipPath, String phase);
}