package com.codivora.education.unionfind.dsu;

import java.util.Arrays;

public final class DisjointSet {

  private final int[] parent;
  private final int[] rank;
  private final int[] size;
  private int count;

  DisjointSet(int n) {
    parent = new int[n];
    rank = new int[n];
    size = new int[n];
    count = n;
    for (int i = 0; i < n; i++) {
      parent[i] = i;
      size[i] = 1;
    }
  }

  int find(int x) {
    while (parent[x] != x) {
      parent[x] = parent[parent[x]];
      x = parent[x];
    }
    return x;
  }

  boolean union(int a, int b) {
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
    size[rootA] += size[rootB];
    if (rank[rootA] == rank[rootB]) {
      rank[rootA]++;
    }
    count--;
    return true;
  }

  boolean connected(int a, int b) {
    return find(a) == find(b);
  }

  int componentSize(int x) {
    return size[find(x)];
  }

  int count() {
    return count;
  }

  public static void main(String[] args) {
    System.out.println("=== Disjoint Set Union: path compression + union by rank/size ===");
    System.out.println("  start: 10 singletons, count = 10");
    System.out.println();

    DisjointSet dsu = new DisjointSet(10);
    int[][] unions = {{1, 2}, {2, 3}, {4, 5}, {6, 7}, {5, 6}};
    for (int[] u : unions) {
      boolean merged = dsu.union(u[0], u[1]);
      System.out.println(
          "    union(" + u[0] + "," + u[1] + ") merged=" + merged + " -> count " + dsu.count());
    }
    System.out.println();

    System.out.println("  connectivity queries share a root or not:");
    System.out.println("    connected(1,3) = " + dsu.connected(1, 3) + "  (1-2-3 chain)");
    System.out.println("    connected(4,7) = " + dsu.connected(4, 7) + "  (4-5-6-7 chain)");
    System.out.println("    connected(1,4) = " + dsu.connected(1, 4) + "  (different trees)");
    System.out.println("    componentSize(4) = " + dsu.componentSize(4) + "  (nodes 4,5,6,7)");
    System.out.println();

    System.out.println("  edge cases:");
    System.out.println(
        "    union(1,3) again -> merged=" + dsu.union(1, 3) + "  (already same set, no-op)");
    System.out.println(
        "    find is idempotent: find(2)=" + dsu.find(2) + " find(3)=" + dsu.find(3));
    DisjointSet lone = new DisjointSet(1);
    System.out.println(
        "    single element: connected(0,0)=" + lone.connected(0, 0) + " count=" + lone.count());
    System.out.println("    parent snapshot after compression = " + Arrays.toString(snapshot(dsu)));
  }

  private static int[] snapshot(DisjointSet dsu) {
    int[] roots = new int[8];
    for (int i = 0; i < 8; i++) {
      roots[i] = dsu.find(i);
    }
    return roots;
  }
}
