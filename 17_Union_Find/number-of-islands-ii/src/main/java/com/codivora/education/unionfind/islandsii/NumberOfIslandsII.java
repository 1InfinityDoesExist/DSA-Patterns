package com.codivora.education.unionfind.islandsii;

import java.util.ArrayList;
import java.util.List;

public final class NumberOfIslandsII {

  private static final int[][] DIRECTIONS = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

  private final int rows;
  private final int cols;
  private final int[] parent;
  private final boolean[] land;
  private int count;

  private NumberOfIslandsII(int rows, int cols) {
    this.rows = rows;
    this.cols = cols;
    this.parent = new int[rows * cols];
    this.land = new boolean[rows * cols];
    for (int i = 0; i < parent.length; i++) {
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

  private int addLand(int row, int col) {
    int id = row * cols + col;
    if (!land[id]) {
      land[id] = true;
      count++;
      for (int[] direction : DIRECTIONS) {
        int nextRow = row + direction[0];
        int nextCol = col + direction[1];
        if (nextRow >= 0
            && nextRow < rows
            && nextCol >= 0
            && nextCol < cols
            && land[nextRow * cols + nextCol]) {
          union(id, nextRow * cols + nextCol);
        }
      }
    }
    return count;
  }

  static List<Integer> islandsAfterEach(int rows, int cols, int[][] positions) {
    NumberOfIslandsII grid = new NumberOfIslandsII(rows, cols);
    List<Integer> result = new ArrayList<>();
    for (int[] position : positions) {
      result.add(grid.addLand(position[0], position[1]));
    }
    return result;
  }

  public static void main(String[] args) {
    System.out.println(
        "=== Number of Islands II: streaming union of added land cells (LC 305) ===");
    System.out.println("  3x3 grid, land added one cell at a time");
    System.out.println();

    int[][] positions = {{0, 0}, {0, 1}, {1, 2}, {2, 1}, {1, 1}};
    System.out.println("  add (0,0)(0,1)(1,2)(2,1)(1,1):");
    System.out.println("    islands after each = " + islandsAfterEach(3, 3, positions));
    System.out.println("    last (1,1) bridges four separate pieces down to one island");
    System.out.println();

    System.out.println("  edge cases:");
    System.out.println(
        "    add same cell twice (0,0),(0,0) -> "
            + islandsAfterEach(3, 3, new int[][] {{0, 0}, {0, 0}}));
    System.out.println(
        "    single cell grid                -> " + islandsAfterEach(1, 1, new int[][] {{0, 0}}));
    System.out.println(
        "    no additions                    -> " + islandsAfterEach(3, 3, new int[0][0]));
  }
}
