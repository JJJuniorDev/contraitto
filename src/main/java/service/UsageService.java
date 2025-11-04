package service;

import java.time.Instant;
import java.util.UUID;

import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import model.UsageCounter;
import repository.UsageCounterRepository;

@Service
public class UsageService {

  public static final String ACTION_CONTRACT_ANALYSIS = "CONTRACT_ANALYSIS";
  private final UsageCounterRepository repo;

  public UsageService(UsageCounterRepository repo) { this.repo = repo; }

  public String ensureGuestId(String current) {
    return (current == null || current.isBlank()) ? UUID.randomUUID().toString() : current;
  }

  @Transactional
  public boolean canUseFreeAnalysis(String guestId) {
    var opt = repo.findByGuestIdAndAction(guestId, ACTION_CONTRACT_ANALYSIS);
    return opt.map(u -> u.getCount() < 1).orElse(true);
  }

  @Transactional
  public void incrementUsage(String guestId) {
    var u = repo.findByGuestIdAndAction(guestId, ACTION_CONTRACT_ANALYSIS)
        .orElseGet(() -> {
          var x = new UsageCounter();
          x.setGuestId(guestId);
          x.setAction(ACTION_CONTRACT_ANALYSIS);
          return x;
        });
    u.setCount(u.getCount() + 1);
    u.setLastAt(Instant.now());
    repo.save(u);
  }
}