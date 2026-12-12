package com.codivora.education.trie.autocomplete;

import java.util.ArrayList;
import java.util.List;

public final class Autocomplete {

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

  List<String> suggest(String prefix) {
    List<String> suggestions = new ArrayList<>();
    Node node = root;
    for (int i = 0; i < prefix.length(); i++) {
      int index = prefix.charAt(i) - 'a';
      if (node.children[index] == null) {
        return suggestions;
      }
      node = node.children[index];
    }
    collect(node, new StringBuilder(prefix), suggestions);
    return suggestions;
  }

  List<String> suggest(String prefix, int limit) {
    List<String> all = suggest(prefix);
    return all.size() <= limit ? all : all.subList(0, limit);
  }

  private void collect(Node node, StringBuilder path, List<String> out) {
    if (node.isEndOfWord) {
      out.add(path.toString());
    }
    for (int i = 0; i < ALPHABET; i++) {
      if (node.children[i] != null) {
        path.append((char) ('a' + i));
        collect(node.children[i], path, out);
        path.deleteCharAt(path.length() - 1);
      }
    }
  }

  public static void main(String[] args) {
    System.out.println("=== Autocomplete: walk to the prefix node O(L), then DFS its subtree ===");
    System.out.println("  everything below the prefix node IS the completion list.");
    System.out.println("  the a-to-z child scan makes the collected words come out sorted.");
    System.out.println();

    Autocomplete engine = new Autocomplete();
    for (String word : new String[] {"car", "card", "care", "cart", "dog", "dodge", "do"}) {
      engine.insert(word);
    }
    System.out.println("  dictionary: car, card, care, cart, dog, dodge, do");
    System.out.println();

    for (String prefix : new String[] {"car", "ca", "do", "z"}) {
      System.out.printf("    suggest(\"%s\") = %s%n", prefix, engine.suggest(prefix));
    }
    System.out.println();

    System.out.println("  top-K style limit (e.g. dropdown of 2):");
    System.out.println("    suggest(\"ca\", 2) = " + engine.suggest("ca", 2));
    System.out.println();

    System.out.println("  edge cases:");
    System.out.println("    empty prefix returns all words -> " + engine.suggest(""));
    System.out.println("    'do' is itself a word AND a prefix -> " + engine.suggest("do"));
  }
}
