package model;

import jakarta.persistence.*;

import org.hibernate.annotations.CreationTimestamp;

import enums.LeadershipSkill;

import java.time.LocalDateTime;

@Entity
@Table(name = "improvement_areas", schema = "leadership")
public class ImprovementArea {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    @Column(nullable = false)
    private String title;
    
    @Enumerated(EnumType.STRING)
    private LeadershipSkill skill;
    
    @Column(length = 1000)
    private String description;
    
    private Integer currentSkillLevel; // 1-10
    private Integer targetSkillLevel; // 1-10
    
    private Boolean isActive = true;
    
    @CreationTimestamp
    private LocalDateTime createdAt;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public LeadershipSkill getSkill() {
		return skill;
	}

	public void setSkill(LeadershipSkill skill) {
		this.skill = skill;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Integer getCurrentSkillLevel() {
		return currentSkillLevel;
	}

	public void setCurrentSkillLevel(Integer currentSkillLevel) {
		this.currentSkillLevel = currentSkillLevel;
	}

	public Integer getTargetSkillLevel() {
		return targetSkillLevel;
	}

	public void setTargetSkillLevel(Integer targetSkillLevel) {
		this.targetSkillLevel = targetSkillLevel;
	}

	public Boolean getIsActive() {
		return isActive;
	}

	public void setIsActive(Boolean isActive) {
		this.isActive = isActive;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
    
    
}