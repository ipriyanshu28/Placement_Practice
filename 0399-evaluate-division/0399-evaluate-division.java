class Solution {
    public double[] calcEquation(List<List<String>> equations, double[] values, List<List<String>> queries) {
        Map<String, Map<String, Double>> graph = new HashMap<>();
        for (int i = 0; i < equations.size(); i++) {
            String a = equations.get(i).get(0);
            String b = equations.get(i).get(1);
            double val = values[i];
            graph.computeIfAbsent(a, k -> new HashMap<>()).put(b, val);
            graph.computeIfAbsent(b, k -> new HashMap<>()).put(a, 1.0 / val);
        }

        double[] ans = new double[queries.size()];
        for (int i = 0; i < queries.size(); i++) {
            String src = queries.get(i).get(0);
            String dst = queries.get(i).get(1);
            if (!graph.containsKey(src) || !graph.containsKey(dst)) {
                ans[i] = -1.0;
            } else if (src.equals(dst)) {
                ans[i] = 1.0;
            } else {
                ans[i] = dfs(graph, src, dst, 1.0, new HashSet<>());
            }
        }
        return ans;
    }

    private double dfs(Map<String, Map<String, Double>> graph, String cur, String target, double prod, Set<String> visited) {
        if (cur.equals(target)) {
            return prod;
        }
        visited.add(cur);
        for (Map.Entry<String, Double> edge : graph.get(cur).entrySet()) {
            String next = edge.getKey();
            if (!visited.contains(next)) {
                double res = dfs(graph, next, target, prod * edge.getValue(), visited);
                if (res != -1.0) {
                    return res;
                }
            }
        }
        return -1.0;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna