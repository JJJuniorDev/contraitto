package mapper;

import dto.LeadershipGoalDTO;
import model.LeadershipGoal;
import model.User;

public class LeadershipGoalMapper {
    
    public static LeadershipGoalDTO toDTO(LeadershipGoal goal) {
        if (goal == null) return null;
        
        LeadershipGoalDTO dto = new LeadershipGoalDTO();
        dto.setId(goal.getId() != null ? goal.getId().toString() : null);
        dto.setUserId(goal.getUser().getId().toString());
        dto.setTitle(goal.getTitle());
        dto.setDescription(goal.getDescription());
        dto.setCategory(goal.getCategory() != null ? goal.getCategory().name() : null);
        dto.setStatus(goal.getStatus() != null ? goal.getStatus().name() : null);
        dto.setStartDate(goal.getStartDate());
        dto.setTargetDate(goal.getTargetDate());
        dto.setCompletedDate(goal.getCompletedDate());
        dto.setCurrentProgress(goal.getCurrentProgress());
        dto.setProgressNotes(goal.getProgressNotes());
        dto.setCreatedAt(goal.getCreatedAt());
        dto.setUpdatedAt(goal.getUpdatedAt());
        
        return dto;
    }
    
    public static LeadershipGoal toEntity(LeadershipGoalDTO dto, User user) {
        if (dto == null) return null;
        
        LeadershipGoal goal = new LeadershipGoal();
        if (dto.getId() != null && !dto.getId().isEmpty()) {
            goal.setId(Long.parseLong(dto.getId()));
        }
        goal.setUser(user);
        goal.setTitle(dto.getTitle());
        goal.setDescription(dto.getDescription());
        
        if (dto.getCategory() != null) {
            goal.setCategory(enums.GoalCategory.valueOf(dto.getCategory()));
        }
        if (dto.getStatus() != null) {
            goal.setStatus(enums.GoalStatus.valueOf(dto.getStatus()));
        }
        
        goal.setStartDate(dto.getStartDate());
        goal.setTargetDate(dto.getTargetDate());
        goal.setCompletedDate(dto.getCompletedDate());
        goal.setCurrentProgress(dto.getCurrentProgress());
        goal.setProgressNotes(dto.getProgressNotes());
        
        return goal;
    }
}