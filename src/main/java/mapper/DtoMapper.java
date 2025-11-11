package mapper;

import dto.UserDTO;
import model.User;

public class DtoMapper {

    public static UserDTO toDTO(User user) {
        UserDTO dto = new UserDTO();
        dto.setId(user.getId().toString());
        dto.setEmail(user.getEmail());
        dto.setPlan(user.getPlan());
        dto.setQuestionnaireCompleted(user.getQuestionnaireCompleted());
        return dto;
    }
}