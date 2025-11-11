package mapper;

import dto.DailyPulseDTO;
import model.DailyPulse;
import model.User;

public class DailyPulseMapper {
    
    public static DailyPulseDTO toDTO(DailyPulse pulse) {
        if (pulse == null) return null;
        
        DailyPulseDTO dto = new DailyPulseDTO();
        dto.setId(pulse.getId() != null ? pulse.getId().toString() : null);
        dto.setUserId(pulse.getUser().getId().toString());
        dto.setPulseDate(pulse.getPulseDate());
        dto.setWhatILearned(pulse.getWhatILearned());
        dto.setHowIInspired(pulse.getHowIInspired());
        dto.setWhereToImprove(pulse.getWhereToImprove());
        dto.setEnergyLevel(pulse.getEnergyLevel());
        dto.setFocusLevel(pulse.getFocusLevel());
        dto.setTeamConnectionLevel(pulse.getTeamConnectionLevel());
        dto.setDailyMood(pulse.getDailyMood() != null ? pulse.getDailyMood().name() : null);
        dto.setTags(pulse.getTags());
        dto.setCreatedAt(pulse.getCreatedAt());
        
        return dto;
    }
    
    public static DailyPulse toEntity(DailyPulseDTO dto, User user) {
        if (dto == null) return null;
        
        DailyPulse pulse = new DailyPulse();
        if (dto.getId() != null && !dto.getId().isEmpty()) {
            pulse.setId(Long.parseLong(dto.getId()));
        }
        pulse.setUser(user);
        pulse.setPulseDate(dto.getPulseDate());
        pulse.setWhatILearned(dto.getWhatILearned());
        pulse.setHowIInspired(dto.getHowIInspired());
        pulse.setWhereToImprove(dto.getWhereToImprove());
        pulse.setEnergyLevel(dto.getEnergyLevel());
        pulse.setFocusLevel(dto.getFocusLevel());
        pulse.setTeamConnectionLevel(dto.getTeamConnectionLevel());
        
        if (dto.getDailyMood() != null) {
            pulse.setDailyMood(enums.DailyMood.valueOf(dto.getDailyMood()));
        }
        
        if (dto.getTags() != null) {
            pulse.setTags(dto.getTags());
        }
        
        return pulse;
    }
}