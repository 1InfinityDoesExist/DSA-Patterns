package com.codivora.education.hashing.scratch;

public final class ChainingHashMap {

  private static final class Entry {
    final String key;
    String value;
    Entry next;

    Entry(String key, String value) {
      this.key = key;
      this.value = value;
    }
  }

  private static final double LOAD_FACTOR = 0.75;
  private Entry[] buckets;
  private int size;

  ChainingHashMap(int initialCapacity) {
    buckets = new Entry[initialCapacity];
  }

  private int indexFor(String key, int capacity) {
    int hash = key.hashCode();
    hash ^= (hash >>> 16);
    return (capacity - 1) & hash;
  }

  void put(String key, String value) {
    int probe = indexFor(key, buckets.length);
    for (Entry e = buckets[probe]; e != null; e = e.next) {
      if (e.key.equals(key)) {
        e.value = value;
        return;
      }
    }
    if ((double) (size + 1) / buckets.length > LOAD_FACTOR) {
      resize();
    }
    int index = indexFor(key, buckets.length);
    Entry head = buckets[index];
    Entry inserted = new Entry(key, value);
    inserted.next = head;
    buckets[index] = inserted;
    size++;
    String collision = head == null ? "" : " (collision -> chained)";
    System.out.printf("    put(%s) -> bucket %d%s%n", key, index, collision);
  }

  String get(String key) {
    int index = indexFor(key, buckets.length);
    for (Entry e = buckets[index]; e != null; e = e.next) {
      if (e.key.equals(key)) {
        return e.value;
      }
    }
    return null;
  }

  private void resize() {
    int newCapacity = buckets.length * 2;
    System.out.printf(
        "    resize: %d -> %d buckets, rehashing %d entries%n", buckets.length, newCapacity, size);
    Entry[] old = buckets;
    buckets = new Entry[newCapacity];
    for (Entry bucket : old) {
      for (Entry e = bucket; e != null; e = e.next) {
        int index = indexFor(e.key, newCapacity);
        Entry moved = new Entry(e.key, e.value);
        moved.next = buckets[index];
        buckets[index] = moved;
      }
    }
  }

  void printBuckets() {
    for (int i = 0; i < buckets.length; i++) {
      StringBuilder chain = new StringBuilder();
      for (Entry e = buckets[i]; e != null; e = e.next) {
        chain.append('[').append(e.key).append('=').append(e.value).append(']');
      }
      System.out.printf("    bucket %2d: %s%n", i, chain.length() == 0 ? "-" : chain.toString());
    }
  }

  int size() {
    return size;
  }

  public static void main(String[] args) {
    System.out.println("=== HashMap From Scratch: buckets, chaining, load factor, resize ===");

    ChainingHashMap map = new ChainingHashMap(4);
    String[][] pairs = {
      {"apple", "red"},
      {"banana", "yellow"},
      {"grape", "purple"},
      {"lemon", "yellow"},
      {"lime", "green"},
      {"cherry", "red"}
    };
    for (String[] pair : pairs) {
      map.put(pair[0], pair[1]);
    }
    System.out.println();
    System.out.println("  final layout (size=" + map.size() + "):");
    map.printBuckets();
    System.out.println();

    System.out.println("  get(grape) = " + map.get("grape"));
    map.put("apple", "green");
    System.out.println("  update apple -> get(apple) = " + map.get("apple"));
    System.out.println("  get(missing) = " + map.get("missing"));
  }
}
