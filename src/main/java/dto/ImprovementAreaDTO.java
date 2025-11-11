package dto;

import java.time.LocalDateTime;

public class ImprovementAreaDTO {
    private String id;
    private String userId; // Riferimento all'utente come stringa
    private String title;
    private String skill; // Enum come stringa
    private String description;
    private Integer currentSkillLevel; // 1-10 - mantieni Integer per Angular
    private Integer targetSkillLevel; // 1-10 - mantieni Integer per Angular
    private Boolean isActive;
    private LocalDateTime createdAt;

    // Costruttori
    public ImprovementAreaDTO() {}

    public ImprovementAreaDTO(String id, String userId, String title, String skill, 
                             String description, Integer currentSkillLevel, 
                             Integer targetSkillLevel, Boolean isActive, LocalDateTime createdAt) {
        this.id = id;
        this.userId = userId;
        this.title = title;
        this.skill = skill;
        this.description = description;
        this.currentSkillLevel = currentSkillLevel;
        this.targetSkillLevel = targetSkillLevel;
        this.isActive = isActive;
        this.createdAt = createdAt;
    }

    // Getter e Setter
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getSkill() { return skill; }
    public void setSkill(String skill) { this.skill = skill; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Integer getCurrentSkillLevel() { return currentSkillLevel; }
    public void setCurrentSkillLevel(Integer currentSkillLevel) { this.currentSkillLevel = currentSkillLevel; }

    public Integer getTargetSkillLevel() { return targetSkillLevel; }
    public void setTargetSkillLevel(Integer targetSkillLevel) { this.targetSkillLevel = targetSkillLevel; }

    public Boolean getIsActive() { return isActive; }
    public void setIsActive(Boolean isActive) { this.isActive = isActive; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}