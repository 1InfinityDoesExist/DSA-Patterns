package com.codivora.education.backtracking.combsum;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class CombinationSum {

  private CombinationSum() {}

  static List<List<Integer>> combinationSum(int[] candidates, int target) {
    Arrays.sort(candidates);
    List<List<Integer>> result = new ArrayList<>();
    backtrack(candidates, 0, target, new ArrayList<>(), result);
    return result;
  }

  private static void backtrack(
      int[] candidates, int start, int remain, List<Integer> path, List<List<Integer>> result) {
    if (remain == 0) {
      result.add(new ArrayList<>(path));
      System.out.printf("    remain=0 -> record %s%n", path);
      return;
    }
    for (int i = start; i < candidates.length; i++) {
      if (candidates[i] > remain) {
        System.out.printf(
            "      prune: %d > remain %d -> BREAK (sorted, rest is bigger)%n",
            candidates[i], remain);
        break;
      }
      path.add(candidates[i]);
      backtrack(candidates, i, remain - candidates[i], path, result);
      path.remove(path.size() - 1);
    }
  }

  static List<List<Integer>> combinationSum2(int[] candidates, int target) {
    Arrays.sort(candidates);
    List<List<Integer>> result = new ArrayList<>();
    backtrackNoReuse(candidates, 0, target, new ArrayList<>(), result);
    return result;
  }

  private static void backtrackNoReuse(
      int[] candidates, int start, int remain, List<Integer> path, List<List<Integer>> result) {
    if (remain == 0) {
      result.add(new ArrayList<>(path));
      return;
    }
    for (int i = start; i < candidates.length; i++) {
      if (i > start && candidates[i] == candidates[i - 1]) {
        continue;
      }
      if (candidates[i] > remain) {
        break;
      }
      path.add(candidates[i]);
      backtrackNoReuse(candidates, i + 1, remain - candidates[i], path, result);
      path.remove(path.size() - 1);
    }
  }

  public static void main(String[] args) {
    System.out.println("=== Combination Sum (LC 39): reuse allowed -> recurse with SAME index ===");
    System.out.println("  sort first; BREAK (not continue) when candidate > remaining target.");
    System.out.println();

    int[] candidates = {2, 3, 6, 7};
    int target = 7;
    System.out.printf("  candidates %s, target %d — trace:%n", Arrays.toString(candidates), target);
    List<List<Integer>> result = combinationSum(candidates, target);
    System.out.println("  result: " + result);
    System.out.println();

    System.out.println("=== Combination Sum II (LC 40): each number used once, no dup combos ===");
    int[] candidates2 = {10, 1, 2, 7, 6, 1, 5};
    int target2 = 8;
    System.out.printf("  candidates %s, target %d:%n", Arrays.toString(candidates2), target2);
    List<List<Integer>> result2 = combinationSum2(candidates2, target2);
    System.out.println("  result: " + result2);
    System.out.println();

    System.out.println("  edge cases:");
    System.out.println(
        "    target 1 with [2,3] (unreachable) -> " + combinationSum(new int[] {2, 3}, 1));
    System.out.println(
        "    target 8 with [2] (only 2+2+2+2) -> " + combinationSum(new int[] {2}, 8));
  }
}
