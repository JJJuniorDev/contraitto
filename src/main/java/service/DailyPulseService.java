package service;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import dto.DailyPulseDTO;
import dto.DailyPulseResponseDTO;
import enums.DailyMood;
import enums.GoalCategory;
import jakarta.annotation.PostConstruct;
import jakarta.transaction.Transactional;
import mapper.DailyPulseResponseMapper;
import model.DailyPulse;
import model.DailyPulseResponse;
import model.LeadershipGoal;
import model.User;
import repository.DailyPulseRepository;
import repository.DailyPulseResponseRepository;
import repository.LeadershipGoalRepository;
import repository.UserRepository;

@Service
@Transactional
public class DailyPulseService {
    
    @Autowired
    private DailyPulseRepository pulseRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private LeadershipGoalRepository goalRepository;
    
    @Autowired 
    private DailyPulseResponseRepository responseRepository;
   
    public List<DailyPulseDTO> getRandomPulsesForUser(Long userId, int count) {
    	  System.out.println("🔍 [DEBUG] Getting pulses for user: " + userId);
    	    
    	    GoalCategory userCategory = getActiveGoalCategory(userId);
    	    System.out.println("🎯 [DEBUG] User category: " + userCategory);
    	    
    	    List<DailyPulseDTO> pulses = getRandomPulsesByCategory(userCategory, count);
    	    System.out.println("📊 [DEBUG] Found " + pulses.size() + " pulses");
    	    
    	    if (!pulses.isEmpty()) {
    	        System.out.println("📝 [DEBUG] First pulse details:");
    	        System.out.println("   - WhatILearned: " + pulses.get(0).getWhatILearned());
    	        System.out.println("   - HowIInspired: " + pulses.get(0).getHowIInspired()); 
    	        System.out.println("   - WhereToImprove: " + pulses.get(0).getWhereToImprove());
    	    }
    	        return getRandomPulsesByCategory(userCategory, count);
    }
    
    // Ottieni pulse per categoria specifica
    public List<DailyPulseDTO> getRandomPulsesByCategory(GoalCategory category, int count) {
        // Usa il metodo nativo query che abbiamo definito nel repository
        List<DailyPulse> pulses = pulseRepository.findRandomByGoalCategory(category.name(), count);
        
        return pulses.stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
 // Salva una RISPOSTA dell'utente
    public DailyPulseResponseDTO createUserResponse(Long userId, DailyPulseResponseDTO responseDTO) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        DailyPulse question = pulseRepository.findById(Long.parseLong(responseDTO.getQuestionId()))
            .orElseThrow(() -> new RuntimeException("Question not found"));
        
        // Verifica se l'utente ha già risposto a questa domanda oggi
        if (responseRepository.existsByUserAndQuestionAndPulseDate(user, question, LocalDate.now())) {
            throw new RuntimeException("Hai già risposto a questa domanda oggi");
        }
        
        DailyPulseResponse response = DailyPulseResponseMapper.toEntity(responseDTO, user, question);
        response.setUser(user);
        response.setQuestion(question);
        response.setPulseDate(LocalDate.now());
        
        DailyPulseResponse savedResponse = responseRepository.save(response);
        return DailyPulseResponseMapper.toDTO(savedResponse);
    }
    
    // Crea un nuovo pulse per l'utente (basato sulla sua categoria)
    public DailyPulseDTO createUserPulse(Long userId, DailyPulseDTO pulseDTO) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        GoalCategory userCategory = getActiveGoalCategory(userId);
        
        DailyPulse pulse = convertToEntity(pulseDTO);
        pulse.setUser(user);
        pulse.setGoalCategory(userCategory);
        pulse.setPulseDate(LocalDate.now());
        
