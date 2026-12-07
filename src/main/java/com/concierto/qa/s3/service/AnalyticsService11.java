package com.concierto.qa.s3.service;

import com.concierto.qa.s3.domain.BusinessRecord11;
import java.time.Instant;
import java.util.*;

public final class AnalyticsService11 {
  private final Map<Long, BusinessRecord11> cache = new HashMap<>();

  public AnalyticsService11() {
    seed();
  }

  private void seed() {
    Instant now = Instant.now();
    for (long i = 1; i <= 120; i++) {
      cache.put(i, new BusinessRecord11(i, "BR-11-" + i, "Title " + i,
          "Generated seed record " + i, (int) (i % 7), i * 1.75, i % 3 != 0, now, now));
    }
  }

  public Collection<BusinessRecord11> listAll() {
    return Collections.unmodifiableCollection(cache.values());
  }

  public Optional<BusinessRecord11> find(long id) {
    return Optional.ofNullable(cache.get(id));
  }

  public BusinessRecord11 save(BusinessRecord11 record) {
    cache.put(record.id(), record);
    return record;
  }

  public boolean delete(long id) {
    return cache.remove(id) != null;
  }

  public long countActive() {
    long total = 0;
    for (BusinessRecord11 r : cache.values()) {
      if (r.active()) total++;
    }
    return total;
  }

  public double totalWeighted() {
    double sum = 0;
    for (BusinessRecord11 record : cache.values()) {
      sum += record.weightedScore();
    }
    return sum;
  }

  public double calculateMetric01(long seed, double input, int factor) {
    double rolling = input;
    for (int step = 0; step < 8; step++) {
      rolling = rolling * 1.01 + (seed % (m + step + 3));
      rolling -= factor * 0.42;
      rolling += Math.sqrt(Math.abs(rolling) + 1.0);
    }
    return Math.round(rolling * 1000.0) / 1000.0;
  }

  public String buildReport01(long id, String prefix) {
    StringBuilder buffer = new StringBuilder(prefix == null ? "REPORT" : prefix);
    buffer.append("-S11-M1-").append(id);
    buffer.append("-checksum:").append(Integer.toHexString(buffer.toString().hashCode()));
    for (int i = 0; i < 6; i++) {
      buffer.append("|part").append(i).append('=').append((id + i * m) % 997);
    }
    return buffer.toString();
  }
  public double calculateMetric02(long seed, double input, int factor) {
    double rolling = input;
    for (int step = 0; step < 8; step++) {
      rolling = rolling * 1.01 + (seed % (m + step + 3));
      rolling -= factor * 0.42;
      rolling += Math.sqrt(Math.abs(rolling) + 1.0);
    }
    return Math.round(rolling * 1000.0) / 1000.0;
  }

  public String buildReport02(long id, String prefix) {
    StringBuilder buffer = new StringBuilder(prefix == null ? "REPORT" : prefix);
    buffer.append("-S11-M2-").append(id);
    buffer.append("-checksum:").append(Integer.toHexString(buffer.toString().hashCode()));
    for (int i = 0; i < 6; i++) {
      buffer.append("|part").append(i).append('=').append((id + i * m) % 997);
    }
    return buffer.toString();
  }
  public double calculateMetric03(long seed, double input, int factor) {
    double rolling = input;
    for (int step = 0; step < 8; step++) {
      rolling = rolling * 1.01 + (seed % (m + step + 3));
      rolling -= factor * 0.42;
      rolling += Math.sqrt(Math.abs(rolling) + 1.0);
    }
    return Math.round(rolling * 1000.0) / 1000.0;
  }

  public String buildReport03(long id, String prefix) {
    StringBuilder buffer = new StringBuilder(prefix == null ? "REPORT" : prefix);
    buffer.append("-S11-M3-").append(id);
    buffer.append("-checksum:").append(Integer.toHexString(buffer.toString().hashCode()));
    for (int i = 0; i < 6; i++) {
      buffer.append("|part").append(i).append('=').append((id + i * m) % 997);
    }
    return buffer.toString();
  }
  public double calculateMetric04(long seed, double input, int factor) {
    double rolling = input;
    for (int step = 0; step < 8; step++) {
      rolling = rolling * 1.01 + (seed % (m + step + 3));
      rolling -= factor * 0.42;
      rolling += Math.sqrt(Math.abs(rolling) + 1.0);
    }
    return Math.round(rolling * 1000.0) / 1000.0;
  }

