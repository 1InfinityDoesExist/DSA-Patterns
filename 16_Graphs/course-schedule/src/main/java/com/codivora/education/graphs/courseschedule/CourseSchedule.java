package com.codivora.education.graphs.courseschedule;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Queue;

public final class CourseSchedule {

  private CourseSchedule() {}

  static int[] findOrder(int courses, int[][] prerequisites) {
    List<List<Integer>> adjacency = new ArrayList<>();
    for (int i = 0; i < courses; i++) {
      adjacency.add(new ArrayList<>());
    }
    int[] inDegree = new int[courses];
    for (int[] prerequisite : prerequisites) {
      int course = prerequisite[0];
      int required = prerequisite[1];
      adjacency.get(required).add(course);
      inDegree[course]++;
    }
    Queue<Integer> queue = new ArrayDeque<>();
    for (int course = 0; course < courses; course++) {
      if (inDegree[course] == 0) {
        queue.add(course);
      }
    }
    int[] order = new int[courses];
    int placed = 0;
    while (!queue.isEmpty()) {
      int course = queue.poll();
      order[placed++] = course;
      for (int next : adjacency.get(course)) {
        if (--inDegree[next] == 0) {
          queue.add(next);
        }
      }
    }
    return placed == courses ? order : new int[0];
  }

  static boolean canFinish(int courses, int[][] prerequisites) {
    return findOrder(courses, prerequisites).length == courses;
  }

  public static void main(String[] args) {
    System.out.println(
        "=== Course Schedule: Kahn's topo sort; processed < V means a cycle (LC 207/210) ===");
    System.out.println();

    int[][] feasible = {{1, 0}, {2, 0}, {3, 1}, {3, 2}};
    System.out.println("  4 courses, prereqs take-0-before-1, 0-before-2, 1&2-before-3:");
    System.out.println("    canFinish = " + canFinish(4, feasible));
    System.out.println("    order     = " + Arrays.toString(findOrder(4, feasible)));
    System.out.println();

    int[][] deadlock = {{0, 1}, {1, 0}};
    System.out.println("  2 courses that require each other (0<->1):");
    System.out.println("    canFinish = " + canFinish(2, deadlock));
    System.out.println(
        "    order     = " + Arrays.toString(findOrder(2, deadlock)) + "  (empty => cycle)");
    System.out.println();

    System.out.println("  edge cases:");
    System.out.println(
        "    no prereqs (3 courses) -> " + Arrays.toString(findOrder(3, new int[0][0])));
    System.out.println(
        "    self-dependency 0->0   -> canFinish " + canFinish(1, new int[][] {{0, 0}}));
  }
}
