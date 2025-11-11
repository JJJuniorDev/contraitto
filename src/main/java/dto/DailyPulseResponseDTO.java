package dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class DailyPulseResponseDTO {
    private String id;
    private String userId;
    private String questionId;  // Riferimento alla domanda
    private LocalDate pulseDate;
    
    // RISPOSTE
    private String whatILearnedResponse;
    private String howIInspiredResponse;
    private String whereToImproveResponse;
    
    // Metriche
    private Integer energyLevel;
    private Integer focusLevel;
    private Integer teamConnectionLevel;
    private String dailyMood;
    
    // Info della domanda (per comodità nel frontend)
    private String goalCategory;
    private String questionWhatILearned;
    private String questionHowIInspired;
    private String questionWhereToImprove;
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
	public String getQuestionId() {
		return questionId;
	}
	public void setQuestionId(String questionId) {
		this.questionId = questionId;
	}
	public LocalDate getPulseDate() {
		return pulseDate;
	}
	public void setPulseDate(LocalDate pulseDate) {
		this.pulseDate = pulseDate;
	}
	public String getWhatILearnedResponse() {
		return whatILearnedResponse;
	}
	public void setWhatILearnedResponse(String whatILearnedResponse) {
		this.whatILearnedResponse = whatILearnedResponse;
	}
	public String getHowIInspiredResponse() {
		return howIInspiredResponse;
	}
	public void setHowIInspiredResponse(String howIInspiredResponse) {
		this.howIInspiredResponse = howIInspiredResponse;
	}
	public String getWhereToImproveResponse() {
		return whereToImproveResponse;
	}
	public void setWhereToImproveResponse(String whereToImproveResponse) {
		this.whereToImproveResponse = whereToImproveResponse;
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
	public String getGoalCategory() {
		return goalCategory;
	}
	public void setGoalCategory(String goalCategory) {
		this.goalCategory = goalCategory;
	}
	public String getQuestionWhatILearned() {
		return questionWhatILearned;
	}
	public void setQuestionWhatILearned(String questionWhatILearned) {
		this.questionWhatILearned = questionWhatILearned;
	}
	public String getQuestionHowIInspired() {
		return questionHowIInspired;
	}
	public void setQuestionHowIInspired(String questionHowIInspired) {
		this.questionHowIInspired = questionHowIInspired;
	}
	public String getQuestionWhereToImprove() {
		return questionWhereToImprove;
	}
	public void setQuestionWhereToImprove(String questionWhereToImprove) {
		this.questionWhereToImprove = questionWhereToImprove;
	}
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
    
    
}