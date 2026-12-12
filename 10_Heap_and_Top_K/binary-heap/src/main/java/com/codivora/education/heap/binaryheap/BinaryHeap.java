package com.codivora.education.heap.binaryheap;

import java.util.Arrays;

public final class BinaryHeap {

  private int[] data;
  private int size;

  BinaryHeap(int capacity) {
    this.data = new int[Math.max(1, capacity)];
    this.size = 0;
  }

  BinaryHeap(int[] raw) {
    this.data = Arrays.copyOf(raw, Math.max(1, raw.length));
    this.size = raw.length;
    heapify();
  }

  void push(int value) {
    if (size == data.length) {
      data = Arrays.copyOf(data, data.length * 2);
    }
    data[size] = value;
    size++;
    siftUp(size - 1);
    System.out.printf("    push %d -> %s%n", value, snapshot());
  }

  int peek() {
    return data[0];
  }

  int pop() {
    int root = data[0];
    size--;
    data[0] = data[size];
    siftDown(0);
    System.out.printf("    pop %d  -> %s%n", root, snapshot());
    return root;
  }

  boolean isEmpty() {
    return size == 0;
  }

  private void siftUp(int i) {
    while (i > 0) {
      int parent = (i - 1) / 2;
      if (data[i] >= data[parent]) {
        break;
      }
      swap(i, parent);
      i = parent;
    }
  }

  private void siftDown(int i) {
    while (true) {
      int left = 2 * i + 1;
      int right = 2 * i + 2;
      int smallest = i;
      if (left < size && data[left] < data[smallest]) {
        smallest = left;
      }
      if (right < size && data[right] < data[smallest]) {
        smallest = right;
      }
      if (smallest == i) {
        break;
      }
      swap(i, smallest);
      i = smallest;
    }
  }

  private void heapify() {
    for (int i = size / 2 - 1; i >= 0; i--) {
      siftDown(i);
    }
  }

  private void swap(int i, int j) {
    int temp = data[i];
    data[i] = data[j];
    data[j] = temp;
  }

  private String snapshot() {
    return Arrays.toString(Arrays.copyOf(data, size));
  }

  public static void main(String[] args) {
    System.out.println("=== Binary min-heap from scratch: sift-up (push) and sift-down (pop) ===");
    System.out.println(
        "  array-encoded complete tree: children of i at 2i+1, 2i+2; parent at (i-1)/2.");
    System.out.println("  each repair walks one root-to-leaf path -> O(log n).");
    System.out.println();

    System.out.println("  push sequence (append + sift up):");
    BinaryHeap heap = new BinaryHeap(4);
    for (int value : new int[] {10, 15, 20, 40, 50, 25, 5}) {
      heap.push(value);
    }
    System.out.println();

    System.out.println("  pop sequence (move-last-to-root + sift down) drains in sorted order:");
    while (!heap.isEmpty()) {
      heap.pop();
    }
    System.out.println();

    System.out.println("  heapify raw [50, 40, 20, 10, 15, 25] bottom-up in O(n):");
    BinaryHeap built = new BinaryHeap(new int[] {50, 40, 20, 10, 15, 25});
    System.out.println("    built heap = " + built.snapshot());
    System.out.println("    root (min) = " + built.peek());
  }
}
