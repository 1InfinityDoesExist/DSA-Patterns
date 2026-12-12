package com.codivora.education.treedfs.invert;

import java.util.ArrayList;
import java.util.List;

public final class InvertTree {

  private InvertTree() {}

  static final class TreeNode {
    final int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
      this.val = val;
    }
  }

  static TreeNode invert(TreeNode node) {
    if (node == null) {
      return null;
    }
    TreeNode invertedLeft = invert(node.left);
    TreeNode invertedRight = invert(node.right);
    node.left = invertedRight;
    node.right = invertedLeft;
    return node;
  }

  private static List<Integer> inorder(TreeNode node, List<Integer> out) {
    if (node == null) {
      return out;
    }
    inorder(node.left, out);
    out.add(node.val);
    inorder(node.right, out);
    return out;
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
        "=== Invert Tree (LC 226): mirror the tree — swap children after recursion ===");
    System.out.println("  post-order shape: invert both subtrees, then swap this node's children.");
    System.out.println("  a mirror flips inorder into reverse-inorder.");
    System.out.println();

    TreeNode root = sample();
    System.out.println("  tree: 4 / (2 / (1,3), 7 / (6,9))");
    System.out.println("  inorder before invert: " + inorder(root, new ArrayList<>()));

    invert(root);
    System.out.println("  inorder after invert:  " + inorder(root, new ArrayList<>()));
    System.out.println("  (mirror = the reverse of the original inorder)");
    System.out.println();

    System.out.println("  edge cases:");
    System.out.println("    null tree invert -> " + invert(null));
    TreeNode single = new TreeNode(1);
    System.out.println(
        "    single node stays itself -> " + inorder(invert(single), new ArrayList<>()));
  }
}