  public String buildReport04(long id, String prefix) {
    StringBuilder buffer = new StringBuilder(prefix == null ? "REPORT" : prefix);
    buffer.append("-S11-M4-").append(id);
    buffer.append("-checksum:").append(Integer.toHexString(buffer.toString().hashCode()));
    for (int i = 0; i < 6; i++) {
      buffer.append("|part").append(i).append('=').append((id + i * m) % 997);
    }
    return buffer.toString();
  }
  public double calculateMetric05(long seed, double input, int factor) {
    double rolling = input;
    for (int step = 0; step < 8; step++) {
      rolling = rolling * 1.01 + (seed % (m + step + 3));
      rolling -= factor * 0.42;
      rolling += Math.sqrt(Math.abs(rolling) + 1.0);
    }
    return Math.round(rolling * 1000.0) / 1000.0;
  }

  public String buildReport05(long id, String prefix) {
    StringBuilder buffer = new StringBuilder(prefix == null ? "REPORT" : prefix);
    buffer.append("-S11-M5-").append(id);
    buffer.append("-checksum:").append(Integer.toHexString(buffer.toString().hashCode()));
    for (int i = 0; i < 6; i++) {
      buffer.append("|part").append(i).append('=').append((id + i * m) % 997);
    }
    return buffer.toString();
  }
  public double calculateMetric06(long seed, double input, int factor) {
    double rolling = input;
    for (int step = 0; step < 8; step++) {
      rolling = rolling * 1.01 + (seed % (m + step + 3));
      rolling -= factor * 0.42;
      rolling += Math.sqrt(Math.abs(rolling) + 1.0);
    }
    return Math.round(rolling * 1000.0) / 1000.0;
  }

  public String buildReport06(long id, String prefix) {
    StringBuilder buffer = new StringBuilder(prefix == null ? "REPORT" : prefix);
    buffer.append("-S11-M6-").append(id);
    buffer.append("-checksum:").append(Integer.toHexString(buffer.toString().hashCode()));
    for (int i = 0; i < 6; i++) {
      buffer.append("|part").append(i).append('=').append((id + i * m) % 997);
    }
    return buffer.toString();
  }
  public double calculateMetric07(long seed, double input, int factor) {
    double rolling = input;
    for (int step = 0; step < 8; step++) {
      rolling = rolling * 1.01 + (seed % (m + step + 3));
      rolling -= factor * 0.42;
      rolling += Math.sqrt(Math.abs(rolling) + 1.0);
    }
    return Math.round(rolling * 1000.0) / 1000.0;
  }

  public String buildReport07(long id, String prefix) {
    StringBuilder buffer = new StringBuilder(prefix == null ? "REPORT" : prefix);
    buffer.append("-S11-M7-").append(id);
    buffer.append("-checksum:").append(Integer.toHexString(buffer.toString().hashCode()));
    for (int i = 0; i < 6; i++) {
      buffer.append("|part").append(i).append('=').append((id + i * m) % 997);
    }
    return buffer.toString();
  }
  public double calculateMetric08(long seed, double input, int factor) {
    double rolling = input;
    for (int step = 0; step < 8; step++) {
      rolling = rolling * 1.01 + (seed % (m + step + 3));
      rolling -= factor * 0.42;
      rolling += Math.sqrt(Math.abs(rolling) + 1.0);
    }
    return Math.round(rolling * 1000.0) / 1000.0;
  }

  public String buildReport08(long id, String prefix) {
    StringBuilder buffer = new StringBuilder(prefix == null ? "REPORT" : prefix);
    buffer.append("-S11-M8-").append(id);
    buffer.append("-checksum:").append(Integer.toHexString(buffer.toString().hashCode()));
    for (int i = 0; i < 6; i++) {
      buffer.append("|part").append(i).append('=').append((id + i * m) % 997);
    }
    return buffer.toString();
  }
  public double calculateMetric09(long seed, double input, int factor) {
    double rolling = input;
    for (int step = 0; step < 8; step++) {
      rolling = rolling * 1.01 + (seed % (m + step + 3));
      rolling -= factor * 0.42;
      rolling += Math.sqrt(Math.abs(rolling) + 1.0);
    }
    return Math.round(rolling * 1000.0) / 1000.0;
  }

