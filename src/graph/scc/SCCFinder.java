package graph.scc;

import util.JsonGraphLoader;
import util.Metrics;
import java.util.*;

/**
 * Tarjan's algorithm implementation for SCC.
 * This is a clear, readable implementation suitable for the assignment.
 */
public class SCCFinder {
    private final JsonGraphLoader.Graph g;
    private final Metrics metrics;

    public SCCFinder(JsonGraphLoader.Graph g, Metrics metrics) {
        this.g = g;
        this.metrics = metrics;
    }

    public List<List<String>> run() {
        metrics.start();
        List<List<String>> comps = new ArrayList<>();
        Map<String,Integer> index = new HashMap<>();
        Map<String,Integer> low = new HashMap<>();
        Deque<String> stack = new ArrayDeque<>();
        Set<String> onStack = new HashSet<>();
        int[] idx = {0};

        for (String v: g.nodes) {
            if (!index.containsKey(v)) dfs(v, index, low, stack, onStack, idx, comps);
        }
        metrics.stop();
        return comps;
    }

    private void dfs(String v, Map<String,Integer> index, Map<String,Integer> low,
                     Deque<String> stack, Set<String> onStack, int[] idx, List<List<String>> comps) {
        index.put(v, idx[0]);
        low.put(v, idx[0]);
        idx[0]++;
        stack.push(v);
        onStack.add(v);
        metrics.dfsVisits++;

        for (JsonGraphLoader.Edge e: g.adj.getOrDefault(v, Collections.emptyList())) {
            metrics.dfsEdges++;
            String w = e.to;
            if (!index.containsKey(w)) {
                dfs(w, index, low, stack, onStack, idx, comps);
                low.put(v, Math.min(low.get(v), low.get(w)));
            } else if (onStack.contains(w)) {
                low.put(v, Math.min(low.get(v), index.get(w)));
            }
        }

        if (low.get(v).equals(index.get(v))) {
            List<String> comp = new ArrayList<>();
            String w;
            do {
                w = stack.pop();
                onStack.remove(w);
                comp.add(w);
            } while (!w.equals(v));
            comps.add(comp);
        }
    }
}
