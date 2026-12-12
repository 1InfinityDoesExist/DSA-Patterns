package com.codivora.education.fastslow.start;

public final class CycleStart {

  private CycleStart() {}

  static final class Node {
    final int value;
    Node next;

    Node(int value) {
      this.value = value;
    }
  }

  static Node detectCycleStart(Node head) {
    Node slow = head;
    Node fast = head;
    while (fast != null && fast.next != null) {
      slow = slow.next;
      fast = fast.next.next;
      if (slow == fast) {
        System.out.printf("    phase 1 meeting inside cycle at node %s%n", label(slow));
        return resetAndWalk(head, slow);
      }
    }
    System.out.println("    no cycle");
    return null;
  }

  static Node resetAndWalk(Node head, Node meeting) {
    Node walker = head;
    Node chaser = meeting;
    System.out.println("    phase 2: reset one pointer to head, walk both at speed 1");
    while (walker != chaser) {
      System.out.printf("      fromHead=%s fromMeet=%s%n", label(walker), label(chaser));
      walker = walker.next;
      chaser = chaser.next;
    }
    System.out.printf(
        "      fromHead=%s fromMeet=%s -> collide at start%n", label(walker), label(chaser));
    return walker;
  }

  static String label(Node node) {
    return node == null ? "null" : String.valueOf(node.value);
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
        "=== Find cycle start (LC 142): the x = z proof (O(n) time, O(1) space) ===");
    System.out.println("  proof: 2(x+y) = x+y+z+y -> x = z; head->start = meeting->start.");
    System.out.println();

    System.out.println("  list 1->2->3->4->5->6->(back to 3), start should be node 3");
    Node cyclic = buildList(new int[] {1, 2, 3, 4, 5, 6}, 2);
    Node start = detectCycleStart(cyclic);
    System.out.println("  cycle start = " + label(start));
    System.out.println();

    System.out.println("  edge cycle at head: 1->2->3->(back to 1), start should be node 1");
    Node headCycle = buildList(new int[] {1, 2, 3}, 0);
    System.out.println("  cycle start = " + label(detectCycleStart(headCycle)));
    System.out.println();

    System.out.println("  edge no cycle: 1->2->3->null");
    Node acyclic = buildList(new int[] {1, 2, 3}, -1);
    System.out.println("  cycle start = " + label(detectCycleStart(acyclic)));
  }
}
