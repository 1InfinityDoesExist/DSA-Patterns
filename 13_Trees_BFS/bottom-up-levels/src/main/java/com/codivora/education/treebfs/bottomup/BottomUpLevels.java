package com.codivora.education.treebfs.bottomup;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Queue;

public final class BottomUpLevels {

  private BottomUpLevels() {}

  static final class TreeNode {
    final int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
      this.val = val;
    }
  }

  static List<List<Integer>> levelOrderBottom(TreeNode root) {
    List<List<Integer>> result = new ArrayList<>();
    if (root == null) {
      return result;
    }
    Queue<TreeNode> queue = new ArrayDeque<>();
    queue.offer(root);
    while (!queue.isEmpty()) {
      int size = queue.size();
      List<Integer> level = new ArrayList<>();
      for (int i = 0; i < size; i++) {
        TreeNode node = queue.poll();
        level.add(node.val);
        if (node.left != null) {
          queue.offer(node.left);
        }
        if (node.right != null) {
          queue.offer(node.right);
        }
      }
      result.add(0, level);
      System.out.printf("    built level %s, inserting at front -> %s%n", level, result);
    }
    return result;
  }

  static List<List<Integer>> levelOrderBottomReverse(TreeNode root) {
    List<List<Integer>> topDown = new ArrayList<>();
    if (root == null) {
      return topDown;
    }
    Queue<TreeNode> queue = new ArrayDeque<>();
    queue.offer(root);
    while (!queue.isEmpty()) {
      int size = queue.size();
      List<Integer> level = new ArrayList<>();
      for (int i = 0; i < size; i++) {
        TreeNode node = queue.poll();
        level.add(node.val);
        if (node.left != null) {
          queue.offer(node.left);
        }
        if (node.right != null) {
          queue.offer(node.right);
        }
      }
      topDown.add(level);
    }
    Collections.reverse(topDown);
    return topDown;
  }

  private static TreeNode sample() {
    TreeNode root = new TreeNode(3);
    root.left = new TreeNode(9);
    root.right = new TreeNode(20);
    root.right.left = new TreeNode(15);
    root.right.right = new TreeNode(7);
    return root;
  }

  public static void main(String[] args) {
    System.out.println(
        "=== Bottom-Up Level Order (LC 107): standard BFS, then flip the levels ===");
    System.out.println(
        "  insert each finished level at the FRONT (or collect top-down and reverse once).");
    System.out.println();

    TreeNode root = sample();
    System.out.println("  tree: 3 / (9, 20 / (15,7)) — trace (insert-at-front):");
    List<List<Integer>> bottomUp = levelOrderBottom(root);
    System.out.println("  result: " + bottomUp);
    System.out.println();

    System.out.println("  same answer via collect-then-reverse (O(1) inserts, one reverse):");
    System.out.println("  result: " + levelOrderBottomReverse(sample()));
    System.out.println();

    System.out.println("  edge cases:");
    System.out.println("    null tree   -> " + levelOrderBottom(null));
    System.out.println("    single node -> " + levelOrderBottom(new TreeNode(1)));
  }
}
