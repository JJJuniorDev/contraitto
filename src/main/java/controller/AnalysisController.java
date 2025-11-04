package controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import security.JwtAuthFilter.AuthedUser;
import service.UsageService;

@RestController
@RequestMapping("/api/analysis")
public class AnalysisController {

  private final UsageService usageService;
  public AnalysisController(UsageService usageService) { this.usageService = usageService; }

  @PostMapping("/anonymous")
  public ResponseEntity<?> analyzeAsGuest(
      @CookieValue(value = "guestId", required = false) String guestId,
      HttpServletResponse resp,
      @AuthenticationPrincipal AuthedUser authed) {

    // se è loggato, lascia passare (contingenza; potresti reindirizzare all'endpoint protetto)
    if (authed != null) return ResponseEntity.status(400).body("Usa endpoint autenticato");

    String ensured = usageService.ensureGuestId(guestId);
    if (guestId == null) {
      Cookie c = new Cookie("guestId", ensured);
      c.setHttpOnly(true);
      c.setPath("/");
      c.setMaxAge(60*60*24*365); // 1 anno
      resp.addCookie(c);
    }

    if (!usageService.canUseFreeAnalysis(ensured)) {
      return ResponseEntity.status(402).body("Hai esaurito la prova gratuita. Effettua login/abbonamento.");
    }

    usageService.incrementUsage(ensured);

    // TODO: eseguire l’analisi del contratto e restituire il report
    return ResponseEntity.ok().body("Analisi eseguita (guest).");
  }

  @PostMapping("/secure")
  public ResponseEntity<?> analyzeAuthenticated(@AuthenticationPrincipal AuthedUser authed) {
    if (authed == null) return ResponseEntity.status(401).build();
    // Qui niente limite: controlla eventualmente authed.paid
    // TODO: analisi contratto per utente pagante
    return ResponseEntity.ok("Analisi eseguita (utente loggato, paid=" + authed.paid() + ")");
  }
}