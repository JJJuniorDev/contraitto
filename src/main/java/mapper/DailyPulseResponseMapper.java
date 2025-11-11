package mapper;

import dto.DailyPulseResponseDTO;
import model.DailyPulseResponse;
import model.User;
import model.DailyPulse;

public class DailyPulseResponseMapper {
    
    // Converti Entity -> DTO
    public static DailyPulseResponseDTO toDTO(DailyPulseResponse response) {
        if (response == null) return null;
        
        DailyPulseResponseDTO dto = new DailyPulseResponseDTO();
        dto.setId(response.getId() != null ? response.getId().toString() : null);
        dto.setUserId(response.getUser() != null ? response.getUser().getId().toString() : null);
        dto.setQuestionId(response.getQuestion() != null ? response.getQuestion().getId().toString() : null);
        dto.setPulseDate(response.getPulseDate());
        
        // RISPOSTE
        dto.setWhatILearnedResponse(response.getWhatILearnedResponse());
        dto.setHowIInspiredResponse(response.getHowIInspiredResponse());
        dto.setWhereToImproveResponse(response.getWhereToImproveResponse());
        
        // METRICHE
        dto.setEnergyLevel(response.getEnergyLevel());
        dto.setFocusLevel(response.getFocusLevel());
        dto.setTeamConnectionLevel(response.getTeamConnectionLevel());
        dto.setDailyMood(response.getDailyMood() != null ? response.getDailyMood().name() : null);
        
        // INFO DOMANDA (se disponibile)
        if (response.getQuestion() != null) {
            dto.setQuestionWhatILearned(response.getQuestion().getWhatILearned());
            dto.setQuestionHowIInspired(response.getQuestion().getHowIInspired());
            dto.setQuestionWhereToImprove(response.getQuestion().getWhereToImprove());
            dto.setGoalCategory(response.getQuestion().getGoalCategory() != null ? 
                response.getQuestion().getGoalCategory().name() : null);
        }
        
        dto.setCreatedAt(response.getCreatedAt());
        
        return dto;
    }
    
    // Converti DTO -> Entity
    public static DailyPulseResponse toEntity(DailyPulseResponseDTO dto, User user, DailyPulse question) {
        if (dto == null) return null;
        
        DailyPulseResponse response = new DailyPulseResponse();
        
        // Imposta ID solo se presente (per update)
        if (dto.getId() != null && !dto.getId().isEmpty()) {
            response.setId(Long.parseLong(dto.getId()));
        }
        
        // Relazioni
        response.setUser(user);
        response.setQuestion(question);
        response.setPulseDate(dto.getPulseDate());
        
        // RISPOSTE
        response.setWhatILearnedResponse(dto.getWhatILearnedResponse());
        response.setHowIInspiredResponse(dto.getHowIInspiredResponse());
        response.setWhereToImproveResponse(dto.getWhereToImproveResponse());
        
        // METRICHE
        response.setEnergyLevel(dto.getEnergyLevel());
        response.setFocusLevel(dto.getFocusLevel());
        response.setTeamConnectionLevel(dto.getTeamConnectionLevel());
        
        // Converti stringa in enum per DailyMood
        if (dto.getDailyMood() != null) {
            response.setDailyMood(enums.DailyMood.valueOf(dto.getDailyMood()));
        }
        
        return response;
    }
    
    // Overload per quando abbiamo solo l'ID della domanda
    public static DailyPulseResponse toEntity(DailyPulseResponseDTO dto, User user) {
        return toEntity(dto, user, null); // Question sarà impostata separatamente
    }
}