package com.codivora.education.treedfs.lca;

public final class LowestCommonAncestor {

  private LowestCommonAncestor() {}

  static final class TreeNode {
    final int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
      this.val = val;
    }
  }

  static TreeNode lca(TreeNode node, TreeNode p, TreeNode q) {
    if (node == null || node == p || node == q) {
      return node;
    }
    TreeNode left = lca(node.left, p, q);
    TreeNode right = lca(node.right, p, q);
    if (left != null && right != null) {
      return node;
    }
    return left != null ? left : right;
  }

  private static TreeNode sample() {
    TreeNode root = new TreeNode(3);
    root.left = new TreeNode(5);
    root.right = new TreeNode(1);
    root.left.left = new TreeNode(6);
    root.left.right = new TreeNode(2);
    root.left.right.left = new TreeNode(7);
    root.left.right.right = new TreeNode(4);
    root.right.left = new TreeNode(0);
    root.right.right = new TreeNode(8);
    return root;
  }

  private static TreeNode find(TreeNode node, int value) {
    if (node == null) {
      return null;
    }
    if (node.val == value) {
      return node;
    }
    TreeNode left = find(node.left, value);
    return left != null ? left : find(node.right, value);
  }

  public static void main(String[] args) {
    System.out.println("=== Lowest Common Ancestor (LC 236): post-order verdict recursion ===");
    System.out.println("  return node when it IS null / p / q; recurse both sides.");
    System.out.println(
        "  both sides non-null -> this node is the meeting point; else pass up the one side.");
    System.out.println();

    TreeNode root = sample();
    System.out.println("  tree: 3 / (5 / (6, 2 / (7,4)), 1 / (0, 8))");
    System.out.println();

    int[][] pairs = {{5, 1}, {5, 4}, {6, 4}, {7, 8}, {0, 8}};
    for (int[] pair : pairs) {
      TreeNode p = find(root, pair[0]);
      TreeNode q = find(root, pair[1]);
      TreeNode ancestor = lca(root, p, q);
      System.out.printf("    LCA(%d, %d) = %d%n", pair[0], pair[1], ancestor.val);
    }
    System.out.println();

    System.out.println("  edge case: LCA of a node and its own descendant is the ancestor itself.");
    System.out.printf(
        "    LCA(5, 7) = %d (5 is an ancestor of 7)%n",
        lca(root, find(root, 5), find(root, 7)).val);
  }
}
