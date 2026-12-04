import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) group[i] = m++;
        }

        List<List<Integer>> g = new ArrayList<>();
        List<List<Integer>> items = new ArrayList<>();

        for (int i = 0; i < m; i++) g.add(new ArrayList<>());
        for (int i = 0; i < n; i++) items.add(new ArrayList<>());

        int[] gd = new int[m], id = new int[n];

        for (int i = 0; i < n; i++) {
            for (int prev : beforeItems.get(i)) {
                if (group[i] == group[prev]) {
                    items.get(prev).add(i);
                    id[i]++;
                } else {
                    g.get(group[prev]).add(group[i]);
                    gd[group[i]]++;
                }
            }
        }

        List<Integer> sg = topo(g, gd);
        List<Integer> si = topo(items, id);

        if (sg.size() != m || si.size() != n) return new int[0];

        List<List<Integer>> list = new ArrayList<>();
        for (int i = 0; i < m; i++) list.add(new ArrayList<>());

        for (int x : si) list.get(group[x]).add(x);

        int[] ans = new int[n];
        int k = 0;

        for (int x : sg) {
            for (int y : list.get(x)) ans[k++] = y;
        }

        return ans;
    }

    private List<Integer> topo(List<List<Integer>> graph, int[] degree) {
        Queue<Integer> q = new LinkedList<>();
        List<Integer> ans = new ArrayList<>();

        for (int i = 0; i < degree.length; i++) {
            if (degree[i] == 0) q.offer(i);
        }

        while (!q.isEmpty()) {
            int x = q.poll();
            ans.add(x);

            for (int y : graph.get(x)) {
                if (--degree[y] == 0) q.offer(y);
            }
        }

        return ans;
    }
}
