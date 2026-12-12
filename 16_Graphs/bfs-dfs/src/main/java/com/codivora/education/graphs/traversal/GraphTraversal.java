package com.codivora.education.graphs.traversal;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Queue;

public final class GraphTraversal {

  private final int vertexCount;
  private final List<List<Integer>> adjacency;

  GraphTraversal(int vertexCount) {
    this.vertexCount = vertexCount;
    this.adjacency = new ArrayList<>();
    for (int i = 0; i < vertexCount; i++) {
      adjacency.add(new ArrayList<>());
    }
  }

  void addEdge(int from, int to) {
    adjacency.get(from).add(to);
    adjacency.get(to).add(from);
  }

  List<Integer> bfs(int source) {
    List<Integer> order = new ArrayList<>();
    boolean[] visited = new boolean[vertexCount];
    int[] distance = new int[vertexCount];
    Queue<Integer> queue = new ArrayDeque<>();
    visited[source] = true;
    queue.add(source);
    while (!queue.isEmpty()) {
      int node = queue.poll();
      order.add(node);
      for (int neighbor : adjacency.get(node)) {
        if (!visited[neighbor]) {
          visited[neighbor] = true;
          distance[neighbor] = distance[node] + 1;
          queue.add(neighbor);
        }
      }
    }
    System.out.println(
        "    distance rings from " + source + ": " + distanceString(distance, visited));
    return order;
  }

  List<Integer> dfsRecursive(int source) {
    List<Integer> order = new ArrayList<>();
    boolean[] visited = new boolean[vertexCount];
    dfs(source, visited, order);
    return order;
  }

  private void dfs(int node, boolean[] visited, List<Integer> order) {
    visited[node] = true;
    order.add(node);
    for (int neighbor : adjacency.get(node)) {
      if (!visited[neighbor]) {
        dfs(neighbor, visited, order);
      }
    }
  }

  List<Integer> dfsIterative(int source) {
    List<Integer> order = new ArrayList<>();
    boolean[] visited = new boolean[vertexCount];
    Deque<Integer> stack = new ArrayDeque<>();
    stack.push(source);
    while (!stack.isEmpty()) {
      int node = stack.pop();
      if (visited[node]) {
        continue;
      }
      visited[node] = true;
      order.add(node);
      List<Integer> neighbors = adjacency.get(node);
      for (int i = neighbors.size() - 1; i >= 0; i--) {
        int neighbor = neighbors.get(i);
        if (!visited[neighbor]) {
          stack.push(neighbor);
        }
      }
    }
    return order;
  }

  private String distanceString(int[] distance, boolean[] visited) {
    List<String> parts = new ArrayList<>();
    for (int i = 0; i < vertexCount; i++) {
      if (visited[i]) {
        parts.add(i + ":" + distance[i]);
      }
    }
    return "{" + String.join(" ", parts) + "}";
  }

  public static void main(String[] args) {
    System.out.println("=== BFS & DFS on an adjacency list ===");
    System.out.println("  edges: 0-1 0-2 1-3 2-3 3-4  (undirected, V=5)");
    System.out.println();

    GraphTraversal graph = new GraphTraversal(5);
    graph.addEdge(0, 1);
    graph.addEdge(0, 2);
    graph.addEdge(1, 3);
    graph.addEdge(2, 3);
    graph.addEdge(3, 4);

    System.out.println("  BFS visits in distance rings; first touch = a shortest path:");
    System.out.println("    order = " + graph.bfs(0));
    System.out.println();

    System.out.println("  DFS dives down one branch first (recursive vs explicit stack agree):");
    System.out.println("    recursive = " + graph.dfsRecursive(0));
    System.out.println("    iterative = " + graph.dfsIterative(0));
    System.out.println();

    System.out.println("  edge cases:");
    GraphTraversal single = new GraphTraversal(1);
    System.out.println("    single node BFS      = " + single.bfs(0));
    GraphTraversal triangle = new GraphTraversal(3);
    triangle.addEdge(0, 1);
    triangle.addEdge(1, 2);
    triangle.addEdge(2, 0);
    System.out.println(
        "    cycle 0-1-2-0 (visited set prevents infinite loop) = " + triangle.dfsRecursive(0));
  }
}
