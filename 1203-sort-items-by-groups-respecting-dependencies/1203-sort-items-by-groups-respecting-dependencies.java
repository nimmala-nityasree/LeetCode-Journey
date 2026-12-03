
class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {

        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        List<List<Integer>> groupGraph = new ArrayList<>();
        List<List<Integer>> itemGraph = new ArrayList<>();
        List<List<Integer>> groupItems = new ArrayList<>();

        int[] groupIndegree = new int[m];
        int[] itemIndegree = new int[n];

        for (int i = 0; i < m; i++) {
            groupGraph.add(new ArrayList<>());
            groupItems.add(new ArrayList<>());
        }

        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
            groupItems.get(group[i]).add(i);
        }

        for (int i = 0; i < n; i++) {
            for (int prev : beforeItems.get(i)) {

                if (group[prev] == group[i]) {
                    itemGraph.get(prev).add(i);
                    itemIndegree[i]++;
                } else {
                    groupGraph.get(group[prev]).add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        List<Integer> sortedGroups = topoSort(groupGraph, groupIndegree);

        if (sortedGroups.size() != m) {
            return new int[0];
        }

        int[] ans = new int[n];
        int index = 0;

        for (int g : sortedGroups) {

            List<Integer> items = groupItems.get(g);

            List<Integer> sortedItems = topoItems(
                items, itemGraph, itemIndegree
            );

            if (sortedItems.size() != items.size()) {
                return new int[0];
            }

            for (int item : sortedItems) {
                ans[index++] = item;
            }
        }

        return ans;
    }

    private List<Integer> topoSort(
        List<List<Integer>> graph, int[] indegree) {

        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < indegree.length; i++) {
            if (indegree[i] == 0) {
                q.offer(i);
            }
        }

        List<Integer> result = new ArrayList<>();

        while (!q.isEmpty()) {
            int u = q.poll();
            result.add(u);

            for (int v : graph.get(u)) {
                indegree[v]--;

                if (indegree[v] == 0) {
                    q.offer(v);
                }
            }
        }

        return result;
    }

    private List<Integer> topoItems(
        List<Integer> items,
        List<List<Integer>> graph,
        int[] indegree) {

        Queue<Integer> q = new LinkedList<>();

        for (int item : items) {
            if (indegree[item] == 0) {
                q.offer(item);
            }
        }

        List<Integer> result = new ArrayList<>();

        while (!q.isEmpty()) {
            int u = q.poll();
            result.add(u);

            for (int v : graph.get(u)) {
                indegree[v]--;

                if (indegree[v] == 0) {
                    q.offer(v);
                }
            }
        }

        return result;
    }
}
