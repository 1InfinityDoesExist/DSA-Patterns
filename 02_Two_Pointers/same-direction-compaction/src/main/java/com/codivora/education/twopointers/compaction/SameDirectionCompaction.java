package com.codivora.education.twopointers.compaction;

import java.util.Arrays;
import java.util.function.IntPredicate;

public final class SameDirectionCompaction {

  private SameDirectionCompaction() {}

  static int removeDuplicatesKeepTwo(int[] arr) {
    if (arr.length <= 2) {
      return arr.length;
    }
    int write = 2;
    System.out.println("  keep-at-most-two on " + Arrays.toString(arr));
    for (int read = 2; read < arr.length; read++) {
      if (arr[read] != arr[write - 2]) {
        arr[write] = arr[read];
        System.out.printf("    keep %d at index %d: %s%n", arr[read], write, Arrays.toString(arr));
        write++;
      } else {
        System.out.printf("    drop third+ copy of %d at read=%d%n", arr[read], read);
      }
    }
    return write;
  }

  static int partitionByPredicate(int[] arr, IntPredicate keepLeft) {
    int write = 0;
    for (int read = 0; read < arr.length; read++) {
      if (keepLeft.test(arr[read])) {
        int tmp = arr[write];
        arr[write] = arr[read];
        arr[read] = tmp;
        write++;
      }
    }
    return write;
  }

  public static void main(String[] args) {
    System.out.println("=== Same-Direction Two Pointers: slow-write / fast-read (O(n)) ===");

    int[] arr = {1, 1, 1, 2, 2, 3, 3, 3, 3};
    int kept = removeDuplicatesKeepTwo(arr);
    System.out.println("  length after = " + kept);
    System.out.println("  prefix = " + Arrays.toString(Arrays.copyOf(arr, kept)));
    System.out.println();

    int[] mixed = {5, -2, 9, -7, 3, -1, 4};
    int boundary = partitionByPredicate(mixed, value -> value >= 0);
    System.out.println("  partition non-negatives first = " + Arrays.toString(mixed));
    System.out.println("  boundary index = " + boundary);
    System.out.println();

    int[] odds = {4, 3, 8, 5, 2, 7};
    int oddCount = partitionByPredicate(odds, value -> value % 2 == 1);
    System.out.println("  partition odds first = " + Arrays.toString(odds));
    System.out.println("  odd count = " + oddCount);
    System.out.println();

    int[] two = {9, 9};
    System.out.println("  edge <=2 elements length = " + removeDuplicatesKeepTwo(two));
  }
}