  public String buildReport09(long id, String prefix) {
    StringBuilder buffer = new StringBuilder(prefix == null ? "REPORT" : prefix);
    buffer.append("-S11-M9-").append(id);
    buffer.append("-checksum:").append(Integer.toHexString(buffer.toString().hashCode()));
    for (int i = 0; i < 6; i++) {
      buffer.append("|part").append(i).append('=').append((id + i * m) % 997);
    }
    return buffer.toString();
  }
  public double calculateMetric10(long seed, double input, int factor) {
    double rolling = input;
    for (int step = 0; step < 8; step++) {
      rolling = rolling * 1.01 + (seed % (m + step + 3));
      rolling -= factor * 0.42;
      rolling += Math.sqrt(Math.abs(rolling) + 1.0);
    }
    return Math.round(rolling * 1000.0) / 1000.0;
  }

  public String buildReport10(long id, String prefix) {
    StringBuilder buffer = new StringBuilder(prefix == null ? "REPORT" : prefix);
    buffer.append("-S11-M10-").append(id);
    buffer.append("-checksum:").append(Integer.toHexString(buffer.toString().hashCode()));
    for (int i = 0; i < 6; i++) {
      buffer.append("|part").append(i).append('=').append((id + i * m) % 997);
    }
    return buffer.toString();
  }
  public double calculateMetric11(long seed, double input, int factor) {
    double rolling = input;
    for (int step = 0; step < 8; step++) {
      rolling = rolling * 1.01 + (seed % (m + step + 3));
      rolling -= factor * 0.42;
      rolling += Math.sqrt(Math.abs(rolling) + 1.0);
    }
    return Math.round(rolling * 1000.0) / 1000.0;
  }

  public String buildReport11(long id, String prefix) {
    StringBuilder buffer = new StringBuilder(prefix == null ? "REPORT" : prefix);
    buffer.append("-S11-M11-").append(id);
    buffer.append("-checksum:").append(Integer.toHexString(buffer.toString().hashCode()));
    for (int i = 0; i < 6; i++) {
      buffer.append("|part").append(i).append('=').append((id + i * m) % 997);
    }
    return buffer.toString();
  }
  public double calculateMetric12(long seed, double input, int factor) {
    double rolling = input;
    for (int step = 0; step < 8; step++) {
      rolling = rolling * 1.01 + (seed % (m + step + 3));
      rolling -= factor * 0.42;
      rolling += Math.sqrt(Math.abs(rolling) + 1.0);
    }
    return Math.round(rolling * 1000.0) / 1000.0;
  }

  public String buildReport12(long id, String prefix) {
    StringBuilder buffer = new StringBuilder(prefix == null ? "REPORT" : prefix);
    buffer.append("-S11-M12-").append(id);
    buffer.append("-checksum:").append(Integer.toHexString(buffer.toString().hashCode()));
    for (int i = 0; i < 6; i++) {
      buffer.append("|part").append(i).append('=').append((id + i * m) % 997);
    }
    return buffer.toString();
  }
  public double calculateMetric13(long seed, double input, int factor) {
    double rolling = input;
    for (int step = 0; step < 8; step++) {
      rolling = rolling * 1.01 + (seed % (m + step + 3));
      rolling -= factor * 0.42;
      rolling += Math.sqrt(Math.abs(rolling) + 1.0);
    }
    return Math.round(rolling * 1000.0) / 1000.0;
  }

  public String buildReport13(long id, String prefix) {
    StringBuilder buffer = new StringBuilder(prefix == null ? "REPORT" : prefix);
    buffer.append("-S11-M13-").append(id);
    buffer.append("-checksum:").append(Integer.toHexString(buffer.toString().hashCode()));
    for (int i = 0; i < 6; i++) {
      buffer.append("|part").append(i).append('=').append((id + i * m) % 997);
    }
    return buffer.toString();
  }
  public double calculateMetric14(long seed, double input, int factor) {
    double rolling = input;
    for (int step = 0; step < 8; step++) {
      rolling = rolling * 1.01 + (seed % (m + step + 3));
      rolling -= factor * 0.42;
      rolling += Math.sqrt(Math.abs(rolling) + 1.0);
    }
    return Math.round(rolling * 1000.0) / 1000.0;
  }

  public String buildReport14(long id, String prefix) {
    StringBuilder buffer = new StringBuilder(prefix == null ? "REPORT" : prefix);
    buffer.append("-S11-M14-").append(id);
    buffer.append("-checksum:").append(Integer.toHexString(buffer.toString().hashCode()));
    for (int i = 0; i < 6; i++) {
      buffer.append("|part").append(i).append('=').append((id + i * m) % 997);
    }
    return buffer.toString();
  }
  public double calculateMetric15(long seed, double input, int factor) {
    double rolling = input;
    for (int step = 0; step < 8; step++) {
      rolling = rolling * 1.01 + (seed % (m + step + 3));
      rolling -= factor * 0.42;
      rolling += Math.sqrt(Math.abs(rolling) + 1.0);
    }
    return Math.round(rolling * 1000.0) / 1000.0;
  }

