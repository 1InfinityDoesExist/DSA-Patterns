package com.codivora.education.treedfs.traversals;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public final class Traversals {

  private Traversals() {}

  static final class TreeNode {
    final int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
      this.val = val;
    }
  }

  static List<Integer> preorderRecursive(TreeNode node, List<Integer> out) {
    if (node == null) {
      return out;
    }
    out.add(node.val);
    preorderRecursive(node.left, out);
    preorderRecursive(node.right, out);
    return out;
  }

  static List<Integer> inorderRecursive(TreeNode node, List<Integer> out) {
    if (node == null) {
      return out;
    }
    inorderRecursive(node.left, out);
    out.add(node.val);
    inorderRecursive(node.right, out);
    return out;
  }

  static List<Integer> postorderRecursive(TreeNode node, List<Integer> out) {
    if (node == null) {
      return out;
    }
    postorderRecursive(node.left, out);
    postorderRecursive(node.right, out);
    out.add(node.val);
    return out;
  }

  static List<Integer> preorderIterative(TreeNode root) {
    List<Integer> out = new ArrayList<>();
    if (root == null) {
      return out;
    }
    Deque<TreeNode> stack = new ArrayDeque<>();
    stack.push(root);
    while (!stack.isEmpty()) {
      TreeNode node = stack.pop();
      out.add(node.val);
      if (node.right != null) {
        stack.push(node.right);
      }
      if (node.left != null) {
        stack.push(node.left);
      }
    }
    return out;
  }

  static List<Integer> inorderIterative(TreeNode root) {
    List<Integer> out = new ArrayList<>();
    Deque<TreeNode> stack = new ArrayDeque<>();
    TreeNode node = root;
    while (node != null || !stack.isEmpty()) {
      while (node != null) {
        stack.push(node);
        node = node.left;
      }
      node = stack.pop();
      out.add(node.val);
      node = node.right;
    }
    return out;
  }

  static List<Integer> postorderIterative(TreeNode root) {
    List<Integer> out = new ArrayList<>();
    if (root == null) {
      return out;
    }
    Deque<TreeNode> stack = new ArrayDeque<>();
    stack.push(root);
    while (!stack.isEmpty()) {
      TreeNode node = stack.pop();
      out.add(0, node.val);
      if (node.left != null) {
        stack.push(node.left);
      }
      if (node.right != null) {
        stack.push(node.right);
      }
    }
    return out;
  }

  static List<Integer> inorderMorris(TreeNode root) {
    List<Integer> out = new ArrayList<>();
    TreeNode node = root;
    while (node != null) {
      if (node.left == null) {
        out.add(node.val);
        node = node.right;
        continue;
      }
      TreeNode predecessor = node.left;
      while (predecessor.right != null && predecessor.right != node) {
        predecessor = predecessor.right;
      }
      if (predecessor.right == null) {
        predecessor.right = node;
        node = node.left;
      } else {
        predecessor.right = null;
        out.add(node.val);
        node = node.right;
      }
    }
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
        "=== Tree DFS traversals: pre / in / post differ only in WHEN the node acts ===");
    System.out.println("  tree:        4");
    System.out.println("            /     \\");
    System.out.println("           2       7");
    System.out.println("          / \\     / \\");
    System.out.println("         1   3   6   9");
    System.out.println();

    TreeNode root = sample();
    System.out.println(
        "  preorder  (node,left,right) recursive: " + preorderRecursive(root, new ArrayList<>()));
    System.out.println("  preorder  iterative (explicit stack):  " + preorderIterative(root));
    System.out.println();
    System.out.println(
        "  inorder   (left,node,right) recursive: " + inorderRecursive(root, new ArrayList<>()));
    System.out.println("  inorder   iterative (explicit stack):  " + inorderIterative(root));
    System.out.println("  inorder   Morris (O(1) extra space):   " + inorderMorris(root));
    System.out.println("  note: on a BST inorder comes out SORTED.");
    System.out.println();
    System.out.println(
        "  postorder (left,right,node) recursive: " + postorderRecursive(root, new ArrayList<>()));
    System.out.println("  postorder iterative (reverse of mod):  " + postorderIterative(root));
    System.out.println();

    System.out.println("  edge case: null tree -> " + preorderRecursive(null, new ArrayList<>()));
    TreeNode single = new TreeNode(42);
    System.out.println("  edge case: single node -> " + inorderIterative(single));
  }
}
