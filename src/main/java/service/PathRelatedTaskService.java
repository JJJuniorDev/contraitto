package service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import dto.GoalRelatedTaskDTO;
import enums.LeadershipSkill;
import enums.TaskStatus;
import enums.TaskType;
import jakarta.transaction.Transactional;
import model.GoalRelatedTask;
import model.LeadershipGoal;
import model.LeadershipPathConfig;
import repository.GoalRelatedTaskRepository;
import repository.LeadershipGoalRepository;

@Service
@Transactional
public class PathRelatedTaskService {
    
    @Autowired
    private GoalRelatedTaskRepository taskRepository;
    
    @Autowired
    private LeadershipGoalRepository goalRepository;

    
    private GoalRelatedTask createTask(LeadershipGoal goal, String title, String description, 
                                     TaskType type, LeadershipSkill skill, Integer minutes, 
                                     Integer points, LocalDate dueDate) {
    	GoalRelatedTask task = new GoalRelatedTask();
        task.setGoal(goal);
        task.setTitle(title);
        task.setDescription(description);
        task.setTaskType(type);
        task.setStatus(TaskStatus.PENDING);
        task.setRelatedSkill(skill);
        task.setEstimatedMinutes(minutes);
        task.setPoints(points);
        task.setDueDate(dueDate);
        return task;
    }
    
    // COMPLETA UNA TASK - QUESTO È IL CUORE DEL FLUSSO
    public GoalRelatedTask completeTask(Long userId, Long taskId) {
    	GoalRelatedTask task = taskRepository.findById(taskId)
            .orElseThrow(() -> new RuntimeException("Task not found"));
        
        // Verifica che la task appartenga all'utente
        if (!task.getGoal().getUser().getId().equals(userId)) {
            throw new RuntimeException("Task does not belong to user");
        }
        
        // Aggiorna lo stato della task
        task.setStatus(TaskStatus.COMPLETED);
        task.setCompletedDate(LocalDate.now());
        
        GoalRelatedTask savedTask = taskRepository.save(task); // SALVA IL COMPLETAMENTO
        
        // AGGIORNA IL PROGRESSO DEL GOAL ASSOCIATO
        // Questo è il punto dove il completamento della task influisce sul goal
        // Il goalService aggiornerà automaticamente la percentuale di progresso
        // goalService.updateGoalProgress(task.getGoal().getId());
        
        return savedTask;
    }
    
    // CALCOLA PROGRESSO DEL GOAL BASATO SULLE TASKS
    public Integer calculateGoalProgress(Long goalId) {
        List<GoalRelatedTask> tasks = taskRepository.findByGoalId(goalId);
        
        if (tasks.isEmpty()) return 0;
        
        long completedTasks = tasks.stream()
            .filter(task -> task.getStatus() == TaskStatus.COMPLETED)
            .count();
            
        return (int) ((completedTasks * 100) / tasks.size());
    }
    
    // RECUPERA TASKS PER UN GOAL
    public List<GoalRelatedTaskDTO> getTasksForGoal( Long goalId) {
        List<GoalRelatedTask> tasks = taskRepository.findByGoalId(goalId);
        return tasks.stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    private GoalRelatedTaskDTO convertToDTO(GoalRelatedTask task) {
    	GoalRelatedTaskDTO dto = new GoalRelatedTaskDTO();
        dto.setId(task.getId().toString());
        dto.setGoalId(task.getGoal().getId().toString());
        dto.setTitle(task.getTitle());
        dto.setDescription(task.getDescription());
        dto.setTaskType(task.getTaskType().name());
        dto.setStatus(task.getStatus().name());
        dto.setRelatedSkill(task.getRelatedSkill().name());
        dto.setEstimatedMinutes(task.getEstimatedMinutes());
        dto.setPoints(task.getPoints());
        dto.setDueDate(task.getDueDate());
        dto.setCompletedDate(task.getCompletedDate());
        dto.setCreatedAt(task.getCreatedAt());
        return dto;
    }
}