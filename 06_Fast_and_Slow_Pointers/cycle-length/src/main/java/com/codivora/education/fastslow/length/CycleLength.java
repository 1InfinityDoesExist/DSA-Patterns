package com.codivora.education.fastslow.length;

public final class CycleLength {

  private CycleLength() {}

  static final class Node {
    final int value;
    Node next;

    Node(int value) {
      this.value = value;
    }
  }

  static int cycleLength(Node head) {
    Node meeting = findMeeting(head);
    if (meeting == null) {
      System.out.println("    no cycle -> length 0");
      return 0;
    }
    System.out.printf("    park one pointer at meeting node %s, lap the other%n", meeting.value);
    int length = 1;
    Node runner = meeting.next;
    while (runner != meeting) {
      System.out.printf("      hop %d -> node %s%n", length, runner.value);
      runner = runner.next;
      length++;
    }
    System.out.printf("      back at %s after %d hops%n", meeting.value, length);
    return length;
  }

  static Node findMeeting(Node head) {
    Node slow = head;
    Node fast = head;
    while (fast != null && fast.next != null) {
      slow = slow.next;
      fast = fast.next.next;
      if (slow == fast) {
        return slow;
      }
    }
    return null;
  }

  static Node buildList(int[] values, int cycleIndex) {
    Node dummy = new Node(-1);
    Node tail = dummy;
    Node cycleTarget = null;
    for (int i = 0; i < values.length; i++) {
      tail.next = new Node(values[i]);
      tail = tail.next;
      if (i == cycleIndex) {
        cycleTarget = tail;
      }
    }
    tail.next = cycleTarget;
    return dummy.next;
  }

  public static void main(String[] args) {
    System.out.println(
        "=== Cycle length: park one pointer, lap the other (O(n) time, O(1) space) ===");

    System.out.println("  list 1->2->3->4->5->(back to 3), loop = {3,4,5}, expect length 3");
    Node cyclic = buildList(new int[] {1, 2, 3, 4, 5}, 2);
    System.out.println("  cycle length = " + cycleLength(cyclic));
    System.out.println();

    System.out.println("  edge whole list is the loop: 1->2->3->4->(back to 1), expect length 4");
    Node fullLoop = buildList(new int[] {1, 2, 3, 4}, 0);
    System.out.println("  cycle length = " + cycleLength(fullLoop));
    System.out.println();

    System.out.println("  edge no cycle: 1->2->3->null, expect length 0");
    Node acyclic = buildList(new int[] {1, 2, 3}, -1);
    System.out.println("  cycle length = " + cycleLength(acyclic));
  }
}
