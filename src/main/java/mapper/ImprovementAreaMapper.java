package mapper;

import dto.ImprovementAreaDTO;
import model.ImprovementArea;
import model.User;

public class ImprovementAreaMapper {
    
    public static ImprovementAreaDTO toDTO(ImprovementArea area) {
        if (area == null) return null;
        
        ImprovementAreaDTO dto = new ImprovementAreaDTO();
        dto.setId(area.getId() != null ? area.getId().toString() : null);
        dto.setUserId(area.getUser().getId().toString());
        dto.setTitle(area.getTitle());
        dto.setSkill(area.getSkill() != null ? area.getSkill().name() : null);
        dto.setDescription(area.getDescription());
        dto.setCurrentSkillLevel(area.getCurrentSkillLevel());
        dto.setTargetSkillLevel(area.getTargetSkillLevel());
        dto.setIsActive(area.getIsActive());
        dto.setCreatedAt(area.getCreatedAt());
        
        return dto;
    }
    
    public static ImprovementArea toEntity(ImprovementAreaDTO dto, User user) {
        if (dto == null) return null;
        
        ImprovementArea area = new ImprovementArea();
        if (dto.getId() != null && !dto.getId().isEmpty()) {
            area.setId(Long.parseLong(dto.getId()));
        }
        area.setUser(user);
        area.setTitle(dto.getTitle());
        
        if (dto.getSkill() != null) {
            area.setSkill(enums.LeadershipSkill.valueOf(dto.getSkill()));
        }
        
        area.setDescription(dto.getDescription());
        area.setCurrentSkillLevel(dto.getCurrentSkillLevel());
        area.setTargetSkillLevel(dto.getTargetSkillLevel());
        area.setIsActive(dto.getIsActive());
        
        return area;
    }
}