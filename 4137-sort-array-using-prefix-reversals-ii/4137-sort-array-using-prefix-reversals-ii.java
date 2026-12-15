class Solution {
    private static class State implements Comparable<State> {
        int[] arr;
        int cost;
        State(int[] arr, int cost) {
            this.arr = arr;
            this.cost = cost;
        }
        @Override
        public int compareTo(State other) {
            return Integer.compare(this.cost, other.cost);
        }
    }
    public int sortArray(int[] nums, int[] pre, int[] cost) {
        int n = nums.length;
        int[] target = new int[n];
        for (int i = 0; i < n; i++) {
            target[i] = i;
        }
        if (Arrays.equals(nums, target)) {
            return 0;
        }

        String targetKey = encode(target);
        Map<String, Integer> dist = new HashMap<>();
        PriorityQueue<State> pq = new PriorityQueue<>();

        String startKey = encode(nums);
        dist.put(startKey, 0);
        pq.offer(new State(nums.clone(), 0));

        while (!pq.isEmpty()) {
            State cur = pq.poll();
            String curKey = encode(cur.arr);

            if (cur.cost > dist.getOrDefault(curKey, Integer.MAX_VALUE)) {
                continue;
            }
            if (curKey.equals(targetKey)) {
                return cur.cost;
            }

            for (int i = 0; i < pre.length; i++) {
                int len = pre[i];
                if (len > n) {
                    continue;
                }
                int[] nextArr = cur.arr.clone();
                reversePrefix(nextArr, len);
                int nextCost = cur.cost + cost[i];
                String nextKey = encode(nextArr);

                if (nextCost < dist.getOrDefault(nextKey, Integer.MAX_VALUE)) {
                    dist.put(nextKey, nextCost);
                    pq.offer(new State(nextArr, nextCost));
                }
            }
        }

        return -1;
    }

    private void reversePrefix(int[] arr, int len) {
        int l = 0;
        int r = len - 1;
        while (l < r) {
            int tmp = arr[l];
            arr[l] = arr[r];
            arr[r] = tmp;
            l++;
            r--;
        }
    }

    private String encode(int[] arr) {
        StringBuilder sb = new StringBuilder(arr.length * 2);
        for (int v : arr) {
            sb.append((char) ('a' + v));
        }
        return sb.toString();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna