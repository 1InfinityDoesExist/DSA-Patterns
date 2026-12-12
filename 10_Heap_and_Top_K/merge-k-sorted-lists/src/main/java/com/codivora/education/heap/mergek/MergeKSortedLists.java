package com.codivora.education.heap.mergek;

import java.util.PriorityQueue;

public final class MergeKSortedLists {

  private MergeKSortedLists() {}

  static final class Node {
    final int value;
    Node next;

    Node(int value) {
      this.value = value;
    }
  }

  static Node mergeKLists(Node[] lists) {
    PriorityQueue<Node> heap = new PriorityQueue<>((a, b) -> Integer.compare(a.value, b.value));
    for (Node head : lists) {
      if (head != null) {
        heap.offer(head);
      }
    }
    Node dummy = new Node(-1);
    Node tail = dummy;
    while (!heap.isEmpty()) {
      Node winner = heap.poll();
      System.out.printf(
          "    poll smallest head %d (heap now holds %d heads)%n", winner.value, heap.size());
      tail.next = winner;
      tail = winner;
      if (winner.next != null) {
        heap.offer(winner.next);
      }
    }
    return dummy.next;
  }

  static Node build(int[] values) {
    Node dummy = new Node(-1);
    Node tail = dummy;
    for (int value : values) {
      tail.next = new Node(value);
      tail = tail.next;
    }
    return dummy.next;
  }

  static String render(Node head) {
    StringBuilder sb = new StringBuilder();
    for (Node node = head; node != null; node = node.next) {
      sb.append(node.value);
      if (node.next != null) {
        sb.append("->");
      }
    }
    return sb.length() == 0 ? "(empty)" : sb.toString();
  }

  public static void main(String[] args) {
    System.out.println("=== Merge K sorted lists (LC 23): a rolling min over K current heads ===");
    System.out.println("  min-heap of the K head nodes: poll the winner, push its successor.");
    System.out.println("  N total nodes x log k per op -> O(N log k), space O(k).");
    System.out.println();

    Node[] lists = {
      build(new int[] {1, 4, 5}), build(new int[] {1, 3, 4}), build(new int[] {2, 6})
    };
    System.out.println("  lists: 1->4->5 , 1->3->4 , 2->6");
    Node merged = mergeKLists(lists);
    System.out.println("  merged = " + render(merged));
    System.out.println();

    System.out.println("  edge: empty list array");
    System.out.println("  merged = " + render(mergeKLists(new Node[] {})));
    System.out.println();

    System.out.println("  edge: some null lists {null, 3->7, null}");
    Node merged2 = mergeKLists(new Node[] {null, build(new int[] {3, 7}), null});
    System.out.println("  merged = " + render(merged2));
  }
}
