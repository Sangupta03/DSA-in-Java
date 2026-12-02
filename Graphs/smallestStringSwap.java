package Graphs;

import java.util.*;
class smallestStringSwap {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        DisjointSet ds = new DisjointSet(n);

        //Union all connected index pairs
        for (List<Integer> pair : pairs) {
            ds.unionByRank(pair.get(0), pair.get(1));
        }

        // Group indices and characters by ultimate parent(connected component)
        Map<Integer, List<Integer>> componentIndices = new HashMap<>();
        Map<Integer, List<Character>> componentChars = new HashMap<>();

        for (int i = 0; i < n; i++) {
            int root = ds.findParent(i);
            componentIndices.computeIfAbsent(root, k -> new ArrayList<>()).add(i);
            componentChars.computeIfAbsent(root, k -> new ArrayList<>()).add(s.charAt(i));
        }

        // Sort characters within each component and place them back at sorted indices
        char[] res = new char[n];
        for (int root : componentIndices.keySet()) {
            List<Integer> indices = componentIndices.get(root);
            List<Character> chars = componentChars.get(root);

            Collections.sort(chars); 

            for (int i = 0; i < indices.size(); i++) {
                res[indices.get(i)] = chars.get(i);
            }
        }

        return new String(res);
    }
}

class DisjointSet {
    ArrayList<Integer> parents = new ArrayList<>();
    ArrayList<Integer> rank = new ArrayList<>();

    DisjointSet(int n) {
        for (int i = 0; i < n; i++) {
            parents.add(i);
            rank.add(0);
        }
    }

    int findParent(int node) {
        if (node == parents.get(node)) return node;
        int ulp = findParent(parents.get(node));
        parents.set(node, ulp);
        return parents.get(node);
    }

    void unionByRank(int u, int v) {
        int ulp_u = findParent(u);
        int ulp_v = findParent(v);

        if (ulp_u == ulp_v) return;

        if (rank.get(ulp_u) < rank.get(ulp_v)) {
            parents.set(ulp_u, ulp_v);
        } else if (rank.get(ulp_v) < rank.get(ulp_u)) {
            parents.set(ulp_v, ulp_u);
        } else {
            parents.set(ulp_v, ulp_u);
            rank.set(ulp_u, rank.get(ulp_u) + 1);
        }
    }
}