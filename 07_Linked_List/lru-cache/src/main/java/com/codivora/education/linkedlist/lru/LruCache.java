package com.codivora.education.linkedlist.lru;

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
      System.out.printf("    get(%d) -> miss%n", key);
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
      System.out.printf("    put(%d,%d) -> updated%n", key, value);
      return;
    }
    if (index.size() == capacity) {
      Node lru = tail.prev;
      unlink(lru);
      index.remove(lru.key);
      System.out.printf("    put(%d,%d) -> evict least-recent key %d%n", key, value, lru.key);
    } else {
      System.out.printf("    put(%d,%d) -> insert%n", key, value);
    }
    Node node = new Node(key, value);
    index.put(key, node);
    linkFront(node);
  }

  private void moveToFront(Node node) {
    unlink(node);
    linkFront(node);
  }

  private void unlink(Node node) {
    node.prev.next = node.next;
    node.next.prev = node.prev;
  }

  private void linkFront(Node node) {
    node.next = head.next;
    node.prev = head;
    head.next.prev = node;
    head.next = node;
  }

  String order() {
    StringBuilder sb = new StringBuilder("[");
    for (Node node = head.next; node != tail; node = node.next) {
      sb.append(node.key).append('=').append(node.value);
      if (node.next != tail) {
        sb.append(", ");
      }
    }
    return sb.append("]").toString();
  }

  public static void main(String[] args) {
    System.out.println("=== LRU cache (LC 146): HashMap + doubly-linked list, O(1) get/put ===");
    System.out.println("  map gives O(1) lookup; the DLL keeps recency order for O(1) eviction.");
    System.out.println();

    LruCache cache = new LruCache(2);
    System.out.println("  capacity = 2 (front = most-recent)");
    cache.put(1, 10);
    System.out.println("    order = " + cache.order());
    cache.put(2, 20);
    System.out.println("    order = " + cache.order());
    cache.get(1);
    System.out.println("    order = " + cache.order());
    cache.put(3, 30);
    System.out.println("    order = " + cache.order());
    System.out.println("    get(2) = " + cache.get(2) + " (evicted)");
    cache.put(4, 40);
    System.out.println("    order = " + cache.order());
    System.out.println("    get(1) = " + cache.get(1) + " (evicted)");
    System.out.println("    get(3) = " + cache.get(3));
    System.out.println("    get(4) = " + cache.get(4));
  }
}
