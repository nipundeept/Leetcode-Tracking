class Solution {
    public int findCenter(int[][] edges) {
        int row = edges.length;
        //Map<Integer, Integer> map = new HashMap<>(); //stores the outdegree of each node
        int[] arr = new int[row + 2];
        for (int i = 0; i < row; ++i) {
            int u = edges[i][0];
            int v = edges[i][1];
            arr[u]++; arr[v]++;
        }

        int max = 0, maxNode = 0;
        for (int i = 0; i < row + 2; i++) {
            if (arr[i] > max) {
                max = arr[i];
                maxNode = i;
            }
        }

        return maxNode;
    }
}