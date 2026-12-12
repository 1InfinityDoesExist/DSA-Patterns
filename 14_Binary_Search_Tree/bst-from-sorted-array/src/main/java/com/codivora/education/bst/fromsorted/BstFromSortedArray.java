package com.codivora.education.bst.fromsorted;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class BstFromSortedArray {

  private BstFromSortedArray() {}

  static final class TreeNode {
    final int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
      this.val = val;
    }
  }

  static TreeNode sortedArrayToBst(int[] sorted) {
    return build(sorted, 0, sorted.length - 1);
  }

  private static TreeNode build(int[] sorted, int lo, int hi) {
    if (lo > hi) {
      return null;
    }
    int mid = lo + (hi - lo) / 2;
    TreeNode node = new TreeNode(sorted[mid]);
    node.left = build(sorted, lo, mid - 1);
    node.right = build(sorted, mid + 1, hi);
    return node;
  }

  private static int height(TreeNode node) {
    if (node == null) {
      return 0;
    }
    return 1 + Math.max(height(node.left), height(node.right));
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

  private static List<Integer> preorder(TreeNode node, List<Integer> out) {
    if (node == null) {
      return out;
    }
    out.add(node.val);
    preorder(node.left, out);
    preorder(node.right, out);
    return out;
  }

  public static void main(String[] args) {
    System.out.println("=== BST from Sorted Array (LC 108): middle = root, recurse halves ===");
    System.out.println("  binary search run backwards -> a height-balanced BST by construction.");
    System.out.println();

    int[] sorted = {-10, -3, 0, 5, 9, 12, 20};
    System.out.println("  sorted input: " + Arrays.toString(sorted));
    TreeNode root = sortedArrayToBst(sorted);
    System.out.println("  root (middle element) = " + root.val);
    System.out.println("  preorder (root-first) = " + preorder(root, new ArrayList<>()));
    System.out.println("  inorder  (recovers input, sorted) = " + inorder(root, new ArrayList<>()));
    System.out.printf(
        "  height = %d, which is ceil(log2(%d))+1-ish -> balanced%n", height(root), sorted.length);
    System.out.println();

    System.out.println("  edge cases:");
    TreeNode empty = sortedArrayToBst(new int[] {});
    System.out.println("    empty array -> root null = " + (empty == null));
    TreeNode single = sortedArrayToBst(new int[] {7});
    System.out.println(
        "    single element -> "
            + inorder(single, new ArrayList<>())
            + ", height "
            + height(single));
    int[] two = {1, 2};
    System.out.println("    two elements -> height " + height(sortedArrayToBst(two)));
  }
}
