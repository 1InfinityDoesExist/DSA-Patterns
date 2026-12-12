package com.codivora.education.twopointers.threesum;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class ThreeSum {

  private ThreeSum() {}

  static List<List<Integer>> threeSum(int[] nums) {
    Arrays.sort(nums);
    System.out.println("  sorted = " + Arrays.toString(nums));
    List<List<Integer>> triplets = new ArrayList<>();
    for (int i = 0; i < nums.length - 2; i++) {
      if (i > 0 && nums[i] == nums[i - 1]) {
        continue;
      }
      if (nums[i] > 0) {
        break;
      }
      int left = i + 1;
      int right = nums.length - 1;
      while (left < right) {
        int sum = nums[i] + nums[left] + nums[right];
        if (sum == 0) {
          triplets.add(List.of(nums[i], nums[left], nums[right]));
          System.out.printf("    triplet [%d, %d, %d]%n", nums[i], nums[left], nums[right]);
          left++;
          right--;
          while (left < right && nums[left] == nums[left - 1]) {
            left++;
          }
          while (left < right && nums[right] == nums[right + 1]) {
            right--;
          }
        } else if (sum < 0) {
          left++;
        } else {
          right--;
        }
      }
    }
    return triplets;
  }

  public static void main(String[] args) {
    System.out.println("=== 3Sum: fix one, converge the rest, three dedup rules (O(n^2)) ===");

    int[] nums = {-1, 0, 1, 2, -1, -4};
    System.out.println("  input = " + Arrays.toString(nums));
    System.out.println("  triplets summing to 0 = " + threeSum(nums));
    System.out.println();

    int[] allZeros = {0, 0, 0, 0};
    System.out.println("  edge all zeros = " + threeSum(allZeros));
    System.out.println();

    int[] noTriplet = {1, 2, 3, 4};
    System.out.println("  edge no triplet = " + threeSum(noTriplet));
    System.out.println();

    int[] dupes = {-2, 0, 0, 2, 2};
    System.out.println("  edge duplicate triplets collapsed = " + threeSum(dupes));
  }
}
