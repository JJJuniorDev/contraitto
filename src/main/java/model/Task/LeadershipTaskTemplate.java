package model.Task;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import enums.LeadershipPath;
import enums.LeadershipSkill;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "leadership_task_templates", schema = "leadership")
public class LeadershipTaskTemplate {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private LeadershipPath leadershipPath;
    
    @Column(nullable = false)
    private String title;
    
    @Column(length = 1000)
    private String description;
    
    @Column(nullable = false)
    private Integer dayNumber; // 1-90
    
    @Column(nullable = false)
    private String phase; // "FONDAMENTALI", "APPLICAZIONE", "MAESTRIA"
    
    @Enumerated(EnumType.STRING)
    private LeadershipSkill relatedSkill;
    
    private Integer estimatedMinutes;
    private Integer points;
    
    @CreationTimestamp
    private LocalDateTime createdAt;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public LeadershipPath getLeadershipPath() {
		return leadershipPath;
	}

	public void setLeadershipPath(LeadershipPath leadershipPath) {
		this.leadershipPath = leadershipPath;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Integer getDayNumber() {
		return dayNumber;
	}

	public void setDayNumber(Integer dayNumber) {
		this.dayNumber = dayNumber;
	}

	public String getPhase() {
		return phase;
	}

	public void setPhase(String phase) {
		this.phase = phase;
	}

	public LeadershipSkill getRelatedSkill() {
		return relatedSkill;
	}

	public void setRelatedSkill(LeadershipSkill relatedSkill) {
		this.relatedSkill = relatedSkill;
	}

	public Integer getEstimatedMinutes() {
		return estimatedMinutes;
	}

	public void setEstimatedMinutes(Integer estimatedMinutes) {
		this.estimatedMinutes = estimatedMinutes;
	}

	public Integer getPoints() {
		return points;
	}

	public void setPoints(Integer points) {
		this.points = points;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
    
    // getter e setter...
    
    
}