package dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class GoalRelatedTaskDTO {
	   private String id;
	    private String goalId;
	    private String title;
	    private String description;
	    private String taskType;    // TaskType enum
	    private String status;      // TaskStatus enum
	    private String relatedSkill; // LeadershipSkill enum
	    private Integer estimatedMinutes;
	    private Integer points;
	    private LocalDate dueDate;
	    private LocalDate completedDate;
	    private LocalDateTime createdAt;
		public String getId() {
			return id;
		}
		public void setId(String id) {
			this.id = id;
		}
		public String getGoalId() {
			return goalId;
		}
		public void setGoalId(String goalId) {
			this.goalId = goalId;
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
		public String getTaskType() {
			return taskType;
		}
		public void setTaskType(String taskType) {
			this.taskType = taskType;
		}
		public String getStatus() {
			return status;
		}
		public void setStatus(String status) {
			this.status = status;
		}
		public String getRelatedSkill() {
			return relatedSkill;
		}
		public void setRelatedSkill(String relatedSkill) {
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
		public LocalDate getDueDate() {
			return dueDate;
		}
		public void setDueDate(LocalDate dueDate) {
			this.dueDate = dueDate;
		}
		public LocalDate getCompletedDate() {
			return completedDate;
		}
		public void setCompletedDate(LocalDate completedDate) {
			this.completedDate = completedDate;
		}
		public LocalDateTime getCreatedAt() {
			return createdAt;
		}
		public void setCreatedAt(LocalDateTime createdAt) {
			this.createdAt = createdAt;
		}
	    
	    
}
