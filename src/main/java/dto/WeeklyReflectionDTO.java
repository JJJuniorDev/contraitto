package dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class WeeklyReflectionDTO {
    private String id;
    private String userId; // Riferimento all'utente come stringa
    private LocalDate weekStartDate;
    private LocalDate weekEndDate;
    private String biggestAchievement;
    private String keyChallenge;
    private String lessonLearned;
    private String nextWeekFocus;
    private Integer productivityScore; // 1-10 - mantieni Integer per Angular
    private Integer teamSatisfactionScore; // 1-10 - mantieni Integer per Angular
    private Integer personalGrowthScore; // 1-10 - mantieni Integer per Angular
    private Integer workLifeBalanceScore; // 1-10 - mantieni Integer per Angular
    private LocalDateTime createdAt;

    // Costruttori
    public WeeklyReflectionDTO() {}

    public WeeklyReflectionDTO(String id, String userId, LocalDate weekStartDate, 
                              LocalDate weekEndDate, String biggestAchievement, 
                              String keyChallenge, String lessonLearned, 
                              String nextWeekFocus, Integer productivityScore, 
                              Integer teamSatisfactionScore, Integer personalGrowthScore, 
                              Integer workLifeBalanceScore, LocalDateTime createdAt) {
        this.id = id;
        this.userId = userId;
        this.weekStartDate = weekStartDate;
        this.weekEndDate = weekEndDate;
        this.biggestAchievement = biggestAchievement;
        this.keyChallenge = keyChallenge;
        this.lessonLearned = lessonLearned;
        this.nextWeekFocus = nextWeekFocus;
        this.productivityScore = productivityScore;
        this.teamSatisfactionScore = teamSatisfactionScore;
        this.personalGrowthScore = personalGrowthScore;
        this.workLifeBalanceScore = workLifeBalanceScore;
        this.createdAt = createdAt;
    }

    // Getter e Setter
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public LocalDate getWeekStartDate() { return weekStartDate; }
    public void setWeekStartDate(LocalDate weekStartDate) { this.weekStartDate = weekStartDate; }

    public LocalDate getWeekEndDate() { return weekEndDate; }
    public void setWeekEndDate(LocalDate weekEndDate) { this.weekEndDate = weekEndDate; }

    public String getBiggestAchievement() { return biggestAchievement; }
    public void setBiggestAchievement(String biggestAchievement) { this.biggestAchievement = biggestAchievement; }

    public String getKeyChallenge() { return keyChallenge; }
    public void setKeyChallenge(String keyChallenge) { this.keyChallenge = keyChallenge; }

    public String getLessonLearned() { return lessonLearned; }
    public void setLessonLearned(String lessonLearned) { this.lessonLearned = lessonLearned; }

    public String getNextWeekFocus() { return nextWeekFocus; }
    public void setNextWeekFocus(String nextWeekFocus) { this.nextWeekFocus = nextWeekFocus; }

    public Integer getProductivityScore() { return productivityScore; }
    public void setProductivityScore(Integer productivityScore) { this.productivityScore = productivityScore; }

    public Integer getTeamSatisfactionScore() { return teamSatisfactionScore; }
    public void setTeamSatisfactionScore(Integer teamSatisfactionScore) { this.teamSatisfactionScore = teamSatisfactionScore; }

    public Integer getPersonalGrowthScore() { return personalGrowthScore; }
    public void setPersonalGrowthScore(Integer personalGrowthScore) { this.personalGrowthScore = personalGrowthScore; }

    public Integer getWorkLifeBalanceScore() { return workLifeBalanceScore; }
    public void setWorkLifeBalanceScore(Integer workLifeBalanceScore) { this.workLifeBalanceScore = workLifeBalanceScore; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}