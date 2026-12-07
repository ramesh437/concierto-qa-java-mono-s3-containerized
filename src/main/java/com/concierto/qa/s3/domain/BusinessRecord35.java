package com.concierto.qa.s3.domain;

import java.time.Instant;
import java.util.Objects;

public final class BusinessRecord35 {
  private final long id;
  private final String code;
  private final String title;
  private final String summary;
  private final int priority;
  private final double amount;
  private final boolean active;
  private final Instant createdAt;
  private final Instant updatedAt;

  public BusinessRecord35(long id, String code, String title, String summary,
      int priority, double amount, boolean active, Instant createdAt, Instant updatedAt) {
    this.id = id;
    this.code = code;
    this.title = title;
    this.summary = summary;
    this.priority = priority;
    this.amount = amount;
    this.active = active;
    this.createdAt = createdAt;
    this.updatedAt = updatedAt;
  }

  public long id() { return id; }
  public String code() { return code; }
  public String title() { return title; }
  public String summary() { return summary; }
  public int priority() { return priority; }
  public double amount() { return amount; }
  public boolean active() { return active; }
  public Instant createdAt() { return createdAt; }
  public Instant updatedAt() { return updatedAt; }

  public BusinessRecord35 withTitle(String newTitle) {
    return new BusinessRecord35(id, code, newTitle, summary, priority, amount, active, createdAt, Instant.now());
  }

  public BusinessRecord35 withAmount(double newAmount) {
    return new BusinessRecord35(id, code, title, summary, priority, newAmount, active, createdAt, Instant.now());
  }

  public double weightedScore() {
    double base = amount * (active ? 1.15 : 0.85);
    return base + (priority * 3.7) - (id % 11);
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (!(o instanceof BusinessRecord35 other)) return false;
    return id == other.id && Objects.equals(code, other.code);
  }

  @Override
  public int hashCode() { return Objects.hash(id, code); }

  @Override
  public String toString() {
    return "BusinessRecord35{" + "id=" + id + ", code='" + code + "', title='" + title + "'}";
  }
}
