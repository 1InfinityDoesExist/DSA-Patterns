package com.codivora.education.bst.kthsmallest;

import java.util.ArrayDeque;
import java.util.Deque;

public final class KthSmallest {

  private KthSmallest() {}

  static final class TreeNode {
    final int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
      this.val = val;
    }
  }

  static int kthSmallest(TreeNode root, int k) {
    Deque<TreeNode> stack = new ArrayDeque<>();
    TreeNode node = root;
    int count = 0;
    while (node != null || !stack.isEmpty()) {
      while (node != null) {
        stack.push(node);
        node = node.left;
      }
      node = stack.pop();
      count++;
      System.out.printf("    visit %d (k=%d)%n", node.val, count);
      if (count == k) {
        return node.val;
      }
      node = node.right;
    }
    throw new IllegalArgumentException("k larger than tree size");
  }

  static int kthLargest(TreeNode root, int k) {
    Deque<TreeNode> stack = new ArrayDeque<>();
    TreeNode node = root;
    int count = 0;
    while (node != null || !stack.isEmpty()) {
      while (node != null) {
        stack.push(node);
        node = node.right;
      }
      node = stack.pop();
      count++;
      if (count == k) {
        return node.val;
      }
      node = node.left;
    }
    throw new IllegalArgumentException("k larger than tree size");
  }

  private static TreeNode build(int... values) {
    TreeNode root = null;
    for (int value : values) {
      root = insert(root, value);
    }
    return root;
  }

  private static TreeNode insert(TreeNode node, int value) {
    if (node == null) {
      return new TreeNode(value);
    }
    if (value < node.val) {
      node.left = insert(node.left, value);
    } else if (value > node.val) {
      node.right = insert(node.right, value);
    }
    return node;
  }

  public static void main(String[] args) {
    System.out.println(
        "=== Kth Smallest (LC 230): inorder is sorted, so count visits and stop ===");
    System.out.println(
        "  iterative inorder with an explicit stack; early exit at the kth pop -> O(h + k).");
    System.out.println();

    TreeNode root = build(8, 3, 10, 1, 6, 14, 4, 7);
    System.out.println("  tree keys sorted: 1 3 4 6 7 8 10 14");
    System.out.println();

    int k = 3;
    System.out.printf("  kthSmallest(k=%d) trace:%n", k);
    int answer = kthSmallest(root, k);
    System.out.println("  answer = " + answer);
    System.out.println();

    System.out.println("  mirror: kthLargest walks right-first (reverse inorder):");
    System.out.println("    kthLargest(k=1) = " + kthLargest(root, 1) + " (the maximum)");
    System.out.println("    kthLargest(k=3) = " + kthLargest(root, 3));
    System.out.println();

    System.out.println("  edge cases:");
    System.out.println("    k=1 (minimum)         -> " + kthSmallest(root, 1));
    System.out.println("    k=8 (size, maximum)   -> " + kthSmallest(root, 8));
  }
}
