package model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import enums.LeadershipFocusArea;
import enums.LeadershipPath;
import enums.LeadershipRole;
import jakarta.persistence.CascadeType;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "users", schema = "leadership")
public class User {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String passwordHash;
    
    private String firstName;
    private String lastName;
    
    @Column(nullable = false)
    private String plan="FREE";
    
    @Enumerated(EnumType.STRING)
    private LeadershipFocusArea primaryFocus;

    @Enumerated(EnumType.STRING)
    private LeadershipRole leadershipRole;
    
    private String company;
    private Integer teamSize;
    
    private LocalDateTime createdAt = LocalDateTime.now();
    private LocalDateTime updatedAt = LocalDateTime.now();
   
    @Column(nullable = false)
    private Boolean active = true;

    // Relazioni
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<DailyPulse> dailyPulses = new ArrayList<>();
    
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<WeeklyReflection> weeklyReflections = new ArrayList<>();
    
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<LeadershipGoal> leadershipGoals = new ArrayList<>();
    
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<ImprovementArea> improvementAreas = new ArrayList<>();
    
    private String stripeCustomerId; // Per i pagamenti

    @Column(nullable = false)
    private Boolean questionnaireCompleted = false;
    
    @Enumerated(EnumType.STRING)
    private LeadershipPath primaryLeadershipPath;
    
    @ElementCollection
    @CollectionTable(name = "user_leadership_challenges", schema = "leadership")
    private List<String> identifiedChallenges = new ArrayList<>();
    
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}


	public String getPasswordHash() {
		return passwordHash;
	}

	public void setPasswordHash(String passwordHash) {
		this.passwordHash = passwordHash;
	}

	public String getPlan() {
		return plan;
	}

	public void setPlan(String plan) {
		this.plan = plan;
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

	public String getStripeCustomerId() {
		return stripeCustomerId;
	}

	public void setStripeCustomerId(String stripeCustomerId) {
		this.stripeCustomerId = stripeCustomerId;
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

	public void setPrimaryFocus(LeadershipFocusArea primaryFocus) {
		this.primaryFocus = primaryFocus;
	}

	public LeadershipRole getLeadershipRole() {
		return leadershipRole;
	}

	public void setLeadershipRole(LeadershipRole string) {
		this.leadershipRole = string;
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

	public List<DailyPulse> getDailyPulses() {
		return dailyPulses;
	}

	public void setDailyPulses(List<DailyPulse> dailyPulses) {
		this.dailyPulses = dailyPulses;
	}

	public List<WeeklyReflection> getWeeklyReflections() {
		return weeklyReflections;
	}

	public void setWeeklyReflections(List<WeeklyReflection> weeklyReflections) {
		this.weeklyReflections = weeklyReflections;
	}

	public List<LeadershipGoal> getLeadershipGoals() {
		return leadershipGoals;
	}

	public void setLeadershipGoals(List<LeadershipGoal> leadershipGoals) {
		this.leadershipGoals = leadershipGoals;
	}

	public List<ImprovementArea> getImprovementAreas() {
		return improvementAreas;
	}

	public void setImprovementAreas(List<ImprovementArea> improvementAreas) {
		this.improvementAreas = improvementAreas;
	}

	public Boolean getQuestionnaireCompleted() {
		return questionnaireCompleted;
	}

	public void setQuestionnaireCompleted(Boolean questionnaireCompleted) {
		this.questionnaireCompleted = questionnaireCompleted;
	}

	public LeadershipPath getPrimaryLeadershipPath() {
		return primaryLeadershipPath;
	}

	public void setPrimaryLeadershipPath(LeadershipPath primaryLeadershipPath) {
		this.primaryLeadershipPath = primaryLeadershipPath;
	}

	public List<String> getIdentifiedChallenges() {
		return identifiedChallenges;
	}

	public void setIdentifiedChallenges(List<String> identifiedChallenges) {
		this.identifiedChallenges = identifiedChallenges;
	}

	

}
