package com.codivora.education.treebfs.averages;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public final class LevelAverages {

  private LevelAverages() {}

  static final class TreeNode {
    final int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
      this.val = val;
    }
  }

  static List<Double> averageOfLevels(TreeNode root) {
    List<Double> result = new ArrayList<>();
    if (root == null) {
      return result;
    }
    Queue<TreeNode> queue = new ArrayDeque<>();
    queue.offer(root);
    while (!queue.isEmpty()) {
      int size = queue.size();
      long sum = 0;
      for (int i = 0; i < size; i++) {
        TreeNode node = queue.poll();
        sum += node.val;
        if (node.left != null) {
          queue.offer(node.left);
        }
        if (node.right != null) {
          queue.offer(node.right);
        }
      }
      double average = (double) sum / size;
      System.out.printf("    level size %d, sum %d -> average %.2f%n", size, sum, average);
      result.add(average);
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

  private static TreeNode overflowSample() {
    TreeNode root = new TreeNode(Integer.MAX_VALUE);
    root.left = new TreeNode(Integer.MAX_VALUE);
    root.right = new TreeNode(Integer.MAX_VALUE);
    return root;
  }

  public static void main(String[] args) {
    System.out.println("=== Level Averages (LC 637): aggregate INSIDE the size loop ===");
    System.out.println("  accumulate a sum per level, then divide by the snapshot size.");
    System.out.println("  use a long sum so wide levels of large values don't overflow int.");
    System.out.println();

    TreeNode root = sample();
    System.out.println("  tree: 4 / (2 / (1,3), 7 / (6,9)) — trace:");
    List<Double> averages = averageOfLevels(root);
    System.out.println("  result: " + averages);
    System.out.println();

    System.out.println("  overflow guard: three Integer.MAX_VALUE nodes on one level:");
    System.out.println("  result: " + averageOfLevels(overflowSample()));
    System.out.println();

    System.out.println("  edge cases:");
    System.out.println("    null tree   -> " + averageOfLevels(null));
    System.out.println("    single node -> " + averageOfLevels(new TreeNode(5)));
  }
}
