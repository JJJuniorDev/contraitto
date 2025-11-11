package model;


import jakarta.persistence.*;

import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "weekly_reflections", schema = "leadership")
public class WeeklyReflection {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    @Column(nullable = false)
    private LocalDate weekStartDate;
    
    private LocalDate weekEndDate;
    
    // Domande settimanali
    @Column(length = 2000)
    private String biggestAchievement;
    
    @Column(length = 2000)
    private String keyChallenge;
    
    @Column(length = 2000)
    private String lessonLearned;
    
    @Column(length = 2000)
    private String nextWeekFocus;
    
    // Punteggi settimanali (1-10)
    private Integer productivityScore;
    private Integer teamSatisfactionScore;
    private Integer personalGrowthScore;
    private Integer workLifeBalanceScore;
    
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

	public LocalDate getWeekStartDate() {
		return weekStartDate;
	}

	public void setWeekStartDate(LocalDate weekStartDate) {
		this.weekStartDate = weekStartDate;
	}

	public LocalDate getWeekEndDate() {
		return weekEndDate;
	}

	public void setWeekEndDate(LocalDate weekEndDate) {
		this.weekEndDate = weekEndDate;
	}

	public String getBiggestAchievement() {
		return biggestAchievement;
	}

	public void setBiggestAchievement(String biggestAchievement) {
		this.biggestAchievement = biggestAchievement;
	}

	public String getKeyChallenge() {
		return keyChallenge;
	}

	public void setKeyChallenge(String keyChallenge) {
		this.keyChallenge = keyChallenge;
	}

	public String getLessonLearned() {
		return lessonLearned;
	}

	public void setLessonLearned(String lessonLearned) {
		this.lessonLearned = lessonLearned;
	}

	public String getNextWeekFocus() {
		return nextWeekFocus;
	}

	public void setNextWeekFocus(String nextWeekFocus) {
		this.nextWeekFocus = nextWeekFocus;
	}

	public Integer getProductivityScore() {
		return productivityScore;
	}

	public void setProductivityScore(Integer productivityScore) {
		this.productivityScore = productivityScore;
	}

	public Integer getTeamSatisfactionScore() {
		return teamSatisfactionScore;
	}

	public void setTeamSatisfactionScore(Integer teamSatisfactionScore) {
		this.teamSatisfactionScore = teamSatisfactionScore;
	}

	public Integer getPersonalGrowthScore() {
		return personalGrowthScore;
	}

	public void setPersonalGrowthScore(Integer personalGrowthScore) {
		this.personalGrowthScore = personalGrowthScore;
	}

	public Integer getWorkLifeBalanceScore() {
		return workLifeBalanceScore;
	}

	public void setWorkLifeBalanceScore(Integer workLifeBalanceScore) {
		this.workLifeBalanceScore = workLifeBalanceScore;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
    
    
}