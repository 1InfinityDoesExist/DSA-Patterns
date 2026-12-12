package com.codivora.education.trie.longestword;

public final class LongestWord {

  private static final int ALPHABET = 26;

  private final Node root = new Node();

  static final class Node {
    final Node[] children = new Node[ALPHABET];
    boolean isEndOfWord;
  }

  void insert(String word) {
    Node node = root;
    for (int i = 0; i < word.length(); i++) {
      int index = word.charAt(i) - 'a';
      if (node.children[index] == null) {
        node.children[index] = new Node();
      }
      node = node.children[index];
    }
    node.isEndOfWord = true;
  }

  private String best = "";

  String longestWord(String[] words) {
    for (String word : words) {
      insert(word);
    }
    best = "";
    dfs(root, new StringBuilder());
    return best;
  }

  private void dfs(Node node, StringBuilder path) {
    if (path.length() > best.length()
        || (path.length() == best.length() && path.toString().compareTo(best) < 0)) {
      if (path.length() > 0) {
        best = path.toString();
      }
    }
    for (int i = 0; i < ALPHABET; i++) {
      Node child = node.children[i];
      if (child != null && child.isEndOfWord) {
        path.append((char) ('a' + i));
        dfs(child, path);
        path.deleteCharAt(path.length() - 1);
      }
    }
  }

  public static void main(String[] args) {
    System.out.println(
        "=== Longest Word in Dictionary (LC 720): buildable one letter at a time ===");
    System.out.println("  DFS only descends into children that are THEMSELVES word-ends -> every");
    System.out.println(
        "  prefix along the path is a valid word. Ties break lexicographically smallest.");
    System.out.println();

    LongestWord solver = new LongestWord();
    String[] words = {"w", "wo", "wor", "worl", "world"};
    System.out.println("  words: w, wo, wor, worl, world");
    System.out.println("  longest buildable = \"" + solver.longestWord(words) + "\"");
    System.out.println();

    LongestWord tie = new LongestWord();
    String[] words2 = {"a", "banana", "app", "appl", "ap", "apply", "apple"};
    System.out.println("  words: a, banana, app, appl, ap, apply, apple");
    System.out.println(
        "  longest buildable (apply vs apple -> lexicographically smaller) = \""
            + tie.longestWord(words2)
            + "\"");
    System.out.println();

    System.out.println("  edge cases:");
    LongestWord none = new LongestWord();
    System.out.println(
        "    no chain buildable {abc} -> \"" + none.longestWord(new String[] {"abc"}) + "\"");
    LongestWord single = new LongestWord();
    System.out.println(
        "    single letter {b}        -> \"" + single.longestWord(new String[] {"b"}) + "\"");
  }
}
