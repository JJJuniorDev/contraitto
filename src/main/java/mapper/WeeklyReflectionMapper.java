package mapper;

import dto.WeeklyReflectionDTO;
import model.WeeklyReflection;
import model.User;

public class WeeklyReflectionMapper {
    
    public static WeeklyReflectionDTO toDTO(WeeklyReflection reflection) {
        if (reflection == null) return null;
        
        WeeklyReflectionDTO dto = new WeeklyReflectionDTO();
        dto.setId(reflection.getId() != null ? reflection.getId().toString() : null);
        dto.setUserId(reflection.getUser().getId().toString());
        dto.setWeekStartDate(reflection.getWeekStartDate());
        dto.setWeekEndDate(reflection.getWeekEndDate());
        dto.setBiggestAchievement(reflection.getBiggestAchievement());
        dto.setKeyChallenge(reflection.getKeyChallenge());
        dto.setLessonLearned(reflection.getLessonLearned());
        dto.setNextWeekFocus(reflection.getNextWeekFocus());
        dto.setProductivityScore(reflection.getProductivityScore());
        dto.setTeamSatisfactionScore(reflection.getTeamSatisfactionScore());
        dto.setPersonalGrowthScore(reflection.getPersonalGrowthScore());
        dto.setWorkLifeBalanceScore(reflection.getWorkLifeBalanceScore());
        dto.setCreatedAt(reflection.getCreatedAt());
        
        return dto;
    }
    
    public static WeeklyReflection toEntity(WeeklyReflectionDTO dto, User user) {
        if (dto == null) return null;
        
        WeeklyReflection reflection = new WeeklyReflection();
        if (dto.getId() != null && !dto.getId().isEmpty()) {
            reflection.setId(Long.parseLong(dto.getId()));
        }
        reflection.setUser(user);
        reflection.setWeekStartDate(dto.getWeekStartDate());
        reflection.setWeekEndDate(dto.getWeekEndDate());
        reflection.setBiggestAchievement(dto.getBiggestAchievement());
        reflection.setKeyChallenge(dto.getKeyChallenge());
        reflection.setLessonLearned(dto.getLessonLearned());
        reflection.setNextWeekFocus(dto.getNextWeekFocus());
        reflection.setProductivityScore(dto.getProductivityScore());
        reflection.setTeamSatisfactionScore(dto.getTeamSatisfactionScore());
        reflection.setPersonalGrowthScore(dto.getPersonalGrowthScore());
        reflection.setWorkLifeBalanceScore(dto.getWorkLifeBalanceScore());
        
        return reflection;
    }
}