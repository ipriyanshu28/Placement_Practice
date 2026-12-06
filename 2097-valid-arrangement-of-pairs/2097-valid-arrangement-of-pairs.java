class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> outMinusIn = new HashMap<>();
        for(int[] p : pairs){
            int u = p[0], v = p[1];
            adj.computeIfAbsent(u, k -> new ArrayDeque<>()).addLast(v);
            outMinusIn.put(u, outMinusIn.getOrDefault(u, 0) + 1);
            outMinusIn.put(v, outMinusIn.getOrDefault(v, 0) - 1);
        }
        int start=pairs[0][0];
        for (Map.Entry<Integer, Integer> e : outMinusIn.entrySet()) {
            if (e.getValue() == 1) {
                start = e.getKey();
                break;
            }
        }
        List<int[]> path = new ArrayList<>(pairs.length);
        Deque<Integer> nodeStack = new ArrayDeque<>();
        Deque<Integer> fromStack = new ArrayDeque<>();
        nodeStack.push(start);
        fromStack.push(-1);
        while(!nodeStack.isEmpty()){
            int curr = nodeStack.peek();
            Deque<Integer> nexts = adj.get(curr);
            if(nexts != null && !nexts.isEmpty()){
                int nxt = nexts.removeFirst();
                nodeStack.push(nxt);
                fromStack.push(curr);
            } 
            else{
                nodeStack.pop();
                int prev = fromStack.pop();
                if(prev != -1){
                    path.add(new int[]{prev, curr});
                }
            }
        }
        Collections.reverse(path);
        return path.toArray(new int[0][]);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna