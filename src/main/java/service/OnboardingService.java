package service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import dto.LeadershipPathDTO;
import dto.OnboardingRequestDTO;
import enums.GoalCategory;
import enums.GoalStatus;
import enums.LeadershipPath;
import enums.LeadershipRole;
import enums.LeadershipSkill;
import jakarta.transaction.Transactional;
import model.ImprovementArea;
import model.LeadershipGoal;
import model.LeadershipPathConfig;
import model.User;
import repository.ImprovementAreaRepository;
import repository.LeadershipGoalRepository;
import repository.LeadershipPathConfigRepository;
import repository.UserRepository;

@Service
@Transactional
public class OnboardingService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private LeadershipGoalRepository goalRepository; 

    @Autowired
    private ImprovementAreaRepository improvementAreaRepository;

    @Autowired
    private LeadershipPathConfigRepository pathConfigRepository;

    public User completeOnboarding(Long userId, OnboardingRequestDTO request) {
        User user = userRepository.findById(userId)
                .orElseThrow();
        // Converti stringa in enum prima di salvare
        LeadershipPath leadershipPath = request.getPrimaryLeadershipPathAsEnum();
        LeadershipRole leadershipRole = request.getLeadershipRoleAsEnum();
        // Aggiorna i campi dell'utente
        user.setLeadershipRole(leadershipRole);
        user.setTeamSize(request.getTeamSize());
        user.setCompany(request.getCompany());
        user.setIdentifiedChallenges(request.getIdentifiedChallenges());
        user.setPrimaryLeadershipPath(leadershipPath);
        user.setQuestionnaireCompleted(true);
        user.setUpdatedAt(LocalDateTime.now());
        
        user = userRepository.save(user);

        // Crea obiettivi e aree di miglioramento iniziali
        createInitialLeadershipData(user, leadershipPath, request);

        return user;
    }

    private void createInitialLeadershipData(User user,  LeadershipPath leadershipPath, OnboardingRequestDTO request) {
        // Crea goal principale basato sul percorso scelto
        LeadershipGoal mainGoal = new LeadershipGoal();
        mainGoal.setUser(user);
        mainGoal.setTitle("Master " + request.getPrimaryLeadershipPath());
        mainGoal.setDescription(generateGoalDescription(request));
        mainGoal.setCategory(GoalCategory.SVILUPPO_COMPETENZE);
        mainGoal.setStatus(GoalStatus.ATTIVO);
        mainGoal.setStartDate(LocalDate.now());
        mainGoal.setTargetDate(LocalDate.now().plusMonths(3));
        mainGoal.setCurrentProgress(0);
        mainGoal.setLeadershipPath(leadershipPath);
        goalRepository.save(mainGoal);
        // Crea improvement areas - SE il percorso esiste nel DB
        try { 
        	 // Ora puoi usare l'enum per la ricerca
            LeadershipPathConfig pathConfig = pathConfigRepository.findById(leadershipPath)
                .orElseThrow();
            
      /*  for (LeadershipSkill skill : pathConfig.getCoreSkills()) {
            ImprovementArea area = new ImprovementArea();
            area.setUser(user);
            area.setTitle("Migliora " + skill.name());
            area.setSkill(skill);
            area.setDescription("Sviluppa la competenza in " + skill.name() + " come parte del tuo percorso");
            area.setCurrentSkillLevel(3); // Livello iniziale
            area.setTargetSkillLevel(8);  // Livello target
            area.setIsActive(true);
            
            improvementAreaRepository.save(area);
        }*/
        }
        catch (Exception e) {
           System.out.println(e);
        }
    }
    
    private String generateGoalDescription(OnboardingRequestDTO request) {
        return String.format("Focus sul miglioramento delle competenze in %s. Sfide identificate: %s", 
            request.getPrimaryLeadershipPathAsEnum().name(),
            String.join(", ", request.getIdentifiedChallenges()));
    }
    
    public List<LeadershipPathDTO> getAvailablePaths() {
    	 try {
        return pathConfigRepository.findAll().stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    	 }
    	 catch (Exception e) {
    		 e.printStackTrace(); 
    		return null;
    	 }
    }
    
    private LeadershipPathDTO convertToDTO(LeadershipPathConfig config) {
        LeadershipPathDTO dto = new LeadershipPathDTO();
        dto.setPath(config.getPath());
        dto.setDisplayName(config.getDisplayName());
        dto.setDescription(config.getDescription());
     //   dto.setCoreSkills(config.getCoreSkills());
      //  dto.setDailyQuestions(config.getDailyQuestions()); 
        
        return dto;
    }
}