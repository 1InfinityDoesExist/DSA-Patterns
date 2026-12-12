package com.codivora.education.graphs.bipartite;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;

public final class BipartiteCheck {

  private BipartiteCheck() {}

  static boolean isBipartite(int[][] adjacency) {
    int vertexCount = adjacency.length;
    int[] color = new int[vertexCount];
    Arrays.fill(color, -1);
    for (int start = 0; start < vertexCount; start++) {
      if (color[start] == -1 && !colorComponent(start, adjacency, color)) {
        return false;
      }
    }
    return true;
  }

  private static boolean colorComponent(int start, int[][] adjacency, int[] color) {
    Queue<Integer> queue = new ArrayDeque<>();
    color[start] = 0;
    queue.add(start);
    while (!queue.isEmpty()) {
      int node = queue.poll();
      for (int neighbor : adjacency[node]) {
        if (color[neighbor] == -1) {
          color[neighbor] = 1 - color[node];
          queue.add(neighbor);
        } else if (color[neighbor] == color[node]) {
          return false;
        }
      }
    }
    return true;
  }

  public static void main(String[] args) {
    System.out.println(
        "=== Bipartite check: 2-color via BFS; same-color conflict = odd cycle (LC 785) ===");
    System.out.println();

    int[][] evenCycle = {{1, 3}, {0, 2}, {1, 3}, {0, 2}};
    System.out.println(
        "  square 0-1-2-3-0 (even cycle) -> "
            + isBipartite(evenCycle)
            + "  (two colors alternate)");

    int[][] triangle = {{1, 2}, {0, 2}, {0, 1}};
    System.out.println(
        "  triangle 0-1-2-0 (odd cycle)  -> " + isBipartite(triangle) + "  (color clash)");
    System.out.println();

    System.out.println("  edge cases:");
    int[][] empty = {{}, {}, {}};
    System.out.println("    3 isolated nodes -> " + isBipartite(empty));
    int[][] disconnected = {{1}, {0}, {3}, {2}};
    System.out.println("    two separate edges (0-1, 2-3) -> " + isBipartite(disconnected));
    int[][] single = {{}};
    System.out.println("    single node -> " + isBipartite(single));
  }
}
