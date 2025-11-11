package model;

import jakarta.persistence.*;

import org.hibernate.annotations.CreationTimestamp;

import enums.DailyMood;
import enums.GoalCategory;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "daily_pulses", schema = "leadership")
public class DailyPulse {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    @Column(nullable = false)
    private LocalDate pulseDate;
    
    // Domande riflessive
    @Column(name = "what_i_learned", length = 1000)
    private String whatILearned;
    
    @Column(name = "how_i_inspired", length = 1000)
    private String howIInspired;
    
    @Column(length = 1000)
    private String whereToImprove;
    
    // Metriche emotive (1-10)
    private Integer energyLevel;
    private Integer focusLevel;
    private Integer teamConnectionLevel;
    
    // Mood del giorno
    @Enumerated(EnumType.STRING)
    private DailyMood dailyMood;
    
    @Enumerated(EnumType.STRING)
    private GoalCategory goalCategory;
    
    // Tags per categorizzazione
    @ElementCollection
    @CollectionTable(name = "pulse_tags", joinColumns = @JoinColumn(name = "pulse_id"))
    @Column(name = "tag")
    private Set<String> tags = new HashSet<>();
    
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

	public DailyMood getDailyMood() {
		return dailyMood;
	}

	public void setDailyMood(DailyMood dailyMood) {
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

	public GoalCategory getGoalCategory() {
		return goalCategory;
	}

	public void setGoalCategory(GoalCategory goalCategory) {
		this.goalCategory = goalCategory;
	}
    
    
}
