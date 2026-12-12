package com.codivora.education.hashing.lru;

import java.util.HashMap;
import java.util.Map;

public final class LruCache {

  private static final class Node {
    final int key;
    int value;
    Node prev;
    Node next;

    Node(int key, int value) {
      this.key = key;
      this.value = value;
    }
  }

  private final int capacity;
  private final Map<Integer, Node> index = new HashMap<>();
  private final Node head = new Node(0, 0);
  private final Node tail = new Node(0, 0);

  LruCache(int capacity) {
    this.capacity = capacity;
    head.next = tail;
    tail.prev = head;
  }

  int get(int key) {
    Node node = index.get(key);
    if (node == null) {
      System.out.printf("    get(%d) -> MISS%n", key);
      return -1;
    }
    moveToFront(node);
    System.out.printf("    get(%d) -> %d (now most-recent)%n", key, node.value);
    return node.value;
  }

  void put(int key, int value) {
    Node existing = index.get(key);
    if (existing != null) {
      existing.value = value;
      moveToFront(existing);
      System.out.printf("    put(%d,%d) -> update%n", key, value);
      return;
    }
    if (index.size() == capacity) {
      Node evicted = tail.prev;
      remove(evicted);
      index.remove(evicted.key);
      System.out.printf("    put(%d,%d) -> evict least-recent key %d%n", key, value, evicted.key);
    } else {
      System.out.printf("    put(%d,%d) -> insert%n", key, value);
    }
    Node node = new Node(key, value);
    index.put(key, node);
    addToFront(node);
  }

  private void moveToFront(Node node) {
    remove(node);
    addToFront(node);
  }

  private void addToFront(Node node) {
    node.next = head.next;
    node.prev = head;
    head.next.prev = node;
    head.next = node;
  }

  private void remove(Node node) {
    node.prev.next = node.next;
    node.next.prev = node.prev;
  }

  public static void main(String[] args) {
    System.out.println("=== LRU Cache: HashMap + doubly linked list, O(1) get/put ===");

    LruCache cache = new LruCache(2);
    cache.put(1, 10);
    cache.put(2, 20);
    cache.get(1);
    cache.put(3, 30);
    System.out.println("  after evicting 2, get(2) = " + cache.get(2));
    cache.put(4, 40);
    System.out.println("  get(1) = " + cache.get(1));
    System.out.println("  get(3) = " + cache.get(3));
    System.out.println("  get(4) = " + cache.get(4));
  }
}
