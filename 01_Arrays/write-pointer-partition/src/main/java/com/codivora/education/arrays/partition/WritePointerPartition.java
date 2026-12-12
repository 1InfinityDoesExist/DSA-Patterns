package com.codivora.education.arrays.partition;

import java.util.Arrays;

public final class WritePointerPartition {

  private WritePointerPartition() {}

  static int moveZeroesToEnd(int[] arr) {
    int write = 0;
    System.out.println("  move-zeroes trace on " + Arrays.toString(arr));
    for (int read = 0; read < arr.length; read++) {
      if (arr[read] != 0) {
        int swapped = arr[write];
        arr[write] = arr[read];
        arr[read] = swapped;
        System.out.printf(
            "    read=%d value=%d -> write to index %d : %s%n",
            read, arr[write], write, Arrays.toString(arr));
        write++;
      } else {
        System.out.printf("    read=%d value=0 -> skip, write stays at %d%n", read, write);
      }
    }
    return write;
  }

  static int removeDuplicatesSorted(int[] arr) {
    if (arr.length == 0) {
      return 0;
    }
    int write = 1;
    System.out.println("  remove-duplicates trace on " + Arrays.toString(arr));
    for (int read = 1; read < arr.length; read++) {
      if (arr[read] != arr[write - 1]) {
        arr[write] = arr[read];
        System.out.printf("    keep %d at index %d : %s%n", arr[read], write, Arrays.toString(arr));
        write++;
      } else {
        System.out.printf("    drop duplicate %d at read=%d%n", arr[read], read);
      }
    }
    return write;
  }

  static int removeElement(int[] arr, int target) {
    int write = 0;
    for (int read = 0; read < arr.length; read++) {
      if (arr[read] != target) {
        arr[write++] = arr[read];
      }
    }
    return write;
  }

  public static void main(String[] args) {
    System.out.println("=== Write-Pointer Partition (in-place, O(1) space) ===");

    int[] zeroes = {0, 1, 0, 3, 12, 0, 5};
    int kept = moveZeroesToEnd(zeroes);
    System.out.println("  non-zero prefix length = " + kept);
    System.out.println("  result = " + Arrays.toString(zeroes));
    System.out.println();

    int[] sorted = {1, 1, 2, 2, 2, 3, 4, 4, 5};
    int unique = removeDuplicatesSorted(sorted);
    System.out.println("  unique count = " + unique);
    System.out.println("  result prefix = " + Arrays.toString(Arrays.copyOf(sorted, unique)));
    System.out.println();

    int[] withTarget = {3, 2, 2, 3, 4, 3, 5};
    int remaining = removeElement(withTarget, 3);
    System.out.println("  remove-element(3) kept " + remaining + " values");
    System.out.println(
        "  result prefix = " + Arrays.toString(Arrays.copyOf(withTarget, remaining)));
    System.out.println();

    int[] empty = {};
    System.out.println("  edge: empty array unique count = " + removeDuplicatesSorted(empty));
    int[] allZero = {0, 0, 0};
    moveZeroesToEnd(allZero);
    System.out.println("  edge: all-zero result = " + Arrays.toString(allZero));
  }
}
