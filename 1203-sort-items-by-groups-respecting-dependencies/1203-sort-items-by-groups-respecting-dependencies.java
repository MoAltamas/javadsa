
import java.util.*;

class Solution {

    public int[] sortItems(int n, int m, int[] group,
                           List<List<Integer>> beforeItems) {

        // Give every ungrouped item its own group
        int totalGroups = m;

        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = totalGroups++;
            }
        }

        // Store items belonging to each group
        List<Integer>[] groupItems = new ArrayList[totalGroups];

        for (int i = 0; i < totalGroups; i++) {
            groupItems[i] = new ArrayList<>();
        }

        for (int i = 0; i < n; i++) {
            groupItems[group[i]].add(i);
        }

        // Item graph and Group graph
        List<Integer>[] itemGraph = new ArrayList[n];
        List<Integer>[] groupGraph = new ArrayList[totalGroups];

        for (int i = 0; i < n; i++) {
            itemGraph[i] = new ArrayList<>();
        }

        for (int i = 0; i < totalGroups; i++) {
            groupGraph[i] = new ArrayList<>();
        }

        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[totalGroups];

        // Build dependency graphs
        for (int i = 0; i < n; i++) {

            for (int j : beforeItems.get(i)) {

                // j must come before i
                if (group[j] == group[i]) {

                    itemGraph[j].add(i);
                    itemIndegree[i]++;

                } else {

                    groupGraph[group[j]].add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        // Sort groups
        List<Integer> groupOrder = topoSort(
                groupGraph, groupIndegree, allGroups(totalGroups)
        );

        if (groupOrder.size() != totalGroups) {
            return new int[0];
        }

        List<Integer> result = new ArrayList<>();

        // Sort items inside each group
        for (int g : groupOrder) {

            List<Integer> items = groupItems[g];

            List<Integer> itemOrder = topoSort(
                    itemGraph, itemIndegree, items
            );

            if (itemOrder.size() != items.size()) {
                return new int[0];
            }

            result.addAll(itemOrder);
        }

        return result.stream().mapToInt(Integer::intValue).toArray();
    }

    private List<Integer> topoSort(
            List<Integer>[] graph,
            int[] indegree,
            List<Integer> nodes) {

        Queue<Integer> queue = new LinkedList<>();

        for (int node : nodes) {
            if (indegree[node] == 0) {
                queue.offer(node);
            }
        }

        List<Integer> result = new ArrayList<>();

        while (!queue.isEmpty()) {

            int node = queue.poll();
            result.add(node);

            for (int next : graph[node]) {

                indegree[next]--;

                if (indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        return result;
    }

    private List<Integer> allGroups(int totalGroups) {

        List<Integer> groups = new ArrayList<>();

        for (int i = 0; i < totalGroups; i++) {
            groups.add(i);
        }

        return groups;
    }
}
