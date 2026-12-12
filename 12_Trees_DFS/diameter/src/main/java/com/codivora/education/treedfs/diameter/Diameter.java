package com.codivora.education.treedfs.diameter;

public final class Diameter {

  private Diameter() {}

  static final class TreeNode {
    final int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
      this.val = val;
    }
  }

  private int best;

  int diameter(TreeNode root) {
    best = 0;
    height(root);
    return best;
  }

  private int height(TreeNode node) {
    if (node == null) {
      return 0;
    }
    int left = height(node.left);
    int right = height(node.right);
    best = Math.max(best, left + right);
    return 1 + Math.max(left, right);
  }

  private int maxSum;

  int maxPathSum(TreeNode root) {
    maxSum = Integer.MIN_VALUE;
    gain(root);
    return maxSum;
  }

  private int gain(TreeNode node) {
    if (node == null) {
      return 0;
    }
    int leftGain = Math.max(0, gain(node.left));
    int rightGain = Math.max(0, gain(node.right));
    maxSum = Math.max(maxSum, node.val + leftGain + rightGain);
    return node.val + Math.max(leftGain, rightGain);
  }

  private static TreeNode diameterSample() {
    TreeNode root = new TreeNode(1);
    root.left = new TreeNode(2);
    root.right = new TreeNode(3);
    root.left.left = new TreeNode(4);
    root.left.right = new TreeNode(5);
    root.left.right.left = new TreeNode(6);
    root.left.right.left.left = new TreeNode(7);
    return root;
  }

  private static TreeNode negativeSample() {
    TreeNode root = new TreeNode(-10);
    root.left = new TreeNode(9);
    root.right = new TreeNode(20);
    root.right.left = new TreeNode(15);
    root.right.right = new TreeNode(7);
    return root;
  }

  public static void main(String[] args) {
    System.out.println(
        "=== Diameter (LC 543) + Max Path Sum (LC 124): return one arm, track the bend ===");
    System.out.println("  a parent can only extend ONE arm up (1 + max(L, R)),");
    System.out.println(
        "  but the longest path may BEND through a node (L + R) -> track it in a field.");
    System.out.println();

    Diameter solver = new Diameter();
    TreeNode tree = diameterSample();
    System.out.println("  diameter tree with a long left-leaning path:");
    System.out.println(
        "    diameter (edges on the longest bending path) = " + solver.diameter(tree));
    System.out.println();

    System.out.println(
        "=== Max Path Sum: same split, values instead of depths, clamp negatives to 0 ===");
    TreeNode negTree = negativeSample();
    System.out.println("  tree  -10 / (9, 20 / (15, 7)):");
    System.out.println(
        "    maxPathSum = "
            + solver.maxPathSum(negTree)
            + "  (path 15 -> 20 -> 7 = 42, never touches the root)");
    System.out.println();

    System.out.println("  edge cases:");
    System.out.println("    null tree diameter -> " + solver.diameter(null));
    System.out.println("    single node diameter -> " + solver.diameter(new TreeNode(1)));
    System.out.println(
        "    all-negative maxPathSum [-3] -> " + solver.maxPathSum(new TreeNode(-3)));
  }
}
