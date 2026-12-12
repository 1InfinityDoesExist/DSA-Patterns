package com.codivora.education.graphs.topo;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Queue;

public final class TopologicalSort {

  private final int vertexCount;
  private final List<List<Integer>> adjacency;

  TopologicalSort(int vertexCount) {
    this.vertexCount = vertexCount;
    this.adjacency = new ArrayList<>();
    for (int i = 0; i < vertexCount; i++) {
      adjacency.add(new ArrayList<>());
    }
  }

  void addEdge(int from, int to) {
    adjacency.get(from).add(to);
  }

  List<Integer> kahn() {
    int[] inDegree = new int[vertexCount];
    for (List<Integer> neighbors : adjacency) {
      for (int neighbor : neighbors) {
        inDegree[neighbor]++;
      }
    }
    Queue<Integer> queue = new ArrayDeque<>();
    for (int node = 0; node < vertexCount; node++) {
      if (inDegree[node] == 0) {
        queue.add(node);
      }
    }
    List<Integer> order = new ArrayList<>();
    while (!queue.isEmpty()) {
      int node = queue.poll();
      order.add(node);
      for (int neighbor : adjacency.get(node)) {
        if (--inDegree[neighbor] == 0) {
          queue.add(neighbor);
        }
      }
    }
    if (order.size() < vertexCount) {
      return List.of();
    }
    return order;
  }

  List<Integer> dfsOrder() {
    boolean[] visited = new boolean[vertexCount];
    List<Integer> finishOrder = new ArrayList<>();
    for (int node = 0; node < vertexCount; node++) {
      if (!visited[node]) {
        dfs(node, visited, finishOrder);
      }
    }
    Collections.reverse(finishOrder);
    return finishOrder;
  }

  private void dfs(int node, boolean[] visited, List<Integer> finishOrder) {
    visited[node] = true;
    for (int neighbor : adjacency.get(node)) {
      if (!visited[neighbor]) {
        dfs(neighbor, visited, finishOrder);
      }
    }
    finishOrder.add(node);
  }

  public static void main(String[] args) {
    System.out.println("=== Topological sort: Kahn's in-degree queue + DFS reverse post-order ===");
    System.out.println("  DAG edges: 0->1 0->2 1->3 2->3  (V=4)");
    System.out.println();

    TopologicalSort dag = new TopologicalSort(4);
    dag.addEdge(0, 1);
    dag.addEdge(0, 2);
    dag.addEdge(1, 3);
    dag.addEdge(2, 3);

    System.out.println("  Kahn's (peel in-degree 0): " + dag.kahn());
    System.out.println("  DFS reverse finish order : " + dag.dfsOrder());
    System.out.println("  (both are valid; a DAG can have several correct orders)");
    System.out.println();

    System.out.println("  cycle detection for free: add 3->0 so nothing has in-degree 0:");
    TopologicalSort cyclic = new TopologicalSort(4);
    cyclic.addEdge(0, 1);
    cyclic.addEdge(1, 2);
    cyclic.addEdge(2, 3);
    cyclic.addEdge(3, 0);
    List<Integer> order = cyclic.kahn();
    System.out.println(
        "    Kahn's result = " + order + (order.isEmpty() ? "  (processed < V => CYCLE)" : ""));
    System.out.println();

    System.out.println("  edge cases:");
    System.out.println("    3 isolated nodes -> " + new TopologicalSort(3).kahn());
    TopologicalSort chain = new TopologicalSort(3);
    chain.addEdge(0, 1);
    chain.addEdge(1, 2);
    System.out.println("    forced chain     -> " + chain.kahn());
  }
}
