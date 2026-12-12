package com.codivora.education.trie.basic;

public final class Trie {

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

  boolean search(String word) {
    Node node = walk(word);
    return node != null && node.isEndOfWord;
  }

  boolean startsWith(String prefix) {
    return walk(prefix) != null;
  }

  private Node walk(String text) {
    Node node = root;
    for (int i = 0; i < text.length(); i++) {
      int index = text.charAt(i) - 'a';
      if (node.children[index] == null) {
        return null;
      }
      node = node.children[index];
    }
    return node;
  }

  void delete(String word) {
    delete(root, word, 0);
  }

  private boolean delete(Node node, String word, int depth) {
    if (node == null) {
      return false;
    }
    if (depth == word.length()) {
      node.isEndOfWord = false;
    } else {
      int index = word.charAt(depth) - 'a';
      if (delete(node.children[index], word, depth + 1)) {
        node.children[index] = null;
      }
    }
    return !node.isEndOfWord && isChildless(node) && node != root;
  }

  private boolean isChildless(Node node) {
    for (Node child : node.children) {
      if (child != null) {
        return false;
      }
    }
    return true;
  }

  public static void main(String[] args) {
    System.out.println("=== Trie (LC 208): from-scratch 26-slot node array + isEndOfWord flag ===");
    System.out.println(
        "  the node stores NO character — the letter lives on the edge (child index).");
    System.out.println("  insert/search/startsWith are each one O(word length) walk.");
    System.out.println();

    Trie trie = new Trie();
    for (String word : new String[] {"cat", "car", "card", "dog"}) {
      trie.insert(word);
    }
    System.out.println("  inserted: cat, car, card, dog");
    System.out.println();

    System.out.println("  search vs startsWith differ by ONE line (the isEndOfWord check):");
    System.out.println("    search(\"car\")      = " + trie.search("car"));
    System.out.println(
        "    search(\"ca\")       = " + trie.search("ca") + "  (path exists but not a word)");
    System.out.println("    startsWith(\"ca\")   = " + trie.startsWith("ca"));
    System.out.println(
        "    search(\"cab\")      = " + trie.search("cab") + "  (child b is null, fail fast)");
    System.out.println("    startsWith(\"do\")   = " + trie.startsWith("do"));
    System.out.println();

    System.out.println("  delete keeps shared prefixes: delete \"car\" (card still lives):");
    trie.delete("car");
    System.out.println("    search(\"car\")  = " + trie.search("car"));
    System.out.println("    search(\"card\") = " + trie.search("card"));
    System.out.println(
        "    startsWith(\"car\") = " + trie.startsWith("car") + "  (path kept for card)");
    System.out.println();

    System.out.println("  edge cases:");
    System.out.println("    search empty trie for \"x\" -> " + new Trie().search("x"));
    Trie single = new Trie();
    single.insert("a");
    System.out.println("    single-letter word \"a\"    -> search " + single.search("a"));
  }
}
