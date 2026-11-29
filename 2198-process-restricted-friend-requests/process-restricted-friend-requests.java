class Solution {
    private int[] parent;

    private int find(int i) {
        while (parent[i] != i) i = parent[i] = parent[parent[i]];
        return i;
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = IntStream.range(0, n).toArray();

        boolean[] result = new boolean[requests.length];
        for (int j = 0; j < requests.length; j++) {
            int u = find(requests[j][0]), v = find(requests[j][1]);
            boolean ok = Arrays.stream(restrictions).noneMatch(restriction -> {  // no restriction has one person in each group
                int x = find(restriction[0]), y = find(restriction[1]);
                return (x == u && y == v) || (x == v && y == u);
            });
            if (ok) parent[v] = u;  // the two groups join
            result[j] = ok;
        }
        return result;
    }
}