package controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import dto.LeadershipPathDTO;
import dto.OnboardingRequestDTO;
import dto.UserDTO;
import model.User;
import service.OnboardingService;

@RestController
@RequestMapping("/api/onboarding")
public class OnboardingController {

    @Autowired
    private OnboardingService onboardingService;

    @GetMapping("/paths")
    public ResponseEntity<List<LeadershipPathDTO>> getLeadershipPaths() {
    	   try {
               List<LeadershipPathDTO> paths = onboardingService.getAvailablePaths();
               return ResponseEntity.ok(paths);
           } catch (Exception e) {
               return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
           }
       }
    
    @PostMapping("/complete")
    public ResponseEntity<UserDTO> completeOnboarding(@RequestBody OnboardingRequestDTO request,
                                                      @AuthenticationPrincipal User user) {
        User updatedUser = onboardingService.completeOnboarding(user.getId(), request);
        UserDTO userDto= new UserDTO();
        userDto.setId(user.getId().toString());
        userDto.setActive(user.getActive());
        userDto.setCompany(user.getCompany());
        userDto.setCreatedAt(user.getCreatedAt());
        userDto.setEmail(user.getEmail());
        userDto.setFirstName(user.getFirstName());
        userDto.setLastName(user.getLastName());
        userDto.setLeadershipRole(user.getLeadershipRole());
        userDto.setPlan(user.getPlan());
        userDto.setPrimaryFocus(user.getPrimaryFocus());
        userDto.setQuestionnaireCompleted(user.getQuestionnaireCompleted());
        userDto.setTeamSize(user.getTeamSize());
        userDto.setStripeCustomerId(user.getStripeCustomerId());
        userDto.setUpdatedAt(user.getUpdatedAt());
        return ResponseEntity.ok(userDto);
    }
}