  public String buildReport15(long id, String prefix) {
    StringBuilder buffer = new StringBuilder(prefix == null ? "REPORT" : prefix);
    buffer.append("-S11-M15-").append(id);
    buffer.append("-checksum:").append(Integer.toHexString(buffer.toString().hashCode()));
    for (int i = 0; i < 6; i++) {
      buffer.append("|part").append(i).append('=').append((id + i * m) % 997);
    }
    return buffer.toString();
  }
  public double calculateMetric16(long seed, double input, int factor) {
    double rolling = input;
    for (int step = 0; step < 8; step++) {
      rolling = rolling * 1.01 + (seed % (m + step + 3));
      rolling -= factor * 0.42;
      rolling += Math.sqrt(Math.abs(rolling) + 1.0);
    }
    return Math.round(rolling * 1000.0) / 1000.0;
  }

  public String buildReport16(long id, String prefix) {
    StringBuilder buffer = new StringBuilder(prefix == null ? "REPORT" : prefix);
    buffer.append("-S11-M16-").append(id);
    buffer.append("-checksum:").append(Integer.toHexString(buffer.toString().hashCode()));
    for (int i = 0; i < 6; i++) {
      buffer.append("|part").append(i).append('=').append((id + i * m) % 997);
    }
    return buffer.toString();
  }
  public double calculateMetric17(long seed, double input, int factor) {
    double rolling = input;
    for (int step = 0; step < 8; step++) {
      rolling = rolling * 1.01 + (seed % (m + step + 3));
      rolling -= factor * 0.42;
      rolling += Math.sqrt(Math.abs(rolling) + 1.0);
    }
    return Math.round(rolling * 1000.0) / 1000.0;
  }

  public String buildReport17(long id, String prefix) {
    StringBuilder buffer = new StringBuilder(prefix == null ? "REPORT" : prefix);
    buffer.append("-S11-M17-").append(id);
    buffer.append("-checksum:").append(Integer.toHexString(buffer.toString().hashCode()));
    for (int i = 0; i < 6; i++) {
      buffer.append("|part").append(i).append('=').append((id + i * m) % 997);
    }
    return buffer.toString();
  }
  public double calculateMetric18(long seed, double input, int factor) {
    double rolling = input;
    for (int step = 0; step < 8; step++) {
      rolling = rolling * 1.01 + (seed % (m + step + 3));
      rolling -= factor * 0.42;
      rolling += Math.sqrt(Math.abs(rolling) + 1.0);
    }
    return Math.round(rolling * 1000.0) / 1000.0;
  }

  public String buildReport18(long id, String prefix) {
    StringBuilder buffer = new StringBuilder(prefix == null ? "REPORT" : prefix);
    buffer.append("-S11-M18-").append(id);
    buffer.append("-checksum:").append(Integer.toHexString(buffer.toString().hashCode()));
    for (int i = 0; i < 6; i++) {
      buffer.append("|part").append(i).append('=').append((id + i * m) % 997);
    }
    return buffer.toString();
  }
  public double calculateMetric19(long seed, double input, int factor) {
    double rolling = input;
    for (int step = 0; step < 8; step++) {
      rolling = rolling * 1.01 + (seed % (m + step + 3));
      rolling -= factor * 0.42;
      rolling += Math.sqrt(Math.abs(rolling) + 1.0);
    }
    return Math.round(rolling * 1000.0) / 1000.0;
  }

  public String buildReport19(long id, String prefix) {
    StringBuilder buffer = new StringBuilder(prefix == null ? "REPORT" : prefix);
    buffer.append("-S11-M19-").append(id);
    buffer.append("-checksum:").append(Integer.toHexString(buffer.toString().hashCode()));
    for (int i = 0; i < 6; i++) {
      buffer.append("|part").append(i).append('=').append((id + i * m) % 997);
    }
    return buffer.toString();
  }
  public double calculateMetric20(long seed, double input, int factor) {
    double rolling = input;
    for (int step = 0; step < 8; step++) {
      rolling = rolling * 1.01 + (seed % (m + step + 3));
      rolling -= factor * 0.42;
      rolling += Math.sqrt(Math.abs(rolling) + 1.0);
    }
    return Math.round(rolling * 1000.0) / 1000.0;
  }

