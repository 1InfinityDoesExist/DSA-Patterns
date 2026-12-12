package com.codivora.education.greedy.jump;

import java.util.Arrays;

public final class JumpGame {

  private JumpGame() {}

  static boolean canReachEnd(int[] nums) {
    int farthest = 0;
    for (int i = 0; i < nums.length; i++) {
      if (i > farthest) {
        return false;
      }
      farthest = Math.max(farthest, i + nums[i]);
    }
    return true;
  }

  static int minJumps(int[] nums) {
    int jumps = 0;
    int currentEnd = 0;
    int farthest = 0;
    for (int i = 0; i < nums.length - 1; i++) {
      farthest = Math.max(farthest, i + nums[i]);
      if (i == currentEnd) {
        jumps++;
        currentEnd = farthest;
      }
    }
    return jumps;
  }

  public static void main(String[] args) {
    System.out.println("=== Jump Game (LC 55/45): track the farthest reach in one pass ===");
    System.out.println(
        "  greedy state: farthest = max index reachable so far (one growing number)");
    System.out.println();

    int[] reachable = {2, 3, 1, 1, 4};
    System.out.println("  nums = " + Arrays.toString(reachable));
    int farthest = 0;
    for (int i = 0; i < reachable.length; i++) {
      farthest = Math.max(farthest, i + reachable[i]);
      System.out.println("    i=" + i + " reach=" + farthest);
    }
    System.out.println("    canReachEnd = " + canReachEnd(reachable));
    System.out.println();

    int[] stuck = {3, 2, 1, 0, 4};
    System.out.println("  nums = " + Arrays.toString(stuck) + "  (the 0 at index 3 is a wall)");
    System.out.println("    canReachEnd = " + canReachEnd(stuck));
    System.out.println();

    System.out.println("  Jump Game II (min jumps, layers = BFS on a number line):");
    System.out.println("    [2,3,1,1,4] -> " + minJumps(reachable) + " jumps");
    System.out.println("    [2,3,0,1,4] -> " + minJumps(new int[] {2, 3, 0, 1, 4}) + " jumps");
    System.out.println();

    System.out.println("  edge cases:");
    System.out.println("    single [0]        -> canReach " + canReachEnd(new int[] {0}));
    System.out.println("    leading zero [0,1]-> canReach " + canReachEnd(new int[] {0, 1}));
    System.out.println("    minJumps single   -> " + minJumps(new int[] {0}));
  }
}
