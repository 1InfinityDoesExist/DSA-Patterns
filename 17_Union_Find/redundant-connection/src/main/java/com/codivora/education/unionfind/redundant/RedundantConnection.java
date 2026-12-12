package com.codivora.education.unionfind.redundant;

import java.util.Arrays;

public final class RedundantConnection {

  private final int[] parent;

  private RedundantConnection(int n) {
    parent = new int[n];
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
    parent[rootB] = rootA;
    return true;
  }

  static int[] findRedundant(int[][] edges) {
    RedundantConnection dsu = new RedundantConnection(edges.length + 1);
    for (int[] edge : edges) {
      if (!dsu.union(edge[0], edge[1])) {
        return edge;
      }
    }
    return new int[0];
  }

  public static void main(String[] args) {
    System.out.println(
        "=== Redundant Connection: first edge whose endpoints already share a root (LC 684) ===");
    System.out.println();

    int[][] edges = {{1, 2}, {1, 3}, {2, 3}};
    System.out.println("  edges 1-2, 1-3, 2-3  (a triangle: one edge too many)");
    System.out.println(
        "    redundant = " + Arrays.toString(findRedundant(edges)) + "  (2-3 closes the loop)");
    System.out.println();

    int[][] longer = {{1, 2}, {2, 3}, {3, 4}, {1, 4}, {1, 5}};
    System.out.println("  edges 1-2, 2-3, 3-4, 1-4, 1-5:");
    System.out.println(
        "    redundant = "
            + Arrays.toString(findRedundant(longer))
            + "  (1-4 closes the 1-2-3-4 loop)");
    System.out.println();

    System.out.println("  edge cases:");
    System.out.println(
        "    tree with no extra edge -> "
            + Arrays.toString(findRedundant(new int[][] {{1, 2}, {2, 3}}))
            + "  (empty: no cycle)");
    System.out.println(
        "    two-node self loop 1-2,1-2 -> "
            + Arrays.toString(findRedundant(new int[][] {{1, 2}, {1, 2}})));
  }
}
