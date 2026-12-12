package com.codivora.education.treedfs.validatebst;

public final class ValidateBst {

  private ValidateBst() {}

  static final class TreeNode {
    final int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
      this.val = val;
    }
  }

  static boolean isValidBst(TreeNode root) {
    return withinRange(root, Long.MIN_VALUE, Long.MAX_VALUE);
  }

  private static boolean withinRange(TreeNode node, long low, long high) {
    if (node == null) {
      return true;
    }
    if (node.val <= low || node.val >= high) {
      return false;
    }
    return withinRange(node.left, low, node.val) && withinRange(node.right, node.val, high);
  }

  private static TreeNode validSample() {
    TreeNode root = new TreeNode(5);
    root.left = new TreeNode(3);
    root.right = new TreeNode(8);
    root.left.left = new TreeNode(1);
    root.left.right = new TreeNode(4);
    root.right.left = new TreeNode(7);
    root.right.right = new TreeNode(9);
    return root;
  }

  private static TreeNode invalidSample() {
    TreeNode root = new TreeNode(5);
    root.left = new TreeNode(1);
    root.right = new TreeNode(4);
    root.right.left = new TreeNode(3);
    root.right.right = new TreeNode(6);
    return root;
  }

  public static void main(String[] args) {
    System.out.println(
        "=== Validate BST (LC 98): top-down (low, high) range, NOT parent-child compares ===");
    System.out.println("  every node must lie strictly inside an inherited (low, high) window.");
    System.out.println(
        "  left child tightens high to node.val; right child tightens low to node.val.");
    System.out.println();

    TreeNode valid = validSample();
    System.out.println("  valid BST   5 / (3 / (1,4), 8 / (7,9)):");
    System.out.println("    isValidBst = " + isValidBst(valid));
    System.out.println();

    TreeNode invalid = invalidSample();
    System.out.println(
        "  invalid     5 / (1, 4 / (3, 6)): the node 3 is in the RIGHT subtree of 5");
    System.out.println("    naive parent compare (4>3) passes, but 3 < 5 violates the BST rule.");
    System.out.println("    isValidBst = " + isValidBst(invalid));
    System.out.println();

    System.out.println("  edge cases:");
    System.out.println("    null tree     -> " + isValidBst(null));
    System.out.println("    single node   -> " + isValidBst(new TreeNode(1)));
    TreeNode dup = new TreeNode(2);
    dup.left = new TreeNode(2);
    System.out.println("    duplicate 2/2 (equal values not allowed) -> " + isValidBst(dup));
  }
}
