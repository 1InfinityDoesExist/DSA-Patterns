package com.codivora.education.treebfs.rightside;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public final class RightSideView {

  private RightSideView() {}

  static final class TreeNode {
    final int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
      this.val = val;
    }
  }

  static List<Integer> rightSideView(TreeNode root) {
    List<Integer> result = new ArrayList<>();
    if (root == null) {
      return result;
    }
    Queue<TreeNode> queue = new ArrayDeque<>();
    queue.offer(root);
    while (!queue.isEmpty()) {
      int size = queue.size();
      for (int i = 0; i < size; i++) {
        TreeNode node = queue.poll();
        if (i == size - 1) {
          result.add(node.val);
          System.out.printf("    level of size %d -> last node %d is visible%n", size, node.val);
        }
        if (node.left != null) {
          queue.offer(node.left);
        }
        if (node.right != null) {
          queue.offer(node.right);
        }
      }
    }
    return result;
  }

  private static TreeNode sample() {
    TreeNode root = new TreeNode(4);
    root.left = new TreeNode(2);
    root.right = new TreeNode(7);
    root.left.left = new TreeNode(1);
    root.left.right = new TreeNode(3);
    root.right.right = new TreeNode(9);
    return root;
  }

  private static TreeNode leftHeavy() {
    TreeNode root = new TreeNode(1);
    root.left = new TreeNode(2);
    root.left.left = new TreeNode(3);
    root.left.left.left = new TreeNode(4);
    return root;
  }

  public static void main(String[] args) {
    System.out.println(
        "=== Right Side View (LC 199): keep the LAST node (i == size-1) of each level ===");
    System.out.println("  what you would see standing to the right of the tree.");
    System.out.println();

    TreeNode root = sample();
    System.out.println("  tree: 4 / (2 / (1,3), 7 / (_,9)) — trace:");
    List<Integer> view = rightSideView(root);
    System.out.println("  result: " + view);
    System.out.println();

    System.out.println("  a left-heavy tree still has a right view (the only node per level):");
    System.out.println("  tree 1 -> 2 -> 3 -> 4 (all left) view: " + rightSideView(leftHeavy()));
    System.out.println();

    System.out.println("  edge cases:");
    System.out.println("    null tree   -> " + rightSideView(null));
    System.out.println("    single node -> " + rightSideView(new TreeNode(8)));
  }
}
