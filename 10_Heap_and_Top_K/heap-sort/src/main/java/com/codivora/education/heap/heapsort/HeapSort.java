package com.codivora.education.heap.heapsort;

import java.util.Arrays;

public final class HeapSort {

  private HeapSort() {}

  static void heapSort(int[] a) {
    int n = a.length;
    for (int i = n / 2 - 1; i >= 0; i--) {
      siftDown(a, i, n);
    }
    System.out.println("    built max-heap: " + Arrays.toString(a));
    for (int end = n - 1; end > 0; end--) {
      swap(a, 0, end);
      siftDown(a, 0, end);
      System.out.printf("    park %d at index %d -> %s%n", a[end], end, Arrays.toString(a));
    }
  }

  private static void siftDown(int[] a, int i, int size) {
    while (true) {
      int left = 2 * i + 1;
      int right = 2 * i + 2;
      int largest = i;
      if (left < size && a[left] > a[largest]) {
        largest = left;
      }
      if (right < size && a[right] > a[largest]) {
        largest = right;
      }
      if (largest == i) {
        break;
      }
      swap(a, i, largest);
      i = largest;
    }
  }

  private static void swap(int[] a, int i, int j) {
    int temp = a[i];
    a[i] = a[j];
    a[j] = temp;
  }

  static void run(int[] a) {
    System.out.printf("  heapSort(%s)%n", Arrays.toString(a));
    heapSort(a);
    System.out.println("  = " + Arrays.toString(a));
    System.out.println();
  }

  public static void main(String[] args) {
    System.out.println(
        "=== Heap sort: build a max-heap, then repeatedly park the root at the end ===");
    System.out.println("  in place O(1) extra space, guaranteed O(n log n), but NOT stable.");
    System.out.println("  max-heap gives ascending output; the sorted tail grows from the right.");
    System.out.println();

    run(new int[] {4, 10, 3, 5, 1});
    run(new int[] {9, 8, 7, 6, 5, 4, 3, 2, 1});
    run(new int[] {1});
    run(new int[] {3, 3, 1, 2, 2});
  }
}
