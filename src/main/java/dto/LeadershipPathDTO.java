package dto;

import java.util.List;

import enums.LeadershipPath;
import enums.LeadershipSkill;

public class LeadershipPathDTO {
    private LeadershipPath path;
    private String displayName;
    private String description;
    private List<String> dailyQuestions;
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