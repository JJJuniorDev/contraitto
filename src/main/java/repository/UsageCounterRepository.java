package repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import model.UsageCounter;

public interface UsageCounterRepository extends JpaRepository<UsageCounter, Long> {
	  Optional<UsageCounter> findByGuestIdAndAction(String guestId, String action);
	}