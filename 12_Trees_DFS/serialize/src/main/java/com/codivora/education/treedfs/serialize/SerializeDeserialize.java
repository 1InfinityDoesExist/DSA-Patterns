package com.codivora.education.treedfs.serialize;

import java.util.ArrayDeque;
import java.util.Deque;

public final class SerializeDeserialize {

  private SerializeDeserialize() {}

  static final class TreeNode {
    final int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
      this.val = val;
    }
  }

  static String serialize(TreeNode root) {
    StringBuilder sb = new StringBuilder();
    writePreorder(root, sb);
    return sb.toString().trim();
  }

  private static void writePreorder(TreeNode node, StringBuilder sb) {
    if (node == null) {
      sb.append("# ");
      return;
    }
    sb.append(node.val).append(' ');
    writePreorder(node.left, sb);
    writePreorder(node.right, sb);
  }

  static TreeNode deserialize(String data) {
    Deque<String> tokens = new ArrayDeque<>();
    for (String token : data.split(" ")) {
      tokens.addLast(token);
    }
    return readPreorder(tokens);
  }

  private static TreeNode readPreorder(Deque<String> tokens) {
    String token = tokens.pollFirst();
    if (token == null || token.equals("#")) {
      return null;
    }
    TreeNode node = new TreeNode(Integer.parseInt(token));
    node.left = readPreorder(tokens);
    node.right = readPreorder(tokens);
    return node;
  }

  private static TreeNode sample() {
    TreeNode root = new TreeNode(1);
    root.left = new TreeNode(2);
    root.right = new TreeNode(3);
    root.right.left = new TreeNode(4);
    root.right.right = new TreeNode(5);
    return root;
  }

  public static void main(String[] args) {
    System.out.println("=== Serialize / Deserialize (LC 297): preorder + '#' null markers ===");
    System.out.println("  null markers make one string decode to EXACTLY one tree (no ambiguity).");
    System.out.println(
        "  deserialize consumes tokens in the same preorder; '#' is the null base case.");
    System.out.println();

    TreeNode root = sample();
    String encoded = serialize(root);
    System.out.println("  tree: 1 / (2, 3 / (4, 5))");
    System.out.println("  serialize   -> \"" + encoded + "\"");

    TreeNode rebuilt = deserialize(encoded);
    String reEncoded = serialize(rebuilt);
    System.out.println("  deserialize -> re-serialize -> \"" + reEncoded + "\"");
    System.out.println("  round-trip identical = " + encoded.equals(reEncoded));
    System.out.println();

    System.out.println("  edge cases:");
    String nullEncoded = serialize(null);
    System.out.println("    null tree serialize -> \"" + nullEncoded + "\"");
    System.out.println(
        "    null round-trip identical = "
            + nullEncoded.equals(serialize(deserialize(nullEncoded))));
    TreeNode single = new TreeNode(42);
    System.out.println("    single node serialize -> \"" + serialize(single) + "\"");
  }
}
