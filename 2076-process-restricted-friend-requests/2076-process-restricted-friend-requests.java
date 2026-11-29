
class Solution {
    int[] parent;
    int[] size;

    public boolean[] friendRequests(int n, int[][] restrictions,
                                    int[][] requests) {

        parent = new int[n];
        size = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        boolean[] ans = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {

            int u = requests[i][0];
            int v = requests[i][1];

            int rootU = find(u);
            int rootV = find(v);

            // Already in the same group
            if (rootU == rootV) {
                ans[i] = true;
                continue;
            }

            // Union by size
            if (size[rootU] < size[rootV]) {
                int temp = rootU;
                rootU = rootV;
                rootV = temp;
            }

            // Temporarily merge
            parent[rootV] = rootU;
            size[rootU] += size[rootV];

            boolean valid = true;

            // Check all restrictions
            for (int[] r : restrictions) {
                if (find(r[0]) == find(r[1])) {
                    valid = false;
                    break;
                }
            }

            if (valid) {
                ans[i] = true;
            } else {
                // Rollback the merge
                parent[rootV] = rootV;
                size[rootU] -= size[rootV];
                ans[i] = false;
            }
        }

        return ans;
    }

    private int find(int x) {
        while (parent[x] != x) {
            x = parent[x];
        }
        return x;
    }
}
