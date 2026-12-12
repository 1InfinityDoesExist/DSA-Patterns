package com.codivora.education.graphs.zeroonebfs;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;

public final class ZeroOneBfs {

  private final int vertexCount;
  private final List<List<int[]>> adjacency;

  ZeroOneBfs(int vertexCount) {
    this.vertexCount = vertexCount;
    this.adjacency = new ArrayList<>();
    for (int i = 0; i < vertexCount; i++) {
      adjacency.add(new ArrayList<>());
    }
  }

  void addEdge(int from, int to, int weight) {
    adjacency.get(from).add(new int[] {to, weight});
  }

  int[] shortestPaths(int source) {
    int[] dist = new int[vertexCount];
    Arrays.fill(dist, Integer.MAX_VALUE);
    dist[source] = 0;
    Deque<Integer> deque = new ArrayDeque<>();
    deque.addFirst(source);
    while (!deque.isEmpty()) {
      int node = deque.pollFirst();
      for (int[] edge : adjacency.get(node)) {
        int neighbor = edge[0];
        int weight = edge[1];
        if (dist[node] + weight < dist[neighbor]) {
          dist[neighbor] = dist[node] + weight;
          if (weight == 0) {
            deque.addFirst(neighbor);
          } else {
            deque.addLast(neighbor);
          }
        }
      }
    }
    return dist;
  }

  public static void main(String[] args) {
    System.out.println("=== 0-1 BFS: deque, 0-edge to front, 1-edge to back (no heap) ===");
    System.out.println("  edges: 0->1(0) 1->2(1) 0->2(1) 2->3(0) 3->4(1)");
    System.out.println();

    ZeroOneBfs graph = new ZeroOneBfs(5);
    graph.addEdge(0, 1, 0);
    graph.addEdge(1, 2, 1);
    graph.addEdge(0, 2, 1);
    graph.addEdge(2, 3, 0);
    graph.addEdge(3, 4, 1);

    int[] dist = graph.shortestPaths(0);
    System.out.println("  dist from 0 = " + Arrays.toString(dist));
    System.out.println(
        "  node 1 free via the 0-edge; node 2 costs 1; node 3 free from 2; node 4 costs 2");
    System.out.println();

    System.out.println("  edge cases:");
    ZeroOneBfs allZero = new ZeroOneBfs(3);
    allZero.addEdge(0, 1, 0);
    allZero.addEdge(1, 2, 0);
    System.out.println("    all-zero chain -> " + Arrays.toString(allZero.shortestPaths(0)));
    ZeroOneBfs isolated = new ZeroOneBfs(2);
    System.out.println(
        "    unreachable node stays INF ("
            + (isolated.shortestPaths(0)[1] == Integer.MAX_VALUE)
            + ")");
  }
}
