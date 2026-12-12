package com.codivora.education.graphs.cycle;

import java.util.ArrayList;
import java.util.List;

public final class CycleDetection {

  private static final int WHITE = 0;
  private static final int GRAY = 1;
  private static final int BLACK = 2;

  private CycleDetection() {}

  static boolean hasUndirectedCycle(int vertexCount, int[][] edges) {
    List<List<Integer>> adjacency = build(vertexCount, edges, false);
    boolean[] visited = new boolean[vertexCount];
    for (int start = 0; start < vertexCount; start++) {
      if (!visited[start] && undirectedDfs(start, -1, adjacency, visited)) {
        return true;
      }
    }
    return false;
  }

  private static boolean undirectedDfs(
      int node, int parent, List<List<Integer>> adjacency, boolean[] visited) {
    visited[node] = true;
    for (int neighbor : adjacency.get(node)) {
      if (!visited[neighbor]) {
        if (undirectedDfs(neighbor, node, adjacency, visited)) {
          return true;
        }
      } else if (neighbor != parent) {
        return true;
      }
    }
    return false;
  }

  static boolean hasDirectedCycle(int vertexCount, int[][] edges) {
    List<List<Integer>> adjacency = build(vertexCount, edges, true);
    int[] color = new int[vertexCount];
    for (int start = 0; start < vertexCount; start++) {
      if (color[start] == WHITE && directedDfs(start, adjacency, color)) {
        return true;
      }
    }
    return false;
  }

  private static boolean directedDfs(int node, List<List<Integer>> adjacency, int[] color) {
    color[node] = GRAY;
    for (int neighbor : adjacency.get(node)) {
      if (color[neighbor] == GRAY) {
        return true;
      }
      if (color[neighbor] == WHITE && directedDfs(neighbor, adjacency, color)) {
        return true;
      }
    }
    color[node] = BLACK;
    return false;
  }

  private static List<List<Integer>> build(int vertexCount, int[][] edges, boolean directed) {
    List<List<Integer>> adjacency = new ArrayList<>();
    for (int i = 0; i < vertexCount; i++) {
      adjacency.add(new ArrayList<>());
    }
    for (int[] edge : edges) {
      adjacency.get(edge[0]).add(edge[1]);
      if (!directed) {
        adjacency.get(edge[1]).add(edge[0]);
      }
    }
    return adjacency;
  }

  public static void main(String[] args) {
    System.out.println(
        "=== Cycle detection: undirected (visited-parent) vs directed (3-color) ===");
    System.out.println();

    System.out.println("  UNDIRECTED, ignore the immediate parent edge:");
    int[][] tree = {{0, 1}, {1, 2}, {2, 3}};
    int[][] ring = {{0, 1}, {1, 2}, {2, 3}, {3, 0}};
    System.out.println("    chain 0-1-2-3        -> " + hasUndirectedCycle(4, tree));
    System.out.println("    ring 0-1-2-3-0       -> " + hasUndirectedCycle(4, ring));
    System.out.println();

    System.out.println("  DIRECTED, an edge into a GRAY (on-stack) node = back edge = cycle:");
    int[][] dag = {{0, 1}, {0, 2}, {1, 3}, {2, 3}};
    int[][] cyclic = {{0, 1}, {1, 2}, {2, 0}};
    System.out.println("    DAG 0->1 0->2 1->3 2->3 -> " + hasDirectedCycle(4, dag));
    System.out.println("    cycle 0->1->2->0        -> " + hasDirectedCycle(3, cyclic));
    System.out.println();

    System.out.println("  edge cases:");
    System.out.println(
        "    self-loop 0->0 (directed) -> " + hasDirectedCycle(1, new int[][] {{0, 0}}));
    System.out.println(
        "    two disjoint edges 0-1 2-3 (undirected) -> "
            + hasUndirectedCycle(4, new int[][] {{0, 1}, {2, 3}}));
  }
}
