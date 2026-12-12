package com.codivora.education.twopointers.merge;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class MergeAndIntersection {

  private MergeAndIntersection() {}

  static int[] mergeSorted(int[] a, int[] b) {
    int[] merged = new int[a.length + b.length];
    int i = 0;
    int j = 0;
    int k = 0;
    while (i < a.length && j < b.length) {
      if (a[i] <= b[j]) {
        merged[k++] = a[i++];
      } else {
        merged[k++] = b[j++];
      }
    }
    while (i < a.length) {
      merged[k++] = a[i++];
    }
    while (j < b.length) {
      merged[k++] = b[j++];
    }
    return merged;
  }

  static int[] intersection(int[] a, int[] b) {
    List<Integer> shared = new ArrayList<>();
    int i = 0;
    int j = 0;
    while (i < a.length && j < b.length) {
      if (a[i] == b[j]) {
        if (shared.isEmpty() || shared.get(shared.size() - 1) != a[i]) {
          shared.add(a[i]);
        }
        i++;
        j++;
      } else if (a[i] < b[j]) {
        i++;
      } else {
        j++;
      }
    }
    return shared.stream().mapToInt(Integer::intValue).toArray();
  }

  static void mergeInPlace(int[] first, int firstUsed, int[] second) {
    int p = firstUsed - 1;
    int q = second.length - 1;
    int write = first.length - 1;
    while (q >= 0) {
      if (p >= 0 && first[p] > second[q]) {
        first[write--] = first[p--];
      } else {
        first[write--] = second[q--];
      }
    }
  }

  public static void main(String[] args) {
    System.out.println("=== Two Pointers Across Two Sorted Arrays (merge and intersection) ===");

    int[] a = {1, 3, 5, 7};
    int[] b = {2, 3, 4, 8, 9};
    System.out.println("  a = " + Arrays.toString(a));
    System.out.println("  b = " + Arrays.toString(b));
    System.out.println("  merged      = " + Arrays.toString(mergeSorted(a, b)));
    System.out.println("  intersection = " + Arrays.toString(intersection(a, b)));
    System.out.println();

    int[] first = {1, 2, 3, 0, 0, 0};
    int[] second = {2, 5, 6};
    mergeInPlace(first, 3, second);
    System.out.println("  in-place merge (LC 88) = " + Arrays.toString(first));
    System.out.println();

    int[] noOverlap = intersection(new int[] {1, 2}, new int[] {3, 4});
    System.out.println("  edge no overlap intersection = " + Arrays.toString(noOverlap));
    int[] withDupes = intersection(new int[] {1, 1, 2, 2}, new int[] {1, 2, 2, 3});
    System.out.println("  edge dedup intersection = " + Arrays.toString(withDupes));
  }
}
