package model;

import java.util.List;

import enums.LeadershipPath;
import enums.LeadershipSkill;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "leadership_paths", schema = "leadership")
public class LeadershipPathConfig {
    @Id
    @Enumerated(EnumType.STRING)
    private LeadershipPath path;
    
    private String displayName;
    private String description;
    
    @ElementCollection
    @CollectionTable(name = "path_daily_questions", schema = "leadership")
    @Column(name = "question", length = 500)
    private List<String> dailyQuestions;
    
    @ElementCollection
    @CollectionTable(name = "path_skills", schema = "leadership")
    @Enumerated(EnumType.STRING)
    private List<LeadershipSkill> coreSkills;

	public LeadershipPath getPath() {
		return path;
	}

	public void setPath(LeadershipPath path) {
		this.path = path;
	}

	public String getDisplayName() {
		return displayName;
	}

	public void setDisplayName(String displayName) {
		this.displayName = displayName;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	

	public List<String> getDailyQuestions() {
		return dailyQuestions;
	}

	public void setDailyQuestions(List<String> dailyQuestions) {
		this.dailyQuestions = dailyQuestions;
	}

	public List<LeadershipSkill> getCoreSkills() {
		return coreSkills;
	}

	public void setCoreSkills(List<LeadershipSkill> coreSkills) {
		this.coreSkills = coreSkills;
	}
    
  
    
    
}