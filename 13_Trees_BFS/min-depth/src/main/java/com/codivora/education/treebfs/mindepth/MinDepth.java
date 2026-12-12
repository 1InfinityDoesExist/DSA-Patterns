package com.codivora.education.treebfs.mindepth;

import java.util.ArrayDeque;
import java.util.Queue;

public final class MinDepth {

  private MinDepth() {}

  static final class TreeNode {
    final int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
      this.val = val;
    }
  }

  static int minDepth(TreeNode root) {
    if (root == null) {
      return 0;
    }
    Queue<TreeNode> queue = new ArrayDeque<>();
    queue.offer(root);
    int depth = 0;
    while (!queue.isEmpty()) {
      depth++;
      int size = queue.size();
      for (int i = 0; i < size; i++) {
        TreeNode node = queue.poll();
        if (node.left == null && node.right == null) {
          System.out.printf("    first leaf %d found at depth %d -> stop early%n", node.val, depth);
          return depth;
        }
        if (node.left != null) {
          queue.offer(node.left);
        }
        if (node.right != null) {
          queue.offer(node.right);
        }
      }
    }
    return depth;
  }

  private static TreeNode sample() {
    TreeNode root = new TreeNode(3);
    root.left = new TreeNode(9);
    root.right = new TreeNode(20);
    root.right.left = new TreeNode(15);
    root.right.right = new TreeNode(7);
    return root;
  }

  private static TreeNode oneChildChain() {
    TreeNode root = new TreeNode(1);
    root.left = new TreeNode(2);
    root.left.left = new TreeNode(3);
    root.left.left.left = new TreeNode(4);
    return root;
  }

  public static void main(String[] args) {
    System.out.println("=== Min Depth (LC 111): BFS returns on the FIRST leaf (early exit) ===");
    System.out.println(
        "  BFS meets every node by the shortest route, so the first leaf is shallowest;");
    System.out.println("  DFS would have to finish the whole tree to be sure.");
    System.out.println();

    TreeNode root = sample();
    System.out.println("  tree: 3 / (9, 20 / (15,7)) — node 9 is a leaf at depth 2:");
    System.out.println("  minDepth = " + minDepth(root));
    System.out.println();

    System.out.println("  anti-trap: a node with ONE child is NOT a leaf.");
    System.out.println("  tree 1 -> 2 -> 3 -> 4 (single left chain), real leaf at depth 4:");
    System.out.println("  minDepth = " + minDepth(oneChildChain()));
    System.out.println();

    System.out.println("  edge cases:");
    System.out.println("    null tree   -> " + minDepth(null));
    System.out.println("    single node -> " + minDepth(new TreeNode(1)));
  }
}