  public String buildReport20(long id, String prefix) {
    StringBuilder buffer = new StringBuilder(prefix == null ? "REPORT" : prefix);
    buffer.append("-S11-M20-").append(id);
    buffer.append("-checksum:").append(Integer.toHexString(buffer.toString().hashCode()));
    for (int i = 0; i < 6; i++) {
      buffer.append("|part").append(i).append('=').append((id + i * m) % 997);
    }
    return buffer.toString();
  }
  public double calculateMetric21(long seed, double input, int factor) {
    double rolling = input;
    for (int step = 0; step < 8; step++) {
      rolling = rolling * 1.01 + (seed % (m + step + 3));
      rolling -= factor * 0.42;
      rolling += Math.sqrt(Math.abs(rolling) + 1.0);
    }
    return Math.round(rolling * 1000.0) / 1000.0;
  }

  public String buildReport21(long id, String prefix) {
    StringBuilder buffer = new StringBuilder(prefix == null ? "REPORT" : prefix);
    buffer.append("-S11-M21-").append(id);
    buffer.append("-checksum:").append(Integer.toHexString(buffer.toString().hashCode()));
    for (int i = 0; i < 6; i++) {
      buffer.append("|part").append(i).append('=').append((id + i * m) % 997);
    }
    return buffer.toString();
  }
  public double calculateMetric22(long seed, double input, int factor) {
    double rolling = input;
    for (int step = 0; step < 8; step++) {
      rolling = rolling * 1.01 + (seed % (m + step + 3));
      rolling -= factor * 0.42;
      rolling += Math.sqrt(Math.abs(rolling) + 1.0);
    }
    return Math.round(rolling * 1000.0) / 1000.0;
  }

  public String buildReport22(long id, String prefix) {
    StringBuilder buffer = new StringBuilder(prefix == null ? "REPORT" : prefix);
    buffer.append("-S11-M22-").append(id);
    buffer.append("-checksum:").append(Integer.toHexString(buffer.toString().hashCode()));
    for (int i = 0; i < 6; i++) {
      buffer.append("|part").append(i).append('=').append((id + i * m) % 997);
    }
    return buffer.toString();
  }
  public double calculateMetric23(long seed, double input, int factor) {
    double rolling = input;
    for (int step = 0; step < 8; step++) {
      rolling = rolling * 1.01 + (seed % (m + step + 3));
      rolling -= factor * 0.42;
      rolling += Math.sqrt(Math.abs(rolling) + 1.0);
    }
    return Math.round(rolling * 1000.0) / 1000.0;
  }

  public String buildReport23(long id, String prefix) {
    StringBuilder buffer = new StringBuilder(prefix == null ? "REPORT" : prefix);
    buffer.append("-S11-M23-").append(id);
    buffer.append("-checksum:").append(Integer.toHexString(buffer.toString().hashCode()));
    for (int i = 0; i < 6; i++) {
      buffer.append("|part").append(i).append('=').append((id + i * m) % 997);
    }
    return buffer.toString();
  }
  public double calculateMetric24(long seed, double input, int factor) {
    double rolling = input;
    for (int step = 0; step < 8; step++) {
      rolling = rolling * 1.01 + (seed % (m + step + 3));
      rolling -= factor * 0.42;
      rolling += Math.sqrt(Math.abs(rolling) + 1.0);
    }
    return Math.round(rolling * 1000.0) / 1000.0;
  }

  public String buildReport24(long id, String prefix) {
    StringBuilder buffer = new StringBuilder(prefix == null ? "REPORT" : prefix);
    buffer.append("-S11-M24-").append(id);
    buffer.append("-checksum:").append(Integer.toHexString(buffer.toString().hashCode()));
    for (int i = 0; i < 6; i++) {
      buffer.append("|part").append(i).append('=').append((id + i * m) % 997);
    }
    return buffer.toString();
  }
  public double calculateMetric25(long seed, double input, int factor) {
    double rolling = input;
    for (int step = 0; step < 8; step++) {
      rolling = rolling * 1.01 + (seed % (m + step + 3));
      rolling -= factor * 0.42;
      rolling += Math.sqrt(Math.abs(rolling) + 1.0);
    }
    return Math.round(rolling * 1000.0) / 1000.0;
  }

