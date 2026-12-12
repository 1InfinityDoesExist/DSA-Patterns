package com.codivora.education.graphs.wordladder;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;

public final class WordLadder {

  private WordLadder() {}

  static int ladderLength(String begin, String end, List<String> wordList) {
    Set<String> dictionary = new HashSet<>(wordList);
    if (!dictionary.contains(end)) {
      return 0;
    }
    Queue<String> queue = new ArrayDeque<>();
    Set<String> visited = new HashSet<>();
    queue.add(begin);
    visited.add(begin);
    int steps = 1;
    while (!queue.isEmpty()) {
      int levelSize = queue.size();
      for (int i = 0; i < levelSize; i++) {
        String word = queue.poll();
        if (word.equals(end)) {
          return steps;
        }
        for (String neighbor : oneLetterNeighbors(word, dictionary)) {
          if (visited.add(neighbor)) {
            queue.add(neighbor);
          }
        }
      }
      steps++;
    }
    return 0;
  }

  private static Set<String> oneLetterNeighbors(String word, Set<String> dictionary) {
    Set<String> neighbors = new HashSet<>();
    char[] letters = word.toCharArray();
    for (int position = 0; position < letters.length; position++) {
      char original = letters[position];
      for (char candidate = 'a'; candidate <= 'z'; candidate++) {
        if (candidate == original) {
          continue;
        }
        letters[position] = candidate;
        String next = new String(letters);
        if (dictionary.contains(next)) {
          neighbors.add(next);
        }
      }
      letters[position] = original;
    }
    return neighbors;
  }

  public static void main(String[] args) {
    System.out.println("=== Word Ladder: BFS on the one-letter-apart word graph (LC 127) ===");
    System.out.println();

    List<String> words = List.of("hot", "dot", "dog", "lot", "log", "cog");
    System.out.println("  hit -> cog, dictionary " + words);
    System.out.println(
        "    length = "
            + ladderLength("hit", "cog", words)
            + "  (hit->hot->dot->dog->cog, 5 words)");
    System.out.println();

    System.out.println("  edge cases:");
    System.out.println(
        "    end word not in dictionary -> "
            + ladderLength("hit", "cog", List.of("hot", "dot", "dog", "lot", "log")));
    System.out.println(
        "    begin already == end       -> " + ladderLength("hit", "hit", List.of("hit")));
    System.out.println(
        "    no bridge word available   -> " + ladderLength("hit", "cog", List.of("cog")));
  }
}
