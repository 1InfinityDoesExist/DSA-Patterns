package com.codivora.education.unionfind.kruskal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class KruskalMst {

  private final int[] parent;
  private final int[] rank;

  private KruskalMst(int n) {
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

  static int minimumSpanningTree(int vertices, int[][] edges, List<int[]> chosen) {
    int[][] sorted = edges.clone();
    Arrays.sort(sorted, (a, b) -> Integer.compare(a[2], b[2]));
    KruskalMst dsu = new KruskalMst(vertices);
    int total = 0;
    for (int[] edge : sorted) {
      if (dsu.union(edge[0], edge[1])) {
        chosen.add(edge);
        total += edge[2];
        if (chosen.size() == vertices - 1) {
          break;
        }
      }
    }
    return total;
  }

  public static void main(String[] args) {
    System.out.println("=== Kruskal's MST: sort edges, add if union says no cycle ===");
    System.out.println("  V=4 edges: 0-1(1) 1-2(2) 0-2(3) 1-3(4) 2-3(5)");
    System.out.println();

    int[][] edges = {{0, 1, 1}, {1, 2, 2}, {0, 2, 3}, {1, 3, 4}, {2, 3, 5}};
    List<int[]> chosen = new ArrayList<>();
    int total = minimumSpanningTree(4, edges, chosen);
    System.out.println("  chosen edges (cheapest-first, skipping cycles):");
    for (int[] edge : chosen) {
      System.out.println("    " + edge[0] + "-" + edge[1] + " weight " + edge[2]);
    }
    System.out.println("  total weight = " + total + "  (0-2 at 3 and 2-3 at 5 skipped as cycles)");
    System.out.println();

    System.out.println("  edge cases:");
    List<int[]> single = new ArrayList<>();
    System.out.println(
        "    single vertex, no edges -> total "
            + minimumSpanningTree(1, new int[0][0], single)
            + ", edges "
            + single.size());
    List<int[]> two = new ArrayList<>();
    System.out.println(
        "    two vertices, one edge  -> total "
            + minimumSpanningTree(2, new int[][] {{0, 1, 7}}, two));
  }
}
