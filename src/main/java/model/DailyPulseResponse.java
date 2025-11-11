package model;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import enums.DailyMood;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "daily_pulse_responses")
public class DailyPulseResponse {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
    
    @ManyToOne
    @JoinColumn(name = "question_id")
    private DailyPulse question;
    
    private LocalDate pulseDate;
    
    // RISPOSTE
    @Column(name = "what_i_learned_response", columnDefinition = "TEXT")
    private String whatILearnedResponse;
    
    @Column(name = "how_i_inspired_response", columnDefinition = "TEXT")
    private String howIInspiredResponse;
    
    @Column(name = "where_to_improve_response", columnDefinition = "TEXT")
    private String whereToImproveResponse;
    
    // Metriche
    @Column(name = "energy_level")
    private Integer energyLevel;
    
    @Column(name = "focus_level")
    private Integer focusLevel;
    
    @Column(name = "team_connection_level")
    private Integer teamConnectionLevel;
    
    @Enumerated(EnumType.STRING)
    private DailyMood dailyMood;
    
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

	public DailyPulse getQuestion() {
		return question;
	}

	public void setQuestion(DailyPulse question) {
		this.question = question;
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

	public DailyMood getDailyMood() {
		return dailyMood;
	}

	public void setDailyMood(DailyMood dailyMood) {
		this.dailyMood = dailyMood;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
    
    
}