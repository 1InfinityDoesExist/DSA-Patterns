package com.codivora.education.trie.wordsearch;

import java.util.ArrayList;
import java.util.List;

public final class WordSearchII {

  private static final int ALPHABET = 26;

  private WordSearchII() {}

  static final class Node {
    final Node[] children = new Node[ALPHABET];
    String word;
  }

  static Node buildTrie(String[] words) {
    Node root = new Node();
    for (String word : words) {
      Node node = root;
      for (int i = 0; i < word.length(); i++) {
        int index = word.charAt(i) - 'a';
        if (node.children[index] == null) {
          node.children[index] = new Node();
        }
        node = node.children[index];
      }
      node.word = word;
    }
    return root;
  }

  static List<String> findWords(char[][] board, String[] words) {
    Node root = buildTrie(words);
    List<String> found = new ArrayList<>();
    for (int row = 0; row < board.length; row++) {
      for (int col = 0; col < board[0].length; col++) {
        dfs(board, row, col, root, found);
      }
    }
    return found;
  }

  private static void dfs(char[][] board, int row, int col, Node node, List<String> found) {
    if (row < 0 || row >= board.length || col < 0 || col >= board[0].length) {
      return;
    }
    char letter = board[row][col];
    if (letter == '#') {
      return;
    }
    Node next = node.children[letter - 'a'];
    if (next == null) {
      return;
    }
    if (next.word != null) {
      found.add(next.word);
      next.word = null;
    }
    board[row][col] = '#';
    dfs(board, row + 1, col, next, found);
    dfs(board, row - 1, col, next, found);
    dfs(board, row, col + 1, next, found);
    dfs(board, row, col - 1, next, found);
    board[row][col] = letter;
  }

  private static char[][] grid() {
    return new char[][] {
      {'o', 'a', 'a', 'n'},
      {'e', 't', 'a', 'e'},
      {'i', 'h', 'k', 'r'},
      {'i', 'f', 'l', 'v'}
    };
  }

  public static void main(String[] args) {
    System.out.println("=== Word Search II (LC 212): trie as a pruning oracle over grid DFS ===");
    System.out.println(
        "  build ONE trie of the dictionary, DFS the grid walking the trie in lockstep;");
    System.out.println(
        "  no matching trie child -> prune instantly; store word on end node, null on hit.");
    System.out.println();

    char[][] board = grid();
    System.out.println("  grid:");
    for (char[] rowChars : board) {
      StringBuilder line = new StringBuilder("    ");
      for (char cell : rowChars) {
        line.append(cell).append(' ');
      }
      System.out.println(line);
    }
    System.out.println();

    String[] words = {"oath", "pea", "eat", "rain", "hklf", "hf"};
    System.out.println("  dictionary: oath, pea, eat, rain, hklf, hf");
    List<String> found = findWords(board, words);
    System.out.println("  found: " + found);
    System.out.println();

    System.out.println("  edge cases:");
    System.out.println("    no words present -> " + findWords(grid(), new String[] {"zzz", "qqq"}));
    char[][] single = {{'a'}};
    System.out.println("    1x1 grid {a}, dict {a} -> " + findWords(single, new String[] {"a"}));
  }
}
