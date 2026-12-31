class Solution {
    public int findCenter(int[][] edges) {
        int row = edges.length;
        Map<Integer, Integer> map = new HashMap<>(); //stores the outdegree of each node
        for (int i = 0; i < row; ++i) {
            int u = edges[i][0];
            int v = edges[i][1];
            map.put(u, map.getOrDefault(u, 0) + 1);
            map.put(v, map.getOrDefault(v, 0) + 1);
        }

        int max = -1, maxNode = 0;
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if (entry.getValue() > max) {
                maxNode = entry.getKey();    
                max = entry.getValue();
            }
        }

        return maxNode;
    }
}