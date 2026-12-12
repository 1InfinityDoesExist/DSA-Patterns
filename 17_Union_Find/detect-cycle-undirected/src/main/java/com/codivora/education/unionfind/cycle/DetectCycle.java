package com.codivora.education.unionfind.cycle;

public final class DetectCycle {

  private final int[] parent;
  private final int[] rank;

  private DetectCycle(int n) {
    parent = new int[n];
    rank = new int[n];
    for (int i = 0; i < n; i++) {
      parent[i] = i;
    }
  }

  private int find(int x) {
    while (parent[x] != x) {
      parent[x] = parent[parent[x]];
      x = parent[x];
    }
    return x;
  }

  private boolean union(int a, int b) {
    int rootA = find(a);
    int rootB = find(b);
    if (rootA == rootB) {
      return false;
    }
    if (rank[rootA] < rank[rootB]) {
      int temp = rootA;
      rootA = rootB;
      rootB = temp;
    }
    parent[rootB] = rootA;
    if (rank[rootA] == rank[rootB]) {
      rank[rootA]++;
    }
    return true;
  }

  static boolean hasCycle(int vertices, int[][] edges) {
    DetectCycle dsu = new DetectCycle(vertices);
    for (int[] edge : edges) {
      if (!dsu.union(edge[0], edge[1])) {
        return true;
      }
    }
    return false;
  }

  static int[] firstCycleEdge(int vertices, int[][] edges) {
    DetectCycle dsu = new DetectCycle(vertices);
    for (int[] edge : edges) {
      if (!dsu.union(edge[0], edge[1])) {
        return edge;
      }
    }
    return new int[0];
  }

  public static void main(String[] args) {
    System.out.println(
        "=== Detect Cycle (undirected) via Union-Find: an edge inside one set closes a loop ===");
    System.out.println();

    int[][] cyclic = {{0, 1}, {1, 2}, {2, 0}};
    System.out.println("  V=3 edges 0-1, 1-2, 2-0  (a triangle)");
    for (int[] edge : cyclic) {
      System.out.println("    process " + edge[0] + "-" + edge[1]);
    }
    int[] closing = firstCycleEdge(3, cyclic);
    System.out.println(
        "    hasCycle = "
            + hasCycle(3, cyclic)
            + "  (edge "
            + closing[0]
            + "-"
            + closing[1]
            + " joins two nodes already in one set)");
    System.out.println();

    int[][] acyclic = {{0, 1}, {1, 2}, {2, 3}};
    System.out.println("  V=4 edges 0-1, 1-2, 2-3  (a path, no loop)");
    System.out.println("    hasCycle = " + hasCycle(4, acyclic));
    System.out.println();

    System.out.println("  edge cases:");
    System.out.println("    no edges          -> hasCycle " + hasCycle(4, new int[0][0]));
    System.out.println(
        "    single self edge  -> hasCycle "
            + hasCycle(2, new int[][] {{0, 0}})
            + "  (0-0 unions 0 with itself)");
    System.out.println(
        "    forest of trees   -> hasCycle " + hasCycle(6, new int[][] {{0, 1}, {2, 3}, {4, 5}}));
    System.out.println(
        "    parallel edge 0-1,0-1 -> hasCycle " + hasCycle(2, new int[][] {{0, 1}, {0, 1}}));
  }
}
