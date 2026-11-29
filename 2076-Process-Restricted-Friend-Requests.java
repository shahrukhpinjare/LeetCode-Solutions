
class Solution {
    int[] parent;

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];

        // Initially, everyone belongs to their own group.
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] result = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int u = requests[i][0];
            int v = requests[i][1];

            int pu = find(u);
            int pv = find(v);

            // Already in the same group.
            if (pu == pv) {
                result[i] = true;
                continue;
            }

            boolean canBeFriends = true;

            // Check whether merging these groups violates any restriction.
            for (int[] restriction : restrictions) {
                int x = find(restriction[0]);
                int y = find(restriction[1]);

                if ((x == pu && y == pv) ||
                    (x == pv && y == pu)) {
                    canBeFriends = false;
                    break;
                }
            }

            if (canBeFriends) {
                parent[pu] = pv;
                result[i] = true;
            } else {
                result[i] = false;
            }
        }

        return result;
    }

    // Find with path compression.
    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }
}
