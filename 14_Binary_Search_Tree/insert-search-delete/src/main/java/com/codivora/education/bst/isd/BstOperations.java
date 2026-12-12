package com.codivora.education.bst.isd;

import java.util.ArrayList;
import java.util.List;

public final class BstOperations {

  private BstOperations() {}

  static final class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
      this.val = val;
    }
  }

  static TreeNode insert(TreeNode node, int value) {
    if (node == null) {
      return new TreeNode(value);
    }
    if (value < node.val) {
      node.left = insert(node.left, value);
    } else if (value > node.val) {
      node.right = insert(node.right, value);
    }
    return node;
  }

  static boolean search(TreeNode node, int value) {
    while (node != null) {
      if (value == node.val) {
        return true;
      }
      node = value < node.val ? node.left : node.right;
    }
    return false;
  }

  static TreeNode delete(TreeNode node, int value) {
    if (node == null) {
      return null;
    }
    if (value < node.val) {
      node.left = delete(node.left, value);
    } else if (value > node.val) {
      node.right = delete(node.right, value);
    } else {
      if (node.left == null) {
        return node.right;
      }
      if (node.right == null) {
        return node.left;
      }
      TreeNode successor = node.right;
      while (successor.left != null) {
        successor = successor.left;
      }
      node.val = successor.val;
      node.right = delete(node.right, successor.val);
    }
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

  public static void main(String[] args) {
    System.out.println("=== BST insert / search / delete: every op walks ONE path -> O(h) ===");
    System.out.println(
        "  insert falls to an empty leaf; delete's 3 cases end in the successor swap.");
    System.out.println();

    TreeNode root = null;
    int[] values = {8, 3, 10, 1, 6, 14, 4, 7, 13};
    for (int value : values) {
      root = insert(root, value);
    }
    System.out.println("  inserted 8,3,10,1,6,14,4,7,13");
    System.out.println("  inorder (sorted) = " + inorder(root, new ArrayList<>()));
    System.out.println();

    System.out.println("  search 7  -> " + search(root, 7));
    System.out.println("  search 5  -> " + search(root, 5));
    System.out.println();

    System.out.println("  delete leaf (7):");
    root = delete(root, 7);
    System.out.println("    inorder = " + inorder(root, new ArrayList<>()));
    System.out.println("  delete one-child node (14 has only left child 13):");
    root = delete(root, 14);
    System.out.println("    inorder = " + inorder(root, new ArrayList<>()));
    System.out.println("  delete two-child node (3): successor is 4 (leftmost of right subtree):");
    root = delete(root, 3);
    System.out.println("    inorder = " + inorder(root, new ArrayList<>()));
    System.out.println();

    System.out.println("  edge cases:");
    System.out.println(
        "    delete missing key 99 -> " + inorder(delete(root, 99), new ArrayList<>()));
    System.out.println("    search in empty tree  -> " + search(null, 1));
  }
}
