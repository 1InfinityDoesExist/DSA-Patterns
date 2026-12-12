package com.codivora.education.hashing.openaddressing;

public final class LinearProbingMap {

  private static final double LOAD_FACTOR = 0.5;
  private String[] keys;
  private String[] values;
  private int size;

  LinearProbingMap(int capacity) {
    keys = new String[capacity];
    values = new String[capacity];
  }

  private int hash(String key, int capacity) {
    int h = key.hashCode();
    h ^= (h >>> 16);
    return (capacity - 1) & h;
  }

  void put(String key, String value) {
    if ((double) (size + 1) / keys.length > LOAD_FACTOR) {
      resize();
    }
    int index = hash(key, keys.length);
    int probes = 0;
    while (keys[index] != null && !keys[index].equals(key)) {
      index = (index + 1) & (keys.length - 1);
      probes++;
    }
    if (keys[index] == null) {
      size++;
    }
    keys[index] = key;
    values[index] = value;
    System.out.printf("    put(%s) -> slot %d after %d probe(s)%n", key, index, probes);
  }

  String get(String key) {
    int index = hash(key, keys.length);
    while (keys[index] != null) {
      if (keys[index].equals(key)) {
        return values[index];
      }
      index = (index + 1) & (keys.length - 1);
    }
    return null;
  }

  private void resize() {
    int newCapacity = keys.length * 2;
    System.out.printf(
        "    resize: %d -> %d slots, rehashing %d entries%n", keys.length, newCapacity, size);
    String[] oldKeys = keys;
    String[] oldValues = values;
    keys = new String[newCapacity];
    values = new String[newCapacity];
    size = 0;
    for (int i = 0; i < oldKeys.length; i++) {
      if (oldKeys[i] != null) {
        put(oldKeys[i], oldValues[i]);
      }
    }
  }

  public static void main(String[] args) {
    System.out.println("=== Open Addressing (linear probing): collisions resolved in-table ===");
    System.out.println("  contrast with chaining: no linked lists, but tighter load factor (0.5)");
    System.out.println();

    LinearProbingMap map = new LinearProbingMap(8);
    String[][] pairs = {{"one", "1"}, {"two", "2"}, {"three", "3"}, {"four", "4"}, {"five", "5"}};
    for (String[] pair : pairs) {
      map.put(pair[0], pair[1]);
    }
    System.out.println();

    System.out.println("  get(three) = " + map.get("three"));
    System.out.println("  get(five) = " + map.get("five"));
    System.out.println("  get(absent) = " + map.get("absent"));
  }
}
