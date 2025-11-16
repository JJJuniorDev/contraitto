package dto;

import java.util.List;

import enums.LeadershipPath;
import enums.LeadershipSkill;

public class LeadershipPathDTO {
    private LeadershipPath path;
    private String displayName;
    private String description;
  //  private List<String> dailyQuestions;
  //  private List<LeadershipSkill> coreSkills;
 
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

}