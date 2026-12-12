package com.codivora.education.arrays.binarysearch;

import java.util.Arrays;

public final class BinarySearchVariants {

  private BinarySearchVariants() {}

  static int classic(int[] arr, int target) {
    int lo = 0;
    int hi = arr.length - 1;
    while (lo <= hi) {
      int mid = lo + (hi - lo) / 2;
      if (arr[mid] == target) {
        return mid;
      }
      if (arr[mid] < target) {
        lo = mid + 1;
      } else {
        hi = mid - 1;
      }
    }
    return -1;
  }

  static int lowerBound(int[] arr, int target) {
    int lo = 0;
    int hi = arr.length;
    while (lo < hi) {
      int mid = lo + (hi - lo) / 2;
      if (arr[mid] < target) {
        lo = mid + 1;
      } else {
        hi = mid;
      }
    }
    return lo;
  }

  static int upperBound(int[] arr, int target) {
    int lo = 0;
    int hi = arr.length;
    while (lo < hi) {
      int mid = lo + (hi - lo) / 2;
      if (arr[mid] <= target) {
        lo = mid + 1;
      } else {
        hi = mid;
      }
    }
    return lo;
  }

  static int searchRotated(int[] arr, int target) {
    int lo = 0;
    int hi = arr.length - 1;
    while (lo <= hi) {
      int mid = lo + (hi - lo) / 2;
      if (arr[mid] == target) {
        return mid;
      }
      if (arr[lo] <= arr[mid]) {
        if (arr[lo] <= target && target < arr[mid]) {
          hi = mid - 1;
        } else {
          lo = mid + 1;
        }
      } else {
        if (arr[mid] < target && target <= arr[hi]) {
          lo = mid + 1;
        } else {
          hi = mid - 1;
        }
      }
    }
    return -1;
  }

  public static void main(String[] args) {
    System.out.println("=== Binary Search Variants (O(log n)) ===");

    int[] arr = {1, 2, 2, 2, 3, 5, 8, 13};
    System.out.println("  array = " + Arrays.toString(arr));
    System.out.println("  classic search(5) index = " + classic(arr, 5));
    System.out.println("  classic search(4) index = " + classic(arr, 4));
    System.out.println("  lowerBound(2) = " + lowerBound(arr, 2) + " (first index >= 2)");
    System.out.println("  upperBound(2) = " + upperBound(arr, 2) + " (first index > 2)");
    int count = upperBound(arr, 2) - lowerBound(arr, 2);
    System.out.println("  occurrences of 2 = " + count);
    System.out.println();

    int[] rotated = {6, 7, 8, 1, 2, 3, 4, 5};
    System.out.println("  rotated array = " + Arrays.toString(rotated));
    System.out.println("  searchRotated(2) index = " + searchRotated(rotated, 2));
    System.out.println("  searchRotated(8) index = " + searchRotated(rotated, 8));
    System.out.println("  searchRotated(9) index = " + searchRotated(rotated, 9));
    System.out.println();

    int[] empty = {};
    System.out.println("  edge empty search(1) = " + classic(empty, 1));
    System.out.println("  edge insert position of 4 = " + lowerBound(arr, 4));
  }
}