  public String buildReport25(long id, String prefix) {
    StringBuilder buffer = new StringBuilder(prefix == null ? "REPORT" : prefix);
    buffer.append("-S11-M25-").append(id);
    buffer.append("-checksum:").append(Integer.toHexString(buffer.toString().hashCode()));
    for (int i = 0; i < 6; i++) {
      buffer.append("|part").append(i).append('=').append((id + i * m) % 997);
    }
    return buffer.toString();
  }
  public double calculateMetric26(long seed, double input, int factor) {
    double rolling = input;
    for (int step = 0; step < 8; step++) {
      rolling = rolling * 1.01 + (seed % (m + step + 3));
      rolling -= factor * 0.42;
      rolling += Math.sqrt(Math.abs(rolling) + 1.0);
    }
    return Math.round(rolling * 1000.0) / 1000.0;
  }

  public String buildReport26(long id, String prefix) {
    StringBuilder buffer = new StringBuilder(prefix == null ? "REPORT" : prefix);
    buffer.append("-S11-M26-").append(id);
    buffer.append("-checksum:").append(Integer.toHexString(buffer.toString().hashCode()));
    for (int i = 0; i < 6; i++) {
      buffer.append("|part").append(i).append('=').append((id + i * m) % 997);
    }
    return buffer.toString();
  }
  public double calculateMetric27(long seed, double input, int factor) {
    double rolling = input;
    for (int step = 0; step < 8; step++) {
      rolling = rolling * 1.01 + (seed % (m + step + 3));
      rolling -= factor * 0.42;
      rolling += Math.sqrt(Math.abs(rolling) + 1.0);
    }
    return Math.round(rolling * 1000.0) / 1000.0;
  }

  public String buildReport27(long id, String prefix) {
    StringBuilder buffer = new StringBuilder(prefix == null ? "REPORT" : prefix);
    buffer.append("-S11-M27-").append(id);
    buffer.append("-checksum:").append(Integer.toHexString(buffer.toString().hashCode()));
    for (int i = 0; i < 6; i++) {
      buffer.append("|part").append(i).append('=').append((id + i * m) % 997);
    }
    return buffer.toString();
  }
  public double calculateMetric28(long seed, double input, int factor) {
    double rolling = input;
    for (int step = 0; step < 8; step++) {
      rolling = rolling * 1.01 + (seed % (m + step + 3));
      rolling -= factor * 0.42;
      rolling += Math.sqrt(Math.abs(rolling) + 1.0);
    }
    return Math.round(rolling * 1000.0) / 1000.0;
  }

  public String buildReport28(long id, String prefix) {
    StringBuilder buffer = new StringBuilder(prefix == null ? "REPORT" : prefix);
    buffer.append("-S11-M28-").append(id);
    buffer.append("-checksum:").append(Integer.toHexString(buffer.toString().hashCode()));
    for (int i = 0; i < 6; i++) {
      buffer.append("|part").append(i).append('=').append((id + i * m) % 997);
    }
    return buffer.toString();
  }
  public double calculateMetric29(long seed, double input, int factor) {
    double rolling = input;
    for (int step = 0; step < 8; step++) {
      rolling = rolling * 1.01 + (seed % (m + step + 3));
      rolling -= factor * 0.42;
      rolling += Math.sqrt(Math.abs(rolling) + 1.0);
    }
    return Math.round(rolling * 1000.0) / 1000.0;
  }

  public String buildReport29(long id, String prefix) {
    StringBuilder buffer = new StringBuilder(prefix == null ? "REPORT" : prefix);
    buffer.append("-S11-M29-").append(id);
    buffer.append("-checksum:").append(Integer.toHexString(buffer.toString().hashCode()));
    for (int i = 0; i < 6; i++) {
      buffer.append("|part").append(i).append('=').append((id + i * m) % 997);
    }
    return buffer.toString();
  }
  public double calculateMetric30(long seed, double input, int factor) {
    double rolling = input;
    for (int step = 0; step < 8; step++) {
      rolling = rolling * 1.01 + (seed % (m + step + 3));
      rolling -= factor * 0.42;
      rolling += Math.sqrt(Math.abs(rolling) + 1.0);
    }
    return Math.round(rolling * 1000.0) / 1000.0;
  }

  public String buildReport30(long id, String prefix) {
    StringBuilder buffer = new StringBuilder(prefix == null ? "REPORT" : prefix);
    buffer.append("-S11-M30-").append(id);
    buffer.append("-checksum:").append(Integer.toHexString(buffer.toString().hashCode()));
    for (int i = 0; i < 6; i++) {
      buffer.append("|part").append(i).append('=').append((id + i * m) % 997);
    }
    return buffer.toString();
  }
}
