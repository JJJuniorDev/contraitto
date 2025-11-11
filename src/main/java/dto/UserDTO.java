package dto;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import enums.LeadershipFocusArea;
import enums.LeadershipRole;
import model.DailyPulse;

public class UserDTO {
    private String id;
    private String email;
    private String plan;
    private String firstName;
    private String lastName;
    private LeadershipFocusArea primaryFocus;
    private LeadershipRole leadershipRole;
    private String company;
    private Integer teamSize;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Boolean active;
    private List <DailyPulseDTO> dailypulses = new ArrayList<>();
    private List <WeeklyReflectionDTO> weeklyReflections = new ArrayList<>();
    private List <LeadershipGoalDTO> leadershipGoals = new ArrayList<>();
    private List <ImprovementAreaDTO> improvementAreas = new ArrayList<>();
    private Boolean questionnaireCompleted=false;
    private String stripeCustomerId;
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPlan() {
		return plan;
	}
	public void setPlan(String plan) {
		this.plan = plan;
	}
	public String getFirstName() {
		return firstName;
	}
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	public String getLastName() {
		return lastName;
	}
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	public LeadershipFocusArea getPrimaryFocus() {
		return primaryFocus;
	}
	public void setPrimaryFocus(LeadershipFocusArea leadershipFocusArea) {
		this.primaryFocus = leadershipFocusArea;
	}
	public LeadershipRole getLeadershipRole() {
		return leadershipRole;
	}
	public void setLeadershipRole(LeadershipRole leadershipRole2) {
		this.leadershipRole = leadershipRole2;
	}
	public String getCompany() {
		return company;
	}
	public void setCompany(String company) {
		this.company = company;
	}
	public Integer getTeamSize() {
		return teamSize;
	}
	public void setTeamSize(Integer teamSize) {
		this.teamSize = teamSize;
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
	public Boolean getActive() {
		return active;
	}
	public void setActive(Boolean active) {
		this.active = active;
	}
	public List<DailyPulseDTO> getDailypulses() {
		return dailypulses;
	}
	public void setDailypulses(List<DailyPulseDTO> dailypulses) {
		this.dailypulses = dailypulses;
	}
	public List<WeeklyReflectionDTO> getWeeklyReflections() {
		return weeklyReflections;
	}
	public void setWeeklyReflections(List<WeeklyReflectionDTO> weeklyReflections) {
		this.weeklyReflections = weeklyReflections;
	}
	public List<LeadershipGoalDTO> getLeadershipGoals() {
		return leadershipGoals;
	}
	public void setLeadershipGoals(List<LeadershipGoalDTO> leadershipGoals) {
		this.leadershipGoals = leadershipGoals;
	}
	public List<ImprovementAreaDTO> getImprovementAreas() {
		return improvementAreas;
	}
	public void setImprovementAreas(List<ImprovementAreaDTO> improvementAreas) {
		this.improvementAreas = improvementAreas;
	}
	public String getStripeCustomerId() {
		return stripeCustomerId;
	}
	public void setStripeCustomerId(String stripeCustomerId) {
		this.stripeCustomerId = stripeCustomerId;
	}
	public Boolean getQuestionnaireCompleted() {
		return questionnaireCompleted;
	}
	public void setQuestionnaireCompleted(Boolean questionnaireCompleted) {
		this.questionnaireCompleted = questionnaireCompleted;
	}


}