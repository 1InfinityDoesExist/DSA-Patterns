package com.codivora.education.treebfs.zigzag;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Queue;

public final class ZigzagLevelOrder {

  private ZigzagLevelOrder() {}

  static final class TreeNode {
    final int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
      this.val = val;
    }
  }

  static List<List<Integer>> zigzagLevelOrder(TreeNode root) {
    List<List<Integer>> result = new ArrayList<>();
    if (root == null) {
      return result;
    }
    Queue<TreeNode> queue = new ArrayDeque<>();
    queue.offer(root);
    boolean leftToRight = true;
    while (!queue.isEmpty()) {
      int size = queue.size();
      Deque<Integer> level = new ArrayDeque<>();
      for (int i = 0; i < size; i++) {
        TreeNode node = queue.poll();
        if (leftToRight) {
          level.addLast(node.val);
        } else {
          level.addFirst(node.val);
        }
        if (node.left != null) {
          queue.offer(node.left);
        }
        if (node.right != null) {
          queue.offer(node.right);
        }
      }
      System.out.printf("    level (%s) -> %s%n", leftToRight ? "L->R" : "R->L", level);
      result.add(new ArrayList<>(level));
      leftToRight = !leftToRight;
    }
    return result;
  }

  private static TreeNode sample() {
    TreeNode root = new TreeNode(4);
    root.left = new TreeNode(2);
    root.right = new TreeNode(7);
    root.left.left = new TreeNode(1);
    root.left.right = new TreeNode(3);
    root.right.left = new TreeNode(6);
    root.right.right = new TreeNode(9);
    return root;
  }

  public static void main(String[] args) {
    System.out.println(
        "=== Zigzag Level Order (LC 103): queue order stays sacred, flip the OUTPUT ===");
    System.out.println(
        "  keep the normal BFS enqueue order; a per-level flag decides addLast vs addFirst.");
    System.out.println();

    TreeNode root = sample();
    System.out.println("  tree: 4 / (2 / (1,3), 7 / (6,9)) — trace:");
    List<List<Integer>> zig = zigzagLevelOrder(root);
    System.out.println("  result: " + zig);
    System.out.println();

    System.out.println("  edge cases:");
    System.out.println("    null tree   -> " + zigzagLevelOrder(null));
    System.out.println("    single node -> " + zigzagLevelOrder(new TreeNode(1)));
  }
}
