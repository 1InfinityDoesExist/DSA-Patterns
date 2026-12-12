package com.codivora.education.treedfs.pathsum;

import java.util.ArrayList;
import java.util.List;

public final class PathSum {

  private PathSum() {}

  static final class TreeNode {
    final int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
      this.val = val;
    }
  }

  static boolean hasPathSum(TreeNode node, int target) {
    if (node == null) {
      return false;
    }
    int remain = target - node.val;
    if (node.left == null && node.right == null) {
      return remain == 0;
    }
    return hasPathSum(node.left, remain) || hasPathSum(node.right, remain);
  }

  static List<List<Integer>> pathSumAll(TreeNode root, int target) {
    List<List<Integer>> result = new ArrayList<>();
    collect(root, target, new ArrayList<>(), result);
    return result;
  }

  private static void collect(
      TreeNode node, int remain, List<Integer> path, List<List<Integer>> result) {
    if (node == null) {
      return;
    }
    path.add(node.val);
    if (node.left == null && node.right == null && remain == node.val) {
      result.add(new ArrayList<>(path));
      System.out.printf("    leaf hit -> record COPY %s%n", path);
    } else {
      collect(node.left, remain - node.val, path, result);
      collect(node.right, remain - node.val, path, result);
    }
    path.remove(path.size() - 1);
  }

  private static TreeNode sample() {
    TreeNode root = new TreeNode(5);
    root.left = new TreeNode(4);
    root.right = new TreeNode(8);
    root.left.left = new TreeNode(11);
    root.left.left.left = new TreeNode(7);
    root.left.left.right = new TreeNode(2);
    root.right.left = new TreeNode(13);
    root.right.right = new TreeNode(4);
    root.right.right.left = new TreeNode(5);
    root.right.right.right = new TreeNode(1);
    return root;
  }

  public static void main(String[] args) {
    System.out.println(
        "=== Path Sum I (LC 112) + Path Sum II (LC 113): state flows DOWN as a param ===");
    System.out.println("  I: does ANY root-to-leaf path equal the target?");
    System.out.println("  II: list ALL of them — carry one shared path, add on the way down,");
    System.out.println("      REMOVE on the way up (backtracking), and store a COPY at each leaf.");
    System.out.println();

    TreeNode root = sample();
    int target = 22;
    System.out.printf("  target = %d%n", target);
    System.out.println("  hasPathSum = " + hasPathSum(root, target));
    System.out.println("  all matching paths (trace):");
    List<List<Integer>> all = pathSumAll(root, target);
    System.out.println("  result: " + all);
    System.out.println();

    System.out.println("  edge cases:");
    System.out.println("    null tree, target 0 -> hasPathSum " + hasPathSum(null, 0));
    TreeNode single = new TreeNode(7);
    System.out.println(
        "    single node 7, target 7 -> "
            + hasPathSum(single, 7)
            + ", paths "
            + pathSumAll(single, 7));
    System.out.println("    root-only value != target counts the root's value, not 0.");
  }
}
