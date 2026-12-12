package com.codivora.education.treebfs.levelorder;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public final class LevelOrder {

  private LevelOrder() {}

  static final class TreeNode {
    final int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
      this.val = val;
    }
  }

  static List<List<Integer>> levelOrder(TreeNode root) {
    List<List<Integer>> result = new ArrayList<>();
    if (root == null) {
      return result;
    }
    Queue<TreeNode> queue = new ArrayDeque<>();
    queue.offer(root);
    while (!queue.isEmpty()) {
      int size = queue.size();
      List<Integer> level = new ArrayList<>();
      System.out.printf("    snapshot size=%d -> process exactly this level%n", size);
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
      result.add(level);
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
        "=== Level Order (LC 102): queue + SIZE SNAPSHOT = clean per-level lists ===");
    System.out.println("  the queue always holds [rest of current level][next level so far];");
    System.out.println("  the frozen size is the divider between the two segments.");
    System.out.println();

    TreeNode root = sample();
    System.out.println("  tree: 4 / (2 / (1,3), 7 / (6,9)) — trace:");
    List<List<Integer>> levels = levelOrder(root);
    System.out.println("  result: " + levels);
    System.out.println();

    System.out.println("  edge cases:");
    System.out.println("    null tree   -> " + levelOrder(null));
    System.out.println("    single node -> " + levelOrder(new TreeNode(1)));
  }
}
