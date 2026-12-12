package com.codivora.education.graphs.dijkstra;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

public final class Dijkstra {

  private final int vertexCount;
  private final List<List<int[]>> adjacency;

  Dijkstra(int vertexCount) {
    this.vertexCount = vertexCount;
    this.adjacency = new ArrayList<>();
    for (int i = 0; i < vertexCount; i++) {
      adjacency.add(new ArrayList<>());
    }
  }

  void addEdge(int from, int to, int weight) {
    adjacency.get(from).add(new int[] {to, weight});
  }

  int[] shortestPaths(int source, int[] parent) {
    int[] dist = new int[vertexCount];
    Arrays.fill(dist, Integer.MAX_VALUE);
    Arrays.fill(parent, -1);
    dist[source] = 0;
    PriorityQueue<int[]> heap = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
    heap.add(new int[] {source, 0});
    while (!heap.isEmpty()) {
      int[] top = heap.poll();
      int node = top[0];
      int cost = top[1];
      if (cost > dist[node]) {
        continue;
      }
      for (int[] edge : adjacency.get(node)) {
        int neighbor = edge[0];
        int weight = edge[1];
        if (dist[node] + weight < dist[neighbor]) {
          dist[neighbor] = dist[node] + weight;
          parent[neighbor] = node;
          heap.add(new int[] {neighbor, dist[neighbor]});
        }
      }
    }
    return dist;
  }

  static List<Integer> reconstruct(int target, int[] parent) {
    List<Integer> path = new ArrayList<>();
    for (int node = target; node != -1; node = parent[node]) {
      path.add(node);
    }
    java.util.Collections.reverse(path);
    return path;
  }

  public static void main(String[] args) {
    System.out.println(
        "=== Dijkstra: min-heap pops the closest node (final), then relaxes edges ===");
    System.out.println("  weighted: 0->2(1) 2->1(2) 1->3(1) 3->4(3) 0->1(4) 2->3(5)");
    System.out.println();

    Dijkstra graph = new Dijkstra(5);
    graph.addEdge(0, 2, 1);
    graph.addEdge(2, 1, 2);
    graph.addEdge(1, 3, 1);
    graph.addEdge(3, 4, 3);
    graph.addEdge(0, 1, 4);
    graph.addEdge(2, 3, 5);

    int[] parent = new int[5];
    int[] dist = graph.shortestPaths(0, parent);
    System.out.println("  dist from 0 = " + Arrays.toString(dist));
    System.out.println("  node 1 relaxes from 4 (direct) down to 3 (via node 2)");
    System.out.println();

    System.out.println("  reconstructed shortest paths:");
    for (int target = 1; target < 5; target++) {
      System.out.println(
          "    0 -> " + target + " : " + reconstruct(target, parent) + "  cost " + dist[target]);
    }
    System.out.println();

    System.out.println("  edge cases:");
    Dijkstra disconnected = new Dijkstra(3);
    disconnected.addEdge(0, 1, 5);
    int[] p = new int[3];
    int[] d = disconnected.shortestPaths(0, p);
    System.out.println(
        "    unreachable node 2 keeps dist = INF (" + (d[2] == Integer.MAX_VALUE) + ")");
    Dijkstra alone = new Dijkstra(1);
    System.out.println(
        "    single node dist = " + Arrays.toString(alone.shortestPaths(0, new int[1])));
  }
}
