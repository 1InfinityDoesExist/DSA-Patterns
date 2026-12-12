package com.codivora.education.arrays.cyclicsort;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class CyclicSort {

  private CyclicSort() {}

  static void cyclicSort(int[] arr) {
    int i = 0;
    System.out.println("  cyclic sort on " + Arrays.toString(arr));
    while (i < arr.length) {
      int correct = arr[i] - 1;
      if (arr[i] != arr[correct]) {
        swap(arr, i, correct);
        System.out.printf(
            "    place %d at index %d: %s%n", arr[correct], correct, Arrays.toString(arr));
      } else {
        i++;
      }
    }
  }

  static int findMissing(int[] arr) {
    int i = 0;
    int n = arr.length;
    while (i < n) {
      int correct = arr[i];
      if (arr[i] < n && arr[i] != arr[correct]) {
        swap(arr, i, correct);
      } else {
        i++;
      }
    }
    for (int j = 0; j < n; j++) {
      if (arr[j] != j) {
        return j;
      }
    }
    return n;
  }

  static List<Integer> findDuplicates(int[] arr) {
    int i = 0;
    while (i < arr.length) {
      int correct = arr[i] - 1;
      if (arr[i] != arr[correct]) {
        swap(arr, i, correct);
      } else {
        i++;
      }
    }
    List<Integer> duplicates = new ArrayList<>();
    for (int j = 0; j < arr.length; j++) {
      if (arr[j] != j + 1) {
        duplicates.add(arr[j]);
      }
    }
    return duplicates;
  }

  private static void swap(int[] arr, int i, int j) {
    int tmp = arr[i];
    arr[i] = arr[j];
    arr[j] = tmp;
  }

  public static void main(String[] args) {
    System.out.println("=== Cyclic Sort (values 1..n placed at index value-1, O(n) time) ===");

    int[] arr = {3, 1, 5, 4, 2};
    cyclicSort(arr);
    System.out.println("  sorted = " + Arrays.toString(arr));
    System.out.println();

    int[] missing = {4, 0, 3, 1};
    System.out.println("  find missing in [0..n] of " + Arrays.toString(missing.clone()));
    System.out.println("  missing number = " + findMissing(missing));
    System.out.println();

    int[] dups = {1, 3, 4, 2, 2};
    System.out.println("  find duplicates in " + Arrays.toString(dups.clone()));
    System.out.println("  duplicates = " + findDuplicates(dups));
    System.out.println();

    int[] single = {1};
    cyclicSort(single);
    System.out.println("  edge single = " + Arrays.toString(single));
  }
}
