package controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import dto.GoalRelatedTaskDTO;
import dto.LeadershipGoalDTO;
import model.GoalRelatedTask;
import model.LeadershipGoal;
import repository.GoalRelatedTaskRepository;
import repository.LeadershipGoalRepository;
import service.LeadershipGoalService;
import service.Task.LeadershipTaskService;

import java.util.List;

@RestController
@RequestMapping("/api/leadership-goals")
public class LeadershipGoalController {
 
 @Autowired
 private LeadershipGoalService goalService;

 @Autowired
 private LeadershipTaskService taskService;
 
 @Autowired 
 private GoalRelatedTaskRepository goalTaskRepository;
 
 @GetMapping("/{goalId}/todays-task")
 public ResponseEntity<GoalRelatedTaskDTO> getTodaysTask(
         @PathVariable Long goalId,
         @RequestHeader("x-user-id") Long userId) {
     try {
         LeadershipGoal goal = goalService.findById(goalId)
             .orElseThrow(() -> new RuntimeException("Goal not found"));
         
         // Verifica che il goal appartenga all'utente
         if (!goal.getUser().getId().equals(userId)) {
             return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
         }
         
         GoalRelatedTask todaysTask = taskService.getTodaysTask(goal);
         GoalRelatedTaskDTO goalToDTO=taskService.convertoToTaskDTO(todaysTask);
         return ResponseEntity.ok(goalToDTO);
     } catch (Exception e) {
    	 e.printStackTrace();
         return ResponseEntity.internalServerError().build();
     }
 }
 
 
 @GetMapping("/active")
 public ResponseEntity<List<LeadershipGoalDTO>>  getActiveGoals(
		 @RequestHeader("x-user-id") Long userId) {
	
     try {
         List<LeadershipGoalDTO> goals = goalService.getActiveGoals(userId);
         return ResponseEntity.ok(goals);
     } catch (Exception e) {
    	 e.printStackTrace();
         return ResponseEntity.internalServerError().build();
     }
 }
 
 @PostMapping("/tasks/{taskId}/complete")
 public ResponseEntity<Void> completeTask(
         @PathVariable Long taskId,
         @RequestHeader("x-user-id") Long userId) {
     try {
         GoalRelatedTask task = goalTaskRepository.findById(taskId)
             .orElseThrow(() -> new RuntimeException("Task not found"));
         
         // Verifica che la task appartenga all'utente
         if (!task.getGoal().getUser().getId().equals(userId)) {
             return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
         }
         
         taskService.completeTodaysTask(taskId);
         return ResponseEntity.ok().build();
         
     } catch (Exception e) {
    	 e.printStackTrace();
         return ResponseEntity.internalServerError().build();
     }
 }
}