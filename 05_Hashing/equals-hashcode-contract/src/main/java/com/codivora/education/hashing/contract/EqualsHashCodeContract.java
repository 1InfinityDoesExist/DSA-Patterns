package com.codivora.education.hashing.contract;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public final class EqualsHashCodeContract {

  private EqualsHashCodeContract() {}

  static final class BrokenKey {
    final String id;

    BrokenKey(String id) {
      this.id = id;
    }

    @Override
    public boolean equals(Object other) {
      return other instanceof BrokenKey key && id.equals(key.id);
    }
  }

  static final class CorrectKey {
    final String id;

    CorrectKey(String id) {
      this.id = id;
    }

    @Override
    public boolean equals(Object other) {
      return other instanceof CorrectKey key && id.equals(key.id);
    }

    @Override
    public int hashCode() {
      return Objects.hash(id);
    }
  }

  public static void main(String[] args) {
    System.out.println("=== The equals/hashCode Contract: break it and your entry vanishes ===");
    System.out.println();

    Map<BrokenKey, String> broken = new HashMap<>();
    broken.put(new BrokenKey("A-1"), "stored");
    String brokenLookup = broken.get(new BrokenKey("A-1"));
    System.out.println("  BrokenKey overrides equals but NOT hashCode:");
    System.out.println("    put then get with an equal key -> " + brokenLookup + " (LOST!)");
    System.out.println("    reason: default hashCode sends the two keys to different buckets");
    System.out.println();

    Map<CorrectKey, String> correct = new HashMap<>();
    correct.put(new CorrectKey("A-1"), "stored");
    String correctLookup = correct.get(new CorrectKey("A-1"));
    System.out.println("  CorrectKey overrides both:");
    System.out.println("    put then get with an equal key -> " + correctLookup + " (found)");
    System.out.println();

    CorrectKey first = new CorrectKey("X");
    CorrectKey second = new CorrectKey("X");
    System.out.println("  invariant: equal objects share a hashCode");
    System.out.println("    first.equals(second) = " + first.equals(second));
    System.out.println(
        "    first.hashCode() == second.hashCode() = " + (first.hashCode() == second.hashCode()));
  }
}
