package model;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import enums.GoalCategory;
import enums.GoalStatus;
import enums.LeadershipPath;

import java.time.LocalDate;
import java.time.LocalDateTime;


@Entity
@Table(name = "leadership_goals", schema = "leadership")
public class LeadershipGoal {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    @Column(nullable = false)
    private String title;
    
    @Column(length = 1000)
    private String description;
    
    @Enumerated(EnumType.STRING)
    private GoalCategory category;
    
    @Enumerated(EnumType.STRING)
    private GoalStatus status;
    
    private LocalDate startDate;
    private LocalDate targetDate;
    private LocalDate completedDate;
    
    // Metriche di progresso
    private Integer currentProgress; // 0-100
    private String progressNotes;
    
    @CreationTimestamp
    private LocalDateTime createdAt;
    
    @UpdateTimestamp
    private LocalDateTime updatedAt;
    
    @Enumerated(EnumType.STRING)
    private LeadershipPath leadershipPath;
    
    private Integer currentDay;
    
    private LocalDate journeyStartDate;
    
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

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public GoalCategory getCategory() {
		return category;
	}

	public void setCategory(GoalCategory category) {
		this.category = category;
	}

	public GoalStatus getStatus() {
		return status;
	}

	public void setStatus(GoalStatus status) {
		this.status = status;
	}

	public LocalDate getStartDate() {
		return startDate;
	}

	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}

	public LocalDate getTargetDate() {
		return targetDate;
	}

	public void setTargetDate(LocalDate targetDate) {
		this.targetDate = targetDate;
	}

	public LocalDate getCompletedDate() {
		return completedDate;
	}

	public void setCompletedDate(LocalDate completedDate) {
		this.completedDate = completedDate;
	}

	public Integer getCurrentProgress() {
		return currentProgress;
	}

	public void setCurrentProgress(Integer currentProgress) {
		this.currentProgress = currentProgress;
	}

	public String getProgressNotes() {
		return progressNotes;
	}

	public void setProgressNotes(String progressNotes) {
		this.progressNotes = progressNotes;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}

	public LeadershipPath getLeadershipPath() {
		return leadershipPath;
	}

	public void setLeadershipPath(LeadershipPath leadershipPath) {
		this.leadershipPath = leadershipPath;
	}

	public Integer getCurrentDay() {
		return currentDay;
	}

	public void setCurrentDay(Integer currentDay) {
		this.currentDay = currentDay;
	}

	public LocalDate getJourneyStartDate() {
		return journeyStartDate;
	}

	public void setJourneyStartDate(LocalDate journeyStartDate) {
		this.journeyStartDate = journeyStartDate;
	}
    
    
}