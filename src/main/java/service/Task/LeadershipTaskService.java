package service.Task;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import dto.GoalRelatedTaskDTO;
import enums.GoalStatus;
import enums.TaskStatus;
import enums.TaskType;
import model.GoalRelatedTask;
import model.LeadershipGoal;
import model.Task.LeadershipTaskTemplate;
import repository.GoalRelatedTaskRepository;
import repository.LeadershipGoalRepository;
import repository.Task.LeadershipTaskTemplateRepository;

@Service
public class LeadershipTaskService {
    
    @Autowired
    private LeadershipTaskTemplateRepository taskTemplateRepository;
    
    @Autowired
    private GoalRelatedTaskRepository goalTaskRepository;
    
    @Autowired
    private LeadershipGoalRepository goalRepository;
    
    public GoalRelatedTask getTodaysTask(LeadershipGoal goal) {
        // Calcola il giorno corrente basato sulla data di inizio
        Integer currentDay = calculateCurrentDay(goal);
        
        // Cerca se esiste già una task per oggi
        Optional<GoalRelatedTask> existingTask = goalTaskRepository
            .findByGoalAndDueDate(goal, LocalDate.now());
            
        if (existingTask.isPresent()) {
            return existingTask.get();
        }
        
        // Se non esiste, crea una nuova task per oggi
        return assignDailyTask(goal, currentDay);
    }
    
    private Integer calculateCurrentDay(LeadershipGoal goal) {
        if (goal.getJourneyStartDate() == null) {
            return 1; // Default al primo giorno
        }
        
        long daysBetween = ChronoUnit.DAYS.between(
            goal.getJourneyStartDate(), 
            LocalDate.now()
        );
        
        return Math.min((int) daysBetween + 1, 90); // Max 90 giorni
    }
    
    public GoalRelatedTask assignDailyTask(LeadershipGoal goal, Integer dayNumber) {
        // Trova il template per il giorno specifico
        LeadershipTaskTemplate template = taskTemplateRepository
            .findByLeadershipPathAndDayNumber(goal.getLeadershipPath(), dayNumber)
            .orElseThrow(() -> new RuntimeException("Template not found"));
        
        // Crea la task assegnata
        GoalRelatedTask task = new GoalRelatedTask();
        task.setGoal(goal);
        task.setTitle(template.getTitle());
        task.setDescription(template.getDescription());
        task.setTaskType(TaskType.DAILY);
        task.setStatus(TaskStatus.PENDING);
        task.setEstimatedMinutes(template.getEstimatedMinutes());
        task.setDueDate(LocalDate.now().plusDays(1)); // Scade domani
        task.setRelatedSkill(template.getRelatedSkill());
        task.setPoints(template.getPoints());
        
        goalTaskRepository.save(task);
        return task;
    }
    
    public void initialize90DayPlan(LeadershipGoal goal) {
    	 goal.setCurrentDay(1);
    	 goalRepository.save(goal);
      
    }
    
    public void completeTodaysTask(Long taskId) {
        GoalRelatedTask task = goalTaskRepository.findById(taskId)
            .orElseThrow(() -> new RuntimeException("Task not found"));
        
        task.setStatus(TaskStatus.COMPLETED);
        task.setCompletedDate(LocalDate.now());
        goalTaskRepository.save(task);
        
        // Aggiorna il progresso del goal
      //  updateGoalProgress(task.getGoal());
        
        // Assegna automaticamente la task del giorno successivo
        assignNextDayTask(task.getGoal());
    }
    
    private void assignNextDayTask(LeadershipGoal goal) {
        Integer nextDay = goal.getCurrentDay() + 1;
        if (nextDay <= 90) {
            goal.setCurrentDay(nextDay);
            goalRepository.save(goal);
            assignDailyTask(goal, nextDay);
        }
    }

	public GoalRelatedTaskDTO convertoToTaskDTO(GoalRelatedTask todaysTask) {
			GoalRelatedTaskDTO dto =  new GoalRelatedTaskDTO();
			dto.setId(todaysTask.getId().toString());
			dto.setTitle(todaysTask.getTitle());
			dto.setDescription(todaysTask.getDescription());
			dto.setTaskType(todaysTask.getTaskType().name());
			dto.setStatus(todaysTask.getStatus().name());
			dto.setEstimatedMinutes(todaysTask.getEstimatedMinutes());
			dto.setDueDate(todaysTask.getDueDate());
			dto.setCompletedDate(todaysTask.getCompletedDate());
			dto.setRelatedSkill(todaysTask.getRelatedSkill().name());
			dto.setPoints(todaysTask.getPoints());
			dto.setCreatedAt(todaysTask.getCreatedAt());
			return null;
		}
	
	public GoalRelatedTask convertToEntity(GoalRelatedTaskDTO dto) {
		GoalRelatedTask task = new GoalRelatedTask();
		 if (dto.getId() != null && !dto.getId().isEmpty()) {
			 task.setId(Long.parseLong(dto.getId()));
	        }
		 task.setTitle(dto.getTitle());
		 task.setDescription(dto.getDescription());
		  if (dto.getTaskType() != null) {
	            task.setTaskType(enums.TaskType.valueOf(dto.getTaskType()));
	        }
		  if (dto.getStatus() != null) {
	            task.setStatus(enums.TaskStatus.valueOf(dto.getStatus()));
	        }
		  task.setEstimatedMinutes(dto.getEstimatedMinutes());
		  task.setDueDate(dto.getDueDate());
		  task.setCompletedDate(dto.getCompletedDate());
		  if (dto.getRelatedSkill() !=null) {
		  task.setRelatedSkill(enums.LeadershipSkill.valueOf(dto.getRelatedSkill()));
		  }
		  task.setPoints(dto.getPoints());
		  task.setCreatedAt(dto.getCreatedAt());
		  return task;
	}
}