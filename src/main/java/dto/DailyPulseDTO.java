package dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

public class DailyPulseDTO {
    private String id;
    private String userId; // Riferimento all'utente
    private LocalDate pulseDate;
    private String whatILearned;
    private String howIInspired;
    private String whereToImprove;
    private Integer energyLevel;
    private Integer focusLevel;
    private Integer teamConnectionLevel;
    private String dailyMood;
    private String goalCategory;
    private Set<String> tags = new HashSet<>();
    private LocalDateTime createdAt;
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	public LocalDate getPulseDate() {
		return pulseDate;
	}
	public void setPulseDate(LocalDate pulseDate) {
		this.pulseDate = pulseDate;
	}
	public String getWhatILearned() {
		return whatILearned;
	}
	public void setWhatILearned(String whatILearned) {
		this.whatILearned = whatILearned;
	}
	public String getHowIInspired() {
		return howIInspired;
	}
	public void setHowIInspired(String howIInspired) {
		this.howIInspired = howIInspired;
	}
	public String getWhereToImprove() {
		return whereToImprove;
	}
	public void setWhereToImprove(String whereToImprove) {
		this.whereToImprove = whereToImprove;
	}
	public Integer getEnergyLevel() {
		return energyLevel;
	}
	public void setEnergyLevel(Integer energyLevel) {
		this.energyLevel = energyLevel;
	}
	public Integer getFocusLevel() {
		return focusLevel;
	}
	public void setFocusLevel(Integer focusLevel) {
		this.focusLevel = focusLevel;
	}
	public Integer getTeamConnectionLevel() {
		return teamConnectionLevel;
	}
	public void setTeamConnectionLevel(Integer teamConnectionLevel) {
		this.teamConnectionLevel = teamConnectionLevel;
	}
	public String getDailyMood() {
		return dailyMood;
	}
	public void setDailyMood(String dailyMood) {
		this.dailyMood = dailyMood;
	}
	public Set<String> getTags() {
		return tags;
	}
	public void setTags(Set<String> tags) {
		this.tags = tags;
	}
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
	public String getGoalCategory() {
		return goalCategory;
	}
	public void setGoalCategory(String goalCategory) {
		this.goalCategory = goalCategory;
	}
	
	
}
    
    