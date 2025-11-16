package dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class LeadershipGoalDTO {
    private String id;
    private String userId; // Riferimento all'utente come stringa
    private String title;
    private String description;
    private String category; // Enum come stringa
    private String status; // Enum come stringa
    private LocalDate startDate;
    private LocalDate targetDate;
    private LocalDate completedDate;
    private Integer currentProgress; // 0-100 - mantieni Integer per Angular
    private String progressNotes;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String leadershipPath;
    private List<GoalRelatedTaskDTO> tasks;
    private Integer currentDay;
    private LocalDate journeyStartDate;
    // Costruttori
    public LeadershipGoalDTO() {}

    public LeadershipGoalDTO(String id, String userId, String title, String description, 
                            String category, String status, LocalDate startDate, 
                            LocalDate targetDate, LocalDate completedDate, 
                            Integer currentProgress, String progressNotes, 
                            LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.userId = userId;
        this.title = title;
        this.description = description;
        this.category = category;
        this.status = status;
        this.startDate = startDate;
        this.targetDate = targetDate;
        this.completedDate = completedDate;
        this.currentProgress = currentProgress;
        this.progressNotes = progressNotes;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    // Getter e Setter
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }

    public LocalDate getTargetDate() { return targetDate; }
    public void setTargetDate(LocalDate targetDate) { this.targetDate = targetDate; }

    public LocalDate getCompletedDate() { return completedDate; }
    public void setCompletedDate(LocalDate completedDate) { this.completedDate = completedDate; }

    public Integer getCurrentProgress() { return currentProgress; }
    public void setCurrentProgress(Integer currentProgress) { this.currentProgress = currentProgress; }

    public String getProgressNotes() { return progressNotes; }
    public void setProgressNotes(String progressNotes) { this.progressNotes = progressNotes; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

	public String getLeadershipPath() {
		return leadershipPath;
	}

	public void setLeadershipPath(String leadershipPath) {
		this.leadershipPath = leadershipPath;
	}

	public List<GoalRelatedTaskDTO> getTasks() {
		return tasks;
	}

	public void setTasks(List<GoalRelatedTaskDTO> tasks) {
		this.tasks = tasks;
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