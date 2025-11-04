package model;

import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Table;

@Entity @Table(name="usage_counter", indexes = @Index(columnList = "guestId"))
public class UsageCounter {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable=false, length=64)
  private String guestId; // UUID o hash firmato

  @Column(nullable=false, length=64)
  private String action;  // es. "CONTRACT_ANALYSIS"

  @Column(nullable=false)
  private int count = 0;

  private Instant lastAt = Instant.now();

  public Long getId() {
	return id;
  }

  public void setId(Long id) {
	this.id = id;
  }

  public String getGuestId() {
	return guestId;
  }

  public void setGuestId(String guestId) {
	this.guestId = guestId;
  }

  public String getAction() {
	return action;
  }

  public void setAction(String action) {
	this.action = action;
  }

  public int getCount() {
	return count;
  }

  public void setCount(int count) {
	this.count = count;
  }

  public Instant getLastAt() {
	return lastAt;
  }

  public void setLastAt(Instant lastAt) {
	this.lastAt = lastAt;
  }
  
  
}
