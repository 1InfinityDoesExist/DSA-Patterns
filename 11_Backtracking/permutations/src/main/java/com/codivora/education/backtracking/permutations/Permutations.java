package com.codivora.education.backtracking.permutations;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class Permutations {

  private Permutations() {}

  static List<List<Integer>> permute(int[] nums) {
    List<List<Integer>> result = new ArrayList<>();
    boolean[] used = new boolean[nums.length];
    backtrack(nums, used, new ArrayList<>(), result);
    return result;
  }

  private static void backtrack(
      int[] nums, boolean[] used, List<Integer> path, List<List<Integer>> result) {
    if (path.size() == nums.length) {
      result.add(new ArrayList<>(path));
      System.out.printf("    leaf -> record %s%n", path);
      return;
    }
    for (int i = 0; i < nums.length; i++) {
      if (used[i]) {
        continue;
      }
      used[i] = true;
      path.add(nums[i]);
      backtrack(nums, used, path, result);
      path.remove(path.size() - 1);
      used[i] = false;
    }
  }

  static List<List<Integer>> permuteUnique(int[] nums) {
    Arrays.sort(nums);
    List<List<Integer>> result = new ArrayList<>();
    boolean[] used = new boolean[nums.length];
    backtrackUnique(nums, used, new ArrayList<>(), result);
    return result;
  }

  private static void backtrackUnique(
      int[] nums, boolean[] used, List<Integer> path, List<List<Integer>> result) {
    if (path.size() == nums.length) {
      result.add(new ArrayList<>(path));
      return;
    }
    for (int i = 0; i < nums.length; i++) {
      if (used[i]) {
        continue;
      }
      if (i > 0 && nums[i] == nums[i - 1] && !used[i - 1]) {
        continue;
      }
      used[i] = true;
      path.add(nums[i]);
      backtrackUnique(nums, used, path, result);
      path.remove(path.size() - 1);
      used[i] = false;
    }
  }

  static List<List<Integer>> permuteBySwap(int[] nums) {
    List<List<Integer>> result = new ArrayList<>();
    swap(nums, 0, result);
    return result;
  }

  private static void swap(int[] nums, int fixed, List<List<Integer>> result) {
    if (fixed == nums.length) {
      List<Integer> snapshot = new ArrayList<>();
      for (int value : nums) {
        snapshot.add(value);
      }
      result.add(snapshot);
      return;
    }
    for (int i = fixed; i < nums.length; i++) {
      swapInPlace(nums, fixed, i);
      swap(nums, fixed + 1, result);
      swapInPlace(nums, fixed, i);
    }
  }

  private static void swapInPlace(int[] nums, int a, int b) {
    int temp = nums[a];
    nums[a] = nums[b];
    nums[b] = temp;
  }

  public static void main(String[] args) {
    System.out.println("=== Permutations (LC 46): used[] over ALL unused; n! leaves ===");
    System.out.println("  order matters, so every not-yet-used element is a choice at each depth.");
    System.out.println();

    int[] nums = {1, 2, 3};
    System.out.println("  input " + Arrays.toString(nums) + " — DFS trace (record at leaves):");
    List<List<Integer>> all = permute(nums);
    System.out.println("  result (" + all.size() + " = 3! perms): " + all);
    System.out.println();

    System.out.println("=== Permutations II (LC 47): duplicates ===");
    System.out.println(
        "  sort; among equal values only the first UNUSED one may start a branch here.");
    int[] dup = {1, 1, 2};
    System.out.println("  input " + Arrays.toString(dup) + ":");
    List<List<Integer>> unique = permuteUnique(dup);
    System.out.println("  result (" + unique.size() + " distinct perms): " + unique);
    System.out.println();

    System.out.println("=== Swap engine: in-place, no used[], swap-back IS the un-choose ===");
    List<List<Integer>> swapped = permuteBySwap(new int[] {1, 2, 3});
    System.out.println("  result (" + swapped.size() + "): " + swapped);
    System.out.println();

    System.out.println("  edge cases:");
    System.out.println("    single [9] -> " + permute(new int[] {9}));
  }
}
