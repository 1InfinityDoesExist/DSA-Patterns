package com.codivora.education.backtracking.nqueens;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public final class NQueens {

  private final int n;
  private final int[] placement;
  private final Set<Integer> cols = new HashSet<>();
  private final Set<Integer> diag = new HashSet<>();
  private final Set<Integer> antiDiag = new HashSet<>();
  private final List<List<String>> solutions = new ArrayList<>();
  private boolean trace;

  NQueens(int n) {
    this.n = n;
    this.placement = new int[n];
  }

  List<List<String>> solve(boolean trace) {
    this.trace = trace;
    place(0);
    return solutions;
  }

  private void place(int row) {
    if (row == n) {
      solutions.add(render());
      if (trace) {
        System.out.printf(
            "    solution %d: columns %s%n", solutions.size(), Arrays.toString(placement));
      }
      return;
    }
    for (int col = 0; col < n; col++) {
      if (cols.contains(col) || diag.contains(row - col) || antiDiag.contains(row + col)) {
        continue;
      }
      cols.add(col);
      diag.add(row - col);
      antiDiag.add(row + col);
      placement[row] = col;
      place(row + 1);
      cols.remove(col);
      diag.remove(row - col);
      antiDiag.remove(row + col);
    }
  }

  private List<String> render() {
    List<String> board = new ArrayList<>();
    for (int row = 0; row < n; row++) {
      StringBuilder line = new StringBuilder();
      for (int col = 0; col < n; col++) {
        line.append(placement[row] == col ? 'Q' : '.');
      }
      board.add(line.toString());
    }
    return board;
  }

  public static void main(String[] args) {
    System.out.println("=== N-Queens (LC 51): one queen per row; three sets prune diagonals ===");
    System.out.println("  safe = column free AND (row-col) free AND (row+col) free.");
    System.out.println("  choose adds to all three sets; un-choose removes from all three.");
    System.out.println();

    System.out.println("  n=4 solutions (column index per row):");
    NQueens four = new NQueens(4);
    List<List<String>> four4 = four.solve(true);
    System.out.println();
    System.out.println("  first n=4 board:");
    for (String line : four4.get(0)) {
      System.out.println("    " + line);
    }
    System.out.println();

    System.out.println("  solution counts (classic sequence):");
    for (int n = 1; n <= 8; n++) {
      int count = new NQueens(n).solve(false).size();
      System.out.printf("    n=%d -> %d solution(s)%n", n, count);
    }
    System.out.println();
    System.out.println("  edge case n=2 and n=3 have ZERO solutions (no safe placement).");
  }
}
