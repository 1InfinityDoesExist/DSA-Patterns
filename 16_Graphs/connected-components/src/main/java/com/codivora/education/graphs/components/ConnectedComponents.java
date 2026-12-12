package com.codivora.education.graphs.components;

import java.util.ArrayList;
import java.util.List;

public final class ConnectedComponents {

  private final int vertexCount;
  private final List<List<Integer>> adjacency;

  ConnectedComponents(int vertexCount) {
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

  List<List<Integer>> components() {
    List<List<Integer>> result = new ArrayList<>();
    boolean[] visited = new boolean[vertexCount];
    for (int start = 0; start < vertexCount; start++) {
      if (!visited[start]) {
        List<Integer> component = new ArrayList<>();
        collect(start, visited, component);
        result.add(component);
      }
    }
    return result;
  }

  private void collect(int node, boolean[] visited, List<Integer> component) {
    visited[node] = true;
    component.add(node);
    for (int neighbor : adjacency.get(node)) {
      if (!visited[neighbor]) {
        collect(neighbor, visited, component);
      }
    }
  }

  public static void main(String[] args) {
    System.out.println(
        "=== Connected components: loop all starts, one DFS launch per component ===");
    System.out.println("  edges: 0-1 1-2  3-4  (node 5 isolated), V=6");
    System.out.println();

    ConnectedComponents graph = new ConnectedComponents(6);
    graph.addEdge(0, 1);
    graph.addEdge(1, 2);
    graph.addEdge(3, 4);

    List<List<Integer>> components = graph.components();
    System.out.println("  count = " + components.size());
    for (int i = 0; i < components.size(); i++) {
      System.out.println("    component " + (i + 1) + " = " + components.get(i));
    }
    System.out.println();

    System.out.println("  edge cases:");
    System.out.println(
        "    empty graph (V=0) -> "
            + new ConnectedComponents(0).components().size()
            + " components");
    ConnectedComponents full = new ConnectedComponents(4);
    full.addEdge(0, 1);
    full.addEdge(1, 2);
    full.addEdge(2, 3);
    System.out.println("    one chain 0-1-2-3 -> " + full.components().size() + " component");
    System.out.println(
        "    3 isolated nodes  -> "
            + new ConnectedComponents(3).components().size()
            + " components");
  }
}
