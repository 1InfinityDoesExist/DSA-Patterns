package com.codivora.education.bst.validate;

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

  static boolean isValidByRange(TreeNode root) {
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

  private static Long prev;

  static boolean isValidByInorder(TreeNode root) {
    prev = null;
    return inorderIncreasing(root);
  }

  private static boolean inorderIncreasing(TreeNode node) {
    if (node == null) {
      return true;
    }
    if (!inorderIncreasing(node.left)) {
      return false;
    }
    if (prev != null && node.val <= prev) {
      return false;
    }
    prev = (long) node.val;
    return inorderIncreasing(node.right);
  }

  private static TreeNode counterexample() {
    TreeNode root = new TreeNode(10);
    root.left = new TreeNode(5);
    root.left.right = new TreeNode(12);
    return root;
  }

  private static TreeNode edgeSample() {
    TreeNode root = new TreeNode(Integer.MIN_VALUE);
    root.right = new TreeNode(Integer.MAX_VALUE);
    return root;
  }

  public static void main(String[] args) {
    System.out.println(
        "=== Validate BST (LC 98): the rule is GLOBAL, not just parent vs child ===");
    System.out.println(
        "  pass a (low, high) window down; a left turn tightens high, a right turn low.");
    System.out.println("  equivalently: an inorder walk must be strictly increasing.");
    System.out.println();

    TreeNode bad = counterexample();
    System.out.println("  classic counterexample: 10 with left child 5, and 5's RIGHT child 12.");
    System.out.println(
        "    parent-only check says valid (5<10, 12>5), but 12 is in 10's LEFT subtree.");
    System.out.println("    isValidByRange   = " + isValidByRange(bad));
    System.out.println("    isValidByInorder = " + isValidByInorder(bad));
    System.out.println();

    TreeNode good = new TreeNode(5);
    good.left = new TreeNode(1);
    good.right = new TreeNode(4);
    good.right.left = new TreeNode(3);
    good.right.right = new TreeNode(6);
    System.out.println("  LC 98 example 2 tree 5 / (1, 4 / (3,6)) is also INVALID:");
    System.out.println("    isValidByRange = " + isValidByRange(good));
    System.out.println();

    System.out.println(
        "  why long bounds: a node holding Integer.MIN/MAX_VALUE must still validate.");
    System.out.println(
        "    tree MIN_VALUE -> right MAX_VALUE isValid = " + isValidByRange(edgeSample()));
    System.out.println();

    System.out.println("  edge cases:");
    System.out.println("    null tree   -> " + isValidByRange(null));
    System.out.println("    single node -> " + isValidByRange(new TreeNode(1)));
  }
}
