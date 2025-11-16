package controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import dto.GoalRelatedTaskDTO;
import dto.LeadershipGoalDTO;
import model.GoalRelatedTask;
import service.LeadershipGoalService;
import service.PathRelatedTaskService;

@RestController
@RequestMapping("/api/path-tasks")
public class PathTaskController {
    
	@Autowired
    private PathRelatedTaskService taskService;
	
	 @Autowired
	    private LeadershipGoalService goalService;
	 
    @PostMapping("/{taskId}/complete")
    public ResponseEntity<LeadershipGoalDTO> completeTask(
            @RequestHeader("X-User-ID") Long userId,
            @PathVariable Long taskId) {
    	 try {   
        GoalRelatedTask task = taskService.completeTask(userId, taskId);
        Integer newProgress = taskService.calculateGoalProgress(task.getGoal().getId());
        
        // Aggiorna progresso del goal
        task.getGoal().setCurrentProgress(newProgress);
        goalService.save(task.getGoal());
        
        return ResponseEntity.ok(goalService.convertToDTO(task.getGoal()));
    } catch (Exception e) {
        return ResponseEntity.badRequest().build();
    }
    }
    
    @GetMapping("/goal/{goalId}")
    public ResponseEntity<List<GoalRelatedTaskDTO>> getGoalTasks(
            @RequestHeader("X-User-ID") Long userId,
            @PathVariable Long goalId) {
        
        List<GoalRelatedTaskDTO> tasks = taskService.getTasksForGoal(goalId);
        return ResponseEntity.ok(tasks);
    }
}