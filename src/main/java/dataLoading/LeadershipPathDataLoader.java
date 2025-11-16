package dataLoading;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import enums.LeadershipPath;
import enums.LeadershipSkill;
import model.LeadershipPathConfig;
import repository.LeadershipPathConfigRepository;

@Component
public class LeadershipPathDataLoader implements CommandLineRunner {

    @Autowired
    private LeadershipPathConfigRepository pathConfigRepository;

    @Override
    public void run(String... args) throws Exception {
        if (pathConfigRepository.count() == 0) {
            initializeLeadershipPaths();
        }
    }

    private void initializeLeadershipPaths() {
        // Communication Mastery
        LeadershipPathConfig communication = new LeadershipPathConfig();
        communication.setPath(LeadershipPath.PADRONANZA_COMUNICAZIONE);
        communication.setDisplayName("Communication Mastery");
        communication.setDescription("Enhance your communication skills for better team alignment and clarity");
      /*
        communication.setDailyQuestions(Arrays.asList(
            "How clearly did I communicate today?",
            "Did I actively listen to my team members?",
            "Was my feedback constructive and specific?"
        ));
        communication.setCoreSkills(Arrays.asList(
            LeadershipSkill.ASCOLTO_ATTIVO,
            LeadershipSkill.FORNITURA_FEEDBACK,
            LeadershipSkill.COMPETENZE_PRESENTAZIONE,
            LeadershipSkill.INTELLIGENZA_EMOTIVA
        ));
        */
        // Team Engagement
        LeadershipPathConfig teamEngagement = new LeadershipPathConfig();
        teamEngagement.setPath(LeadershipPath.ENGAGEMENT_TEAM);
        teamEngagement.setDisplayName("Team Engagement");
        teamEngagement.setDescription("Boost team motivation, participation and overall engagement");
       /* teamEngagement.setDailyQuestions(Arrays.asList(
            "Did I recognize team achievements today?",
            "How engaged was the team during meetings?",
            "What did I do to foster team collaboration?"
        ));
        teamEngagement.setCoreSkills(Arrays.asList(
            LeadershipSkill.MOTIVAZIONE,
            LeadershipSkill.INTELLIGENZA_EMOTIVA,
            LeadershipSkill.COACHING,
            LeadershipSkill.FORNITURA_FEEDBACK
        ));
*/
        // Strategic Thinking
        LeadershipPathConfig strategicThinking = new LeadershipPathConfig();
        strategicThinking.setPath(LeadershipPath.PENSIERO_STRATEGICO);
        strategicThinking.setDisplayName("Strategic Thinking");
        strategicThinking.setDescription("Develop long-term vision and strategic planning capabilities");
       /* strategicThinking.setDailyQuestions(Arrays.asList(
            "Did I consider long-term implications in today's decisions?",
            "How did I align daily tasks with strategic goals?",
            "What trends did I observe that might impact our strategy?"
        ));
        strategicThinking.setCoreSkills(Arrays.asList(
            LeadershipSkill.PIANIFICAZIONE_STRATEGICA,
            LeadershipSkill.PENSIERO_CRITICO,
            LeadershipSkill.PRESA_DECISIONI,
            LeadershipSkill.GESTIONE_CAMBIAMENTO
        ));
*/
        // Decision Making
        LeadershipPathConfig decisionMaking = new LeadershipPathConfig();
        decisionMaking.setPath(LeadershipPath.PRESA_DECISIONI);
        decisionMaking.setDisplayName("Decision Making");
        decisionMaking.setDescription("Improve your decision-making process for better outcomes");
     
        /*decisionMaking.setDailyQuestions(Arrays.asList(
            "How confident am I in today's decisions?",
            "Did I consider multiple perspectives before deciding?",
            "What data informed my key decisions today?"
        ));
        decisionMaking.setCoreSkills(Arrays.asList(
            LeadershipSkill.PRESA_DECISIONI,
            LeadershipSkill.PENSIERO_CRITICO,
            LeadershipSkill.ADATTABILITÀ,
            LeadershipSkill.RISOLUZIONE_CONFLITTI
        ));
*/
        // Time Leadership
        LeadershipPathConfig timeLeadership = new LeadershipPathConfig();
        timeLeadership.setPath(LeadershipPath.LEADERSHIP_TEMPO);
        timeLeadership.setDisplayName("Time Leadership");
        timeLeadership.setDescription("Master time management and prioritization for you and your team");
      /*  timeLeadership.setDailyQuestions(Arrays.asList(
            "Did I use my time effectively today?",
            "How well did I prioritize tasks?",
            "Did I help my team manage their time and priorities?"
        ));
        timeLeadership.setCoreSkills(Arrays.asList(
            LeadershipSkill.GESTIONE_TEMPO,
            LeadershipSkill.DELEGA,
            LeadershipSkill.PRESA_DECISIONI,
            LeadershipSkill.PENSIERO_CRITICO
        ));
*/
        // Conflict Resolution
        LeadershipPathConfig conflictResolution = new LeadershipPathConfig();
        conflictResolution.setPath(LeadershipPath.RISOLUZIONE_CONFLITTI);
        conflictResolution.setDisplayName("Conflict Resolution");
        conflictResolution.setDescription("Develop skills to effectively manage and resolve team conflicts");
      /*  conflictResolution.setDailyQuestions(Arrays.asList(
            "Did I address conflicts proactively today?",
            "How effectively did I mediate disagreements?",
            "What could I have done better in conflict situations?"
        ));
        conflictResolution.setCoreSkills(Arrays.asList(
            LeadershipSkill.RISOLUZIONE_CONFLITTI,
            LeadershipSkill.INTELLIGENZA_EMOTIVA,
            LeadershipSkill.ASCOLTO_ATTIVO,
            LeadershipSkill.FORNITURA_FEEDBACK
        ));
*/
        // Coaching Skills
        LeadershipPathConfig coachingSkills = new LeadershipPathConfig();
        coachingSkills.setPath(LeadershipPath.COMPETENZE_COACHING);
        coachingSkills.setDisplayName("Coaching Skills");
        coachingSkills.setDescription("Enhance your coaching abilities to develop team members");
      /*  coachingSkills.setDailyQuestions(Arrays.asList(
            "Did I coach any team members today?",
            "What questions did I ask to help others find solutions?",
            "How did I support my team's professional growth?"
        ));
        coachingSkills.setCoreSkills(Arrays.asList(
            LeadershipSkill.COACHING,
            LeadershipSkill.MENTORING,
            LeadershipSkill.FORNITURA_FEEDBACK,
            LeadershipSkill.ASCOLTO_ATTIVO
        ));
*/
        // Salva tutti i percorsi
        pathConfigRepository.saveAll(Arrays.asList(
            communication, teamEngagement, strategicThinking, 
            decisionMaking, timeLeadership, conflictResolution, coachingSkills
        ));
        
        System.out.println("Leadership paths initialized successfully!");
    }
}