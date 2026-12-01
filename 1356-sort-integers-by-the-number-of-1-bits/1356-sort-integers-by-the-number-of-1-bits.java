class Solution {
    public int[] sortByBits(int[] arr) {
        List<Integer> list = new ArrayList<>();

        for (int num : arr) {
            list.add(num);
        }

        Collections.sort(list, (a, b) -> {
            if (Integer.bitCount(a) == Integer.bitCount(b)) {
                return Integer.compare(a, b);
            }

            return Integer.compare(
                Integer.bitCount(a),
                Integer.bitCount(b)
            );
        });

        int[] result = new int[arr.length];

        for (int i = 0; i < arr.length; i++) {
            result[i] = list.get(i);
        }

        return result;
    }
}