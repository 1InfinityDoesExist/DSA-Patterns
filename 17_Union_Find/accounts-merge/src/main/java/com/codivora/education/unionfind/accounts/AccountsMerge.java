package com.codivora.education.unionfind.accounts;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class AccountsMerge {

  private final int[] parent;

  private AccountsMerge(int n) {
    parent = new int[n];
    for (int i = 0; i < n; i++) {
      parent[i] = i;
    }
  }

  private int find(int x) {
    while (parent[x] != x) {
      parent[x] = parent[parent[x]];
      x = parent[x];
    }
    return x;
  }

  private void union(int a, int b) {
    parent[find(a)] = find(b);
  }

  static List<List<String>> merge(List<List<String>> accounts) {
    Map<String, Integer> emailId = new HashMap<>();
    Map<String, String> emailOwner = new HashMap<>();
    int next = 0;
    for (List<String> account : accounts) {
      String owner = account.get(0);
      for (int i = 1; i < account.size(); i++) {
        String email = account.get(i);
        if (!emailId.containsKey(email)) {
          emailId.put(email, next++);
          emailOwner.put(email, owner);
        }
      }
    }

    AccountsMerge dsu = new AccountsMerge(next);
    for (List<String> account : accounts) {
      int firstId = emailId.get(account.get(1));
      for (int i = 2; i < account.size(); i++) {
        dsu.union(firstId, emailId.get(account.get(i)));
      }
    }

    Map<Integer, List<String>> grouped = new TreeMap<>();
    for (Map.Entry<String, Integer> entry : emailId.entrySet()) {
      int root = dsu.find(entry.getValue());
      grouped.computeIfAbsent(root, key -> new ArrayList<>()).add(entry.getKey());
    }

    List<List<String>> result = new ArrayList<>();
    for (List<String> emails : grouped.values()) {
      Collections.sort(emails);
      List<String> entry = new ArrayList<>();
      entry.add(emailOwner.get(emails.get(0)));
      entry.addAll(emails);
      result.add(entry);
    }
    result.sort((a, b) -> a.get(1).compareTo(b.get(1)));
    return result;
  }

  public static void main(String[] args) {
    System.out.println("=== Accounts Merge: union emails per account, group by root (LC 721) ===");
    System.out.println();

    List<List<String>> accounts = new ArrayList<>();
    accounts.add(List.of("John", "johnsmith@mail.com", "john00@mail.com"));
    accounts.add(List.of("John", "johnnybravo@mail.com"));
    accounts.add(List.of("John", "johnsmith@mail.com", "john_newyork@mail.com"));
    accounts.add(List.of("Mary", "mary@mail.com"));

    System.out.println("  input accounts:");
    for (List<String> account : accounts) {
      System.out.println("    " + account);
    }
    System.out.println();
    System.out.println("  merged (the two John accounts sharing johnsmith@mail.com fuse):");
    for (List<String> account : merge(accounts)) {
      System.out.println("    " + account);
    }
    System.out.println();

    System.out.println("  edge cases:");
    List<List<String>> disjoint = new ArrayList<>();
    disjoint.add(List.of("Alice", "a@x.com"));
    disjoint.add(List.of("Bob", "b@x.com"));
    System.out.println("    no shared email -> " + merge(disjoint));
    List<List<String>> single = new ArrayList<>();
    single.add(List.of("Solo", "s@x.com"));
    System.out.println("    single account  -> " + merge(single));
  }
}
