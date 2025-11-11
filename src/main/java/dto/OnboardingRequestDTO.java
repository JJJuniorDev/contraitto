package dto;

import java.util.List;

import enums.LeadershipPath;
import enums.LeadershipRole;

public class OnboardingRequestDTO {

	    private String leadershipRole;
	    private Integer teamSize;
	    private String company;
	    private List<String> identifiedChallenges;
	    private String primaryLeadershipPath;
	    private String customGoal;
	    private Integer yearsOfExperience;
		
		public Integer getTeamSize() {
			return teamSize;
		}
		public void setTeamSize(Integer teamSize) {
			this.teamSize = teamSize;
		}
		public String getCompany() {
			return company;
		}
		public void setCompany(String company) {
			this.company = company;
		}
		public List<String> getIdentifiedChallenges() {
			return identifiedChallenges;
		}
		public void setIdentifiedChallenges(List<String> identifiedChallenges) {
			this.identifiedChallenges = identifiedChallenges;
		}
	
		public String getCustomGoal() {
			return customGoal;
		}
		public void setCustomGoal(String customGoal) {
			this.customGoal = customGoal;
		}
		public Integer getYearsOfExperience() {
			return yearsOfExperience;
		}
		public void setYearsOfExperience(Integer yearsOfExperience) {
			this.yearsOfExperience = yearsOfExperience;
		}
		public String getLeadershipRole() {
			return leadershipRole;
		}
		public void setLeadershipRole(String leadershipRole) {
			this.leadershipRole = leadershipRole;
		}
		public String getPrimaryLeadershipPath() {
			return primaryLeadershipPath;
		}
		public void setPrimaryLeadershipPath(String primaryLeadershipPath) {
			this.primaryLeadershipPath = primaryLeadershipPath;
		}
	  
		 // Aggiungi metodo per convertire in Enum
	    public LeadershipPath getPrimaryLeadershipPathAsEnum() {
	        try {
	            return LeadershipPath.valueOf(this.primaryLeadershipPath);
	        } catch (IllegalArgumentException e) {
	            // Gestisci valore non valido o fornisci default
	            return LeadershipPath.DEFAULT; // o un valore di default
	        }
	    }
	    
	    // Metodo per convertire leadershipRole
	    public LeadershipRole getLeadershipRoleAsEnum() {
	        try {
	            return LeadershipRole.valueOf(this.leadershipRole);
	        } catch (IllegalArgumentException e) {
	            return LeadershipRole.DEFAULT; // valore di default
	        }
	    }
	}