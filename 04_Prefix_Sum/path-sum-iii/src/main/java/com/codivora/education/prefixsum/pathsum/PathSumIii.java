package com.codivora.education.prefixsum.pathsum;

import java.util.HashMap;
import java.util.Map;

public final class PathSumIii {

  private PathSumIii() {}

  static final class TreeNode {
    final int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
      this.val = val;
    }
  }

  static int pathSum(TreeNode root, int target) {
    Map<Long, Integer> prefixCounts = new HashMap<>();
    prefixCounts.put(0L, 1);
    return dfs(root, 0L, target, prefixCounts);
  }

  private static int dfs(TreeNode node, long running, int target, Map<Long, Integer> prefixCounts) {
    if (node == null) {
      return 0;
    }
    running += node.val;
    long needed = running - target;
    int paths = prefixCounts.getOrDefault(needed, 0);
    prefixCounts.merge(running, 1, Integer::sum);
    paths += dfs(node.left, running, target, prefixCounts);
    paths += dfs(node.right, running, target, prefixCounts);
    prefixCounts.merge(running, -1, Integer::sum);
    return paths;
  }

  public static void main(String[] args) {
    System.out.println("=== Path Sum III: the prefix map climbs a tree (O(n)) ===");
    System.out.println("  count downward paths summing to target; backtrack the map on the way up");
    System.out.println();

    TreeNode root = new TreeNode(10);
    root.left = new TreeNode(5);
    root.right = new TreeNode(-3);
    root.left.left = new TreeNode(3);
    root.left.right = new TreeNode(2);
    root.right.right = new TreeNode(11);
    root.left.left.left = new TreeNode(3);
    root.left.left.right = new TreeNode(-2);
    root.left.right.right = new TreeNode(1);

    System.out.println("  tree rooted at 10, target=8 -> paths = " + pathSum(root, 8));
    System.out.println("  target=18 -> paths = " + pathSum(root, 18));
    System.out.println();

    TreeNode single = new TreeNode(1);
    System.out.println("  edge single node target=1 -> " + pathSum(single, 1));
    System.out.println("  edge empty tree target=0 -> " + pathSum(null, 0));
  }
}
