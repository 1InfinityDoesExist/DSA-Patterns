package com.codivora.education.unionfind.provinces;

public final class NumberOfProvinces {

  private final int[] parent;
  private int count;

  private NumberOfProvinces(int n) {
    parent = new int[n];
    count = n;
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

  private void union(int a, int b) {
    int rootA = find(a);
    int rootB = find(b);
    if (rootA != rootB) {
      parent[rootB] = rootA;
      count--;
    }
  }

  static int provinces(int[][] isConnected) {
    int n = isConnected.length;
    NumberOfProvinces dsu = new NumberOfProvinces(n);
    for (int i = 0; i < n; i++) {
      for (int j = i + 1; j < n; j++) {
        if (isConnected[i][j] == 1) {
          dsu.union(i, j);
        }
      }
    }
    return dsu.count;
  }

  public static void main(String[] args) {
    System.out.println(
        "=== Number of Provinces: union the friendship matrix, count roots (LC 547) ===");
    System.out.println();

    int[][] matrix = {
      {1, 1, 0},
      {1, 1, 0},
      {0, 0, 1}
    };
    System.out.println("  isConnected = 0-1 friends, 2 alone");
    System.out.println("    provinces = " + provinces(matrix) + "  ({0,1} and {2})");
    System.out.println();

    System.out.println("  edge cases:");
    int[][] allSeparate = {
      {1, 0, 0},
      {0, 1, 0},
      {0, 0, 1}
    };
    System.out.println("    nobody connected     -> " + provinces(allSeparate) + " provinces");
    int[][] allTogether = {
      {1, 1, 1},
      {1, 1, 1},
      {1, 1, 1}
    };
    System.out.println("    everyone connected   -> " + provinces(allTogether) + " province");
    System.out.println("    single city          -> " + provinces(new int[][] {{1}}) + " province");
  }
}
