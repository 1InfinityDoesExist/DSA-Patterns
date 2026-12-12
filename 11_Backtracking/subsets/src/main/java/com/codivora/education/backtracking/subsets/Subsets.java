package com.codivora.education.backtracking.subsets;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class Subsets {

  private Subsets() {}

  static List<List<Integer>> subsets(int[] nums) {
    List<List<Integer>> result = new ArrayList<>();
    backtrack(nums, 0, new ArrayList<>(), result);
    return result;
  }

  private static void backtrack(
      int[] nums, int start, List<Integer> path, List<List<Integer>> result) {
    result.add(new ArrayList<>(path));
    System.out.printf("    record %s%n", path);
    for (int i = start; i < nums.length; i++) {
      path.add(nums[i]);
      System.out.printf("      choose %d -> %s%n", nums[i], path);
      backtrack(nums, i + 1, path, result);
      path.remove(path.size() - 1);
      System.out.printf("      un-choose %d -> %s%n", nums[i], path);
    }
  }

  static List<List<Integer>> subsetsWithDup(int[] nums) {
    Arrays.sort(nums);
    List<List<Integer>> result = new ArrayList<>();
    backtrackDedup(nums, 0, new ArrayList<>(), result);
    return result;
  }

  private static void backtrackDedup(
      int[] nums, int start, List<Integer> path, List<List<Integer>> result) {
    result.add(new ArrayList<>(path));
    for (int i = start; i < nums.length; i++) {
      if (i > start && nums[i] == nums[i - 1]) {
        System.out.printf("      skip duplicate %d at depth start=%d%n", nums[i], start);
        continue;
      }
      path.add(nums[i]);
      backtrackDedup(nums, i + 1, path, result);
      path.remove(path.size() - 1);
    }
  }

  public static void main(String[] args) {
    System.out.println("=== Subsets (LC 78): start-index template, record at EVERY node ===");
    System.out.println("  each element is a coin flip (in/out); n flips -> 2^n subsets.");
    System.out.println();

    int[] nums = {1, 2, 3};
    System.out.println("  input " + Arrays.toString(nums) + " — DFS trace:");
    List<List<Integer>> all = subsets(nums);
    System.out.println("  result (" + all.size() + " subsets): " + all);
    System.out.println();

    System.out.println("=== Subsets II (LC 90): duplicates in input ===");
    System.out.println(
        "  sort first, then skip a value equal to its left neighbor at the SAME depth.");
    int[] dup = {1, 2, 2};
    System.out.println("  input " + Arrays.toString(dup) + ":");
    List<List<Integer>> deduped = subsetsWithDup(dup);
    System.out.println("  result (" + deduped.size() + " subsets, no repeats): " + deduped);
    System.out.println();

    System.out.println("  edge cases:");
    System.out.println("    empty [] -> " + subsets(new int[] {}));
    System.out.println("    single [7] -> " + subsets(new int[] {7}));
  }
}
