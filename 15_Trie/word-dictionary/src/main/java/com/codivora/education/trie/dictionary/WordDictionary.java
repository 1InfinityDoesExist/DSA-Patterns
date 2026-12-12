package com.codivora.education.trie.dictionary;

public final class WordDictionary {

  private static final int ALPHABET = 26;

  private final Node root = new Node();

  static final class Node {
    final Node[] children = new Node[ALPHABET];
    boolean isEndOfWord;
  }

  void addWord(String word) {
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

  boolean search(String word) {
    return dfs(root, word, 0);
  }

  private boolean dfs(Node node, String word, int depth) {
    if (node == null) {
      return false;
    }
    if (depth == word.length()) {
      return node.isEndOfWord;
    }
    char c = word.charAt(depth);
    if (c == '.') {
      for (Node child : node.children) {
        if (dfs(child, word, depth + 1)) {
          return true;
        }
      }
      return false;
    }
    return dfs(node.children[c - 'a'], word, depth + 1);
  }

  public static void main(String[] args) {
    System.out.println(
        "=== Add & Search Words (LC 211): the '.' wildcard = trie + backtracking ===");
    System.out.println("  a normal char walks one child; a '.' branches into EVERY child via DFS.");
    System.out.println("  any branch that completes the word returns true.");
    System.out.println();

    WordDictionary dictionary = new WordDictionary();
    for (String word : new String[] {"bad", "dad", "mad"}) {
      dictionary.addWord(word);
    }
    System.out.println("  added: bad, dad, mad");
    System.out.println();

    String[] queries = {"bad", "pad", ".ad", "b..", "b.", "...", "..d"};
    for (String query : queries) {
      System.out.printf("    search(\"%s\") = %b%n", query, dictionary.search(query));
    }
    System.out.println();

    System.out.println("  edge cases:");
    System.out.println(
        "    all wildcards on wrong length \"....\" -> " + dictionary.search("...."));
    WordDictionary empty = new WordDictionary();
    System.out.println("    search empty dictionary \".\"          -> " + empty.search("."));
  }
}
