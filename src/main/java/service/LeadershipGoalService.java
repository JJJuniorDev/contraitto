package service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import dto.GoalRelatedTaskDTO;
import dto.LeadershipGoalDTO;
import enums.GoalStatus;
import enums.LeadershipPath;
import jakarta.transaction.Transactional;
import model.GoalRelatedTask;
import model.LeadershipGoal;
import model.User;
import repository.LeadershipGoalRepository;
import repository.UserRepository;

@Service
@Transactional
public class LeadershipGoalService {
    
    @Autowired
    private LeadershipGoalRepository goalRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PathRelatedTaskService taskService;
    
 // Ottieni tutti i goal attivi dell'utente
    public List<LeadershipGoalDTO> getActiveGoals(Long userId) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        List<LeadershipGoal> activeGoals = goalRepository.findActiveGoalsByUserId(userId);
        
        return activeGoals.stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    // Ottieni goal per categoria
    public List<LeadershipGoalDTO> getGoalsByCategory(Long userId, String category) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        // Implementa questa query nel repository se necessario
        List<LeadershipGoal> goals = goalRepository.findByUserIdAndCategory(userId, category);
        
        return goals.stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    // Crea un nuovo goal
    public LeadershipGoalDTO createGoal(Long userId, LeadershipGoalDTO goalDTO) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        LeadershipGoal goal = convertToEntity(goalDTO);
        goal.setUser(user);
        
        LeadershipGoal savedGoal = goalRepository.save(goal);
        return convertToDTO(savedGoal);
    }
    
    // Aggiorna un goal esistente
    public LeadershipGoalDTO updateGoal(Long userId, Long goalId, LeadershipGoalDTO goalDTO) {
        LeadershipGoal existingGoal = goalRepository.findById(goalId)
            .orElseThrow(() -> new RuntimeException("Goal not found"));
        
        // Verifica che il goal appartenga all'utente
        if (!existingGoal.getUser().getId().equals(userId)) {
            throw new RuntimeException("Goal does not belong to user");
        }
        
        // Aggiorna i campi
        existingGoal.setTitle(goalDTO.getTitle());
        existingGoal.setDescription(goalDTO.getDescription());
        existingGoal.setCategory(enums.GoalCategory.valueOf(goalDTO.getCategory()));
        existingGoal.setStatus(GoalStatus.valueOf(goalDTO.getStatus()));
        existingGoal.setStartDate(goalDTO.getStartDate());
        existingGoal.setTargetDate(goalDTO.getTargetDate());
        existingGoal.setCurrentProgress(goalDTO.getCurrentProgress());
        existingGoal.setProgressNotes(goalDTO.getProgressNotes());
        
        LeadershipGoal updatedGoal = goalRepository.save(existingGoal);
        return convertToDTO(updatedGoal);
    }
    
    // Elimina un goal
    public void deleteGoal(Long userId, Long goalId) {
        LeadershipGoal goal = goalRepository.findById(goalId)
            .orElseThrow(() -> new RuntimeException("Goal not found"));
        
        // Verifica che il goal appartenga all'utente
        if (!goal.getUser().getId().equals(userId)) {
            throw new RuntimeException("Goal does not belong to user");
        }
        
        goalRepository.delete(goal);
    }
    
    public List<LeadershipGoalDTO> getActiveGoalsWithTasks(Long userId) {
        List<LeadershipGoal> goals = goalRepository.findActiveGoalsByUserId(userId);
        
        return goals.stream()
            .map(goal -> {
                LeadershipGoalDTO dto = convertToDTO(goal);
                // Carica le tasks per ogni goal
                List<GoalRelatedTaskDTO> taskDTOs = taskService.getTasksForGoal(goal.getId());
                dto.setTasks(taskDTOs);
                return dto;
            })
            .collect(Collectors.toList());
    }
    
    public void updateGoalProgress(Long goalId) {
        LeadershipGoal goal = goalRepository.findById(goalId)
            .orElseThrow(() -> new RuntimeException("Goal not found"));
        
        Integer newProgress = taskService.calculateGoalProgress(goalId);
        goal.setCurrentProgress(newProgress);
        
        // Se progresso 100%, marca come completato
        if (newProgress >= 100 && goal.getStatus() != GoalStatus.COMPLETATO) {
            goal.setStatus(GoalStatus.COMPLETATO);
            goal.setCompletedDate(LocalDate.now());
        }
        
        goalRepository.save(goal); // SALVA L'AGGIORNAMENTO DEL PROGRESSO
    }
    
    // Metodi di conversione
    public LeadershipGoalDTO convertToDTO(LeadershipGoal goal) {
        LeadershipGoalDTO dto = new LeadershipGoalDTO();
        dto.setId(goal.getId().toString());
        dto.setUserId(goal.getUser().getId().toString());
        dto.setTitle(goal.getTitle());
        dto.setDescription(goal.getDescription());
        dto.setCategory(goal.getCategory().name());
        dto.setStatus(goal.getStatus().name());
        dto.setStartDate(goal.getStartDate());
        dto.setTargetDate(goal.getTargetDate());
        dto.setCompletedDate(goal.getCompletedDate());
        dto.setCurrentProgress(goal.getCurrentProgress());
        dto.setProgressNotes(goal.getProgressNotes());
        dto.setCreatedAt(goal.getCreatedAt());
        dto.setUpdatedAt(goal.getUpdatedAt());
        if (goal.getLeadershipPath() != null) {
        	dto.setLeadershipPath(goal.getLeadershipPath().name());
        }
        
        dto.setCurrentDay(goal.getCurrentDay());
        dto.setJourneyStartDate(goal.getJourneyStartDate());
        return dto;
    }
    
    private LeadershipGoal convertToEntity(LeadershipGoalDTO dto) {
        LeadershipGoal goal = new LeadershipGoal();
        
        if (dto.getId() != null && !dto.getId().isEmpty()) {
            goal.setId(Long.parseLong(dto.getId()));
        }
        
        goal.setTitle(dto.getTitle());
        goal.setDescription(dto.getDescription());
        
        // Converti stringa in enum
        if (dto.getCategory() != null) {
            goal.setCategory(enums.GoalCategory.valueOf(dto.getCategory()));
        }
        
        if (dto.getStatus() != null) {
            goal.setStatus(GoalStatus.valueOf(dto.getStatus()));
        }
        
        goal.setStartDate(dto.getStartDate());
        goal.setTargetDate(dto.getTargetDate());
        goal.setCompletedDate(dto.getCompletedDate());
        goal.setCurrentProgress(dto.getCurrentProgress());
        goal.setProgressNotes(dto.getProgressNotes());
        if (dto.getLeadershipPath() != null) {
            goal.setLeadershipPath(LeadershipPath.valueOf(dto.getLeadershipPath()));
        }
        goal.setCurrentDay(dto.getCurrentDay());
        goal.setJourneyStartDate(dto.getJourneyStartDate());
        return goal;
    }
    
    public LeadershipGoal save(LeadershipGoal goal) {
        return goalRepository.save(goal);
    }

	public Optional<LeadershipGoal> findById(Long goalId) {
	Optional<LeadershipGoal> goal= goalRepository.findById(goalId);
	return goal;
	}
}