        DailyPulse savedPulse = pulseRepository.save(pulse);
        return convertToDTO(savedPulse);
    }
    
    private GoalCategory getActiveGoalCategory(Long userId) {
        List<LeadershipGoal> activeGoals = goalRepository.findActiveGoalsByUserId(userId);
        
        if (activeGoals.isEmpty()) {
            // Se non ci sono goal attivi, usa il default
            return GoalCategory.SVILUPPO_COMPETENZE;
        }
        GoalCategory goalCategory = activeGoals.get(0).getCategory();
     // 🔥 APPLICA IL MAPPING
        GoalCategory pulseCategory = mapGoalCategoryToPulseCategory(goalCategory);
        System.out.println("🎯 [DEBUG] Mapped to pulse category: " + pulseCategory);
        // Prendi il goal più recente
        return pulseCategory;
    }
    
    // Metodo per inizializzare il database con pulse predefinite
    @PostConstruct
    public void initializeDefaultPulses() {
        if (pulseRepository.count() == 0) {
            createDefaultPulses();
        }
    }
    
    private void createDefaultPulses() {
        List<DailyPulse> defaultPulses = new ArrayList<>();
        
        // Pulse per SVILUPPO_COMPETENZE
        defaultPulses.add(createPulse(
            "Quale nuova competenza hai praticato oggi e in quale situazione?",
            "Come hai condiviso questa competenza con il team?",
            "Dove puoi applicare meglio questa competenza in futuro?",
            GoalCategory.SVILUPPO_COMPETENZE
        ));
        
        defaultPulses.add(createPulse(
            "Quale ostacolo hai superato nell'apprendimento di una nuova skill?",
            "Come hai ispirato il team a sviluppare nuove competenze?",
            "Quale area di sviluppo richiede più attenzione?",
            GoalCategory.SVILUPPO_COMPETENZE
        ));
        
        // Pulse per COSTRUZIONE_TEAM
        defaultPulses.add(createPulse(
            "Come hai favorito la collaborazione tra i membri del team oggi?",
            "Quale successo di team hai celebrato?",
            "Dove puoi migliorare la dinamica di gruppo?",
            GoalCategory.COSTRUZIONE_TEAM
        ));
        
        defaultPulses.add(createPulse(
            "Quale membro del team hai supportato nella crescita professionale?",
            "Come hai creato un ambiente di fiducia e supporto?",
            "Quale feedback di team building puoi implementare?",
            GoalCategory.COSTRUZIONE_TEAM
        ));
        
        // Pulse per CRESCITA_PERSONALE
        defaultPulses.add(createPulse(
            "Quale abitudine di leadership hai consolidato oggi?",
            "Come hai ispirato te stesso a superare una sfida?",
            "Dove puoi migliorare il tuo equilibrio lavoro-vita?",
            GoalCategory.CRESCITA_PERSONALE
        ));
        
        // Pulse per IMPATTO_STRATEGICO
        defaultPulses.add(createPulse(
            "Quale decisione ha avuto il maggiore impatto strategico oggi?",
            "Come hai allineato il team alla visione a lungo termine?",
            "Dove puoi aumentare il tuo impatto strategico?",
            GoalCategory.IMPATTO_STRATEGICO
        ));
        
        // Pulse per ECCELLENZA_OPERATIVA
        defaultPulses.add(createPulse(
            "Quale processo hai ottimizzato per migliorare l'efficienza?",
            "Come hai ispirato il team a cercare l'eccellenza operativa?",
            "Dove vedi opportunità di miglioramento nei processi?",
            GoalCategory.ECCELLENZA_OPERATIVA
        ));
        
        // Pulse per COSTRUZIONE_RELAZIONI
        defaultPulses.add(createPulse(
            "Con quale stakeholder hai rafforzato la relazione oggi?",
            "Come hai creato valore attraverso le tue relazioni?",
            "Dove puoi approfondire le relazioni professionali?",
            GoalCategory.COSTRUZIONE_RELAZIONI
        ));
        
        pulseRepository.saveAll(defaultPulses);
        System.out.println("✅ Created " + defaultPulses.size() + " default daily pulses");
    }
    
    private DailyPulse createPulse(String learned, String inspired, String improve, GoalCategory category) {
        DailyPulse pulse = new DailyPulse();
        pulse.setWhatILearned(learned);
        pulse.setHowIInspired(inspired);
        pulse.setWhereToImprove(improve);
        pulse.setGoalCategory(category);
        pulse.setPulseDate(LocalDate.now());
        
        // Crea tags basati sulla categoria
        Set<String> tags = new HashSet<>();
        tags.add(category.name().toLowerCase());
        tags.add("default");
        pulse.setTags(tags);
        
        return pulse;
    }
    
    // Conversioni
    private DailyPulseDTO convertToDTO(DailyPulse pulse) {
        DailyPulseDTO dto = new DailyPulseDTO();
        dto.setId(pulse.getId().toString());
        dto.setUserId(pulse.getUser() != null ? pulse.getUser().getId().toString() : null);
        dto.setPulseDate(pulse.getPulseDate());
        dto.setGoalCategory(pulse.getGoalCategory().name());
        dto.setWhatILearned(pulse.getWhatILearned());
        dto.setHowIInspired(pulse.getHowIInspired());
        dto.setWhereToImprove(pulse.getWhereToImprove());
        dto.setEnergyLevel(pulse.getEnergyLevel());
        dto.setFocusLevel(pulse.getFocusLevel());
        dto.setTeamConnectionLevel(pulse.getTeamConnectionLevel());
        dto.setDailyMood(pulse.getDailyMood() != null ? pulse.getDailyMood().name() : null);
        dto.setTags(new HashSet<>(pulse.getTags()));
        dto.setCreatedAt(pulse.getCreatedAt());
        return dto;
    }
    
    private DailyPulse convertToEntity(DailyPulseDTO dto) {
        DailyPulse pulse = new DailyPulse();
        if (dto.getId() != null && !dto.getId().isEmpty()) {
            pulse.setId(Long.parseLong(dto.getId()));
        }
        pulse.setPulseDate(dto.getPulseDate());
        
        // Converti stringa in enum per GoalCategory
        if (dto.getGoalCategory() != null) {
            pulse.setGoalCategory(GoalCategory.valueOf(dto.getGoalCategory()));
        }
        
        pulse.setWhatILearned(dto.getWhatILearned());
        pulse.setHowIInspired(dto.getHowIInspired());
        pulse.setWhereToImprove(dto.getWhereToImprove());
        pulse.setEnergyLevel(dto.getEnergyLevel());
        pulse.setFocusLevel(dto.getFocusLevel());
        pulse.setTeamConnectionLevel(dto.getTeamConnectionLevel());
        
        // Converti stringa in enum per DailyMood
        if (dto.getDailyMood() != null) {
            pulse.setDailyMood(DailyMood.valueOf(dto.getDailyMood()));
        }
        
        pulse.setTags(dto.getTags());
        return pulse;
    }
    
    // Metodo aggiuntivo per ottenere pulse dell'utente
    public List<DailyPulseDTO> getUserPulses(Long userId) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        // Qui potresti voler implementare una logica diversa
        // per ottenere le pulse specifiche dell'utente
        return pulseRepository.findByGoalCategory(getActiveGoalCategory(userId))
            .stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    private GoalCategory mapGoalCategoryToPulseCategory(GoalCategory goalCategory) {
        // 🔥 MAPPING TRA CATEGORIE GOAL E CATEGORIE PULSE
        switch(goalCategory) {
            case SKILL_DEVELOPMENT:
                return GoalCategory.SVILUPPO_COMPETENZE;
            case TEAM_BUILDING:
                return GoalCategory.COSTRUZIONE_TEAM;
            case PERSONAL_GROWTH:
                return GoalCategory.CRESCITA_PERSONALE;
            case STRATEGIC_IMPACT:
                return GoalCategory.IMPATTO_STRATEGICO;
            case OPERATIONAL_EXCELLENCE:
                return GoalCategory.ECCELLENZA_OPERATIVA;
            case RELATIONSHIP_BUILDING:
                return GoalCategory.COSTRUZIONE_RELAZIONI;
            default:
                return goalCategory; // Se è già italiano, lascia così
        }
}
}