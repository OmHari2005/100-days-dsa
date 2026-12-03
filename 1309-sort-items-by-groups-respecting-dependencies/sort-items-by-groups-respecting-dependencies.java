import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {

        int groupId = m;

        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = groupId++;
            }
        }

        int totalGroups = groupId;

        List<List<Integer>> groupGraph = new ArrayList<>();
        List<List<Integer>> itemGraph = new ArrayList<>();

        for (int i = 0; i < totalGroups; i++) {
            groupGraph.add(new ArrayList<>());
        }

        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        int[] groupInDegree = new int[totalGroups];
        int[] itemInDegree = new int[n];

        for (int i = 0; i < n; i++) {
            for (int before : beforeItems.get(i)) {

                itemGraph.get(before).add(i);
                itemInDegree[i]++;

                if (group[before] != group[i]) {
                    groupGraph.get(group[before]).add(group[i]);
                    groupInDegree[group[i]]++;
                }
            }
        }

        List<Integer> sortedGroups = topoSort(totalGroups, groupGraph, groupInDegree);
        List<Integer> sortedItems = topoSort(n, itemGraph, itemInDegree);

        if (sortedGroups.isEmpty() || sortedItems.isEmpty()) {
            return new int[0];
        }

        List<List<Integer>> groupItems = new ArrayList<>();

        for (int i = 0; i < totalGroups; i++) {
            groupItems.add(new ArrayList<>());
        }

        for (int item : sortedItems) {
            groupItems.get(group[item]).add(item);
        }

        int[] ans = new int[n];
        int index = 0;

        for (int g : sortedGroups) {
            for (int item : groupItems.get(g)) {
                ans[index++] = item;
            }
        }

        return ans;
    }

    private List<Integer> topoSort(int total, List<List<Integer>> graph, int[] inDegree) {

        Queue<Integer> queue = new LinkedList<>();

        for (int i = 0; i < total; i++) {
            if (inDegree[i] == 0) {
                queue.offer(i);
            }
        }

        List<Integer> order = new ArrayList<>();

        while (!queue.isEmpty()) {
            int node = queue.poll();
            order.add(node);

            for (int next : graph.get(node)) {
                inDegree[next]--;

                if (inDegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        if (order.size() != total) {
            return new ArrayList<>();
        }

        return order;
    }
}