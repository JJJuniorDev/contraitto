package controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import dto.DailyPulseDTO;
import dto.DailyPulseResponseDTO;
import enums.GoalCategory;
import service.DailyPulseService;

@RestController
@RequestMapping("/api/daily-pulses")
public class DailyPulseController {
    
    @Autowired
    private DailyPulseService pulseService;
    
    // Ottieni pulse random per l'utente (basato sulla sua categoria)
    @GetMapping("/random")
    public ResponseEntity<List<DailyPulseDTO>> getRandomPulsesForUser(
            @RequestHeader("X-User-ID") Long userId,
            @RequestParam(defaultValue = "3") int count) {
        try {
            List<DailyPulseDTO> pulses = pulseService.getRandomPulsesForUser(userId, count);
            return ResponseEntity.ok(pulses);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    // Ottieni pulse per categoria specifica
    @GetMapping("/category/{category}")
    public ResponseEntity<List<DailyPulseDTO>> getPulsesByCategory(
            @PathVariable GoalCategory category,
            @RequestParam(defaultValue = "5") int count) {
        try {
            List<DailyPulseDTO> pulses = pulseService.getRandomPulsesByCategory(category, count);
            return ResponseEntity.ok(pulses);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    
    // Salva una RISPOSTA
    @PostMapping("/responses")
    public ResponseEntity<DailyPulseResponseDTO> createResponse(
            @RequestHeader("X-User-ID") Long userId,
            @RequestBody DailyPulseResponseDTO responseDTO) {
        try {
            DailyPulseResponseDTO savedResponse = pulseService.createUserResponse(userId, responseDTO);
            return ResponseEntity.ok(savedResponse);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}