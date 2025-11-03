package graph.dagsp;

import util.JsonGraphLoader;
import util.Metrics;
import java.util.*;

public class DagShortestPaths {
    private final JsonGraphLoader.Graph g;
    public DagShortestPaths(JsonGraphLoader.Graph g) { this.g = g; }

    public static class Result {
        public Map<String, Double> dist = new LinkedHashMap<>();
        public Map<String, String> parent = new LinkedHashMap<>();
    }

    // Compute shortest paths using provided topological order of nodes
    public Result shortestFrom(String s, List<String> topoOrder, Metrics metrics) {
        metrics.start();
        Result res = new Result();
        for (String v: g.nodes) res.dist.put(v, Double.POSITIVE_INFINITY);
        res.dist.put(s, 0.0);
        for (String u: topoOrder) {
            double du = res.dist.getOrDefault(u, Double.POSITIVE_INFINITY);
            if (Double.isInfinite(du)) continue;
            for (JsonGraphLoader.Edge e: g.adj.getOrDefault(u, Collections.emptyList())) {
                metrics.relaxations++;
                if (res.dist.get(e.to) > du + e.weight) {
                    res.dist.put(e.to, du + e.weight);
                    res.parent.put(e.to, u);
                }
            }
        }
        metrics.stop();
        return res;
    }

    public Result longestFrom(String s, List<String> topoOrder, Metrics metrics) {
        metrics.start();
        Result res = new Result();
        for (String v: g.nodes) res.dist.put(v, Double.NEGATIVE_INFINITY);
        res.dist.put(s, 0.0);
        for (String u: topoOrder) {
            double du = res.dist.getOrDefault(u, Double.NEGATIVE_INFINITY);
            if (Double.isInfinite(du)) continue;
            for (JsonGraphLoader.Edge e: g.adj.getOrDefault(u, Collections.emptyList())) {
                metrics.relaxations++;
                if (res.dist.get(e.to) < du + e.weight) {
                    res.dist.put(e.to, du + e.weight);
                    res.parent.put(e.to, u);
                }
            }
        }
        metrics.stop();
        return res;
    }

    public List<String> reconstructPath(Result res, String target) {
        if (!res.parent.containsKey(target) && !res.dist.getOrDefault(target, Double.POSITIVE_INFINITY).equals(0.0)) return Collections.emptyList();
        LinkedList<String> path = new LinkedList<>();
        String cur = target;
        path.addFirst(cur);
        while (res.parent.containsKey(cur)) {
            cur = res.parent.get(cur);
            path.addFirst(cur);
        }
        return path;
    }
}
