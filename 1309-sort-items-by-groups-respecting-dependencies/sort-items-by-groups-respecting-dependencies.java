class Solution {

    private List<Integer> topoSort(
        List<List<Integer>> graph,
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

            for (int next : graph.get(node)) {
                indegree[next]--;

                if (indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        if (result.size() != nodes.size()) {
            return new ArrayList<>();
        }

        return result;
    }

    public int[] sortItems(
        int n, int m, int[] group,
        List<List<Integer>> beforeItems) {

        // Assign unique groups to ungrouped items
        int groupCount = m;

        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = groupCount++;
            }
        }

        List<List<Integer>> groupGraph = new ArrayList<>();
        List<List<Integer>> itemGraph = new ArrayList<>();
        List<List<Integer>> groupItems = new ArrayList<>();

        for (int i = 0; i < groupCount; i++) {
            groupGraph.add(new ArrayList<>());
            groupItems.add(new ArrayList<>());
        }

        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
            groupItems.get(group[i]).add(i);
        }

        int[] groupIndegree = new int[groupCount];
        int[] itemIndegree = new int[n];

        // Build both graphs
        for (int curr = 0; curr < n; curr++) {
            for (int prev : beforeItems.get(curr)) {

                if (group[prev] == group[curr]) {
                    itemGraph.get(prev).add(curr);
                    itemIndegree[curr]++;
                } else {
                    groupGraph.get(group[prev]).add(group[curr]);
                    groupIndegree[group[curr]]++;
                }
            }
        }

        // Topologically sort all groups
        List<Integer> allGroups = new ArrayList<>();

        for (int i = 0; i < groupCount; i++) {
            allGroups.add(i);
        }

        List<Integer> sortedGroups =
            topoSort(groupGraph, groupIndegree, allGroups);

        if (sortedGroups.size() != groupCount) {
            return new int[0];
        }

        List<Integer> answer = new ArrayList<>();

        // Topologically sort items inside each group
        for (int g : sortedGroups) {

            List<Integer> sortedItems =
                topoSort(itemGraph, itemIndegree, groupItems.get(g));

            if (sortedItems.size() != groupItems.get(g).size()) {
                return new int[0];
            }

            answer.addAll(sortedItems);
        }

        return answer.stream()
             .mapToInt(Integer::intValue)
             .toArray();
    }
}
