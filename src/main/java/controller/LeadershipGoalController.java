package controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import dto.LeadershipGoalDTO;
import service.LeadershipGoalService;

import java.util.List;

@RestController
@RequestMapping("/api/leadership-goals")
public class LeadershipGoalController {
 
 @Autowired
 private LeadershipGoalService goalService;
 
 @GetMapping("/active")
 public ResponseEntity<List<LeadershipGoalDTO>> getActiveGoals(
         @RequestHeader("X-User-ID") Long userId) {
     try {
         List<LeadershipGoalDTO> goals = goalService.getActiveGoals(userId);
         return ResponseEntity.ok(goals);
     } catch (Exception e) {
         return ResponseEntity.internalServerError().build();
     }
 }
}