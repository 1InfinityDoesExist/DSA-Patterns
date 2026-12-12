package com.codivora.education.trie.replace;

import java.util.List;

public final class ReplaceWords {

  private static final int ALPHABET = 26;

  private final Node root = new Node();

  static final class Node {
    final Node[] children = new Node[ALPHABET];
    boolean isEndOfWord;
  }

  void insert(String root) {
    Node node = this.root;
    for (int i = 0; i < root.length(); i++) {
      int index = root.charAt(i) - 'a';
      if (node.children[index] == null) {
        node.children[index] = new Node();
      }
      node = node.children[index];
    }
    node.isEndOfWord = true;
  }

  String shortestRoot(String word) {
    Node node = root;
    StringBuilder prefix = new StringBuilder();
    for (int i = 0; i < word.length(); i++) {
      int index = word.charAt(i) - 'a';
      if (node.children[index] == null) {
        return word;
      }
      prefix.append(word.charAt(i));
      node = node.children[index];
      if (node.isEndOfWord) {
        return prefix.toString();
      }
    }
    return word;
  }

  String replaceSentence(List<String> roots, String sentence) {
    for (String root : roots) {
      insert(root);
    }
    StringBuilder result = new StringBuilder();
    for (String word : sentence.split(" ")) {
      if (result.length() > 0) {
        result.append(' ');
      }
      result.append(shortestRoot(word));
    }
    return result.toString();
  }

  public static void main(String[] args) {
    System.out.println("=== Replace Words (LC 648): stop at the FIRST isEndOfWord on the walk ===");
    System.out.println("  the first root flag you touch is the shortest matching root; emit it.");
    System.out.println("  hit a missing child before any flag -> no root matched, keep the word.");
    System.out.println();

    ReplaceWords solver = new ReplaceWords();
    List<String> roots = List.of("cat", "bat", "rat");
    String sentence = "the cattle was rattled by the battery";
    System.out.println("  roots: " + roots);
    System.out.println("  input:  \"" + sentence + "\"");
    String replaced = solver.replaceSentence(roots, sentence);
    System.out.println("  output: \"" + replaced + "\"");
    System.out.println();

    System.out.println("  per word (shortest root or the word unchanged):");
    for (String word : sentence.split(" ")) {
      System.out.printf("    %-8s -> %s%n", word, solver.shortestRoot(word));
    }
    System.out.println();

    System.out.println(
        "  edge case: a word that IS a root stays itself (cat -> cat): "
            + solver.shortestRoot("cat"));
    System.out.println(
        "  edge case: no matching root keeps the word (the -> the): " + solver.shortestRoot("the"));
  }
}
