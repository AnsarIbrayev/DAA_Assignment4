package graph.topo;

import graph.scc.Condensation.CGraph;
import util.Metrics;
import java.util.*;

public class TopologicalSort {
    public static List<Integer> kahn(CGraph cg, Metrics metrics) {
        metrics.start();
        Map<Integer,Integer> indeg = new HashMap<>();
        for (Integer u: cg.adj.keySet()) indeg.put(u, 0);
        for (Integer u: cg.adj.keySet()) for (Integer v: cg.adj.get(u)) indeg.put(v, indeg.get(v)+1);

        Deque<Integer> q = new ArrayDeque<>();
        for (Map.Entry<Integer,Integer> e: indeg.entrySet()) if (e.getValue()==0) q.add(e.getKey());
        List<Integer> order = new ArrayList<>();
        while (!q.isEmpty()) {
            metrics.kahnPops++;
            int u = q.removeFirst();
            order.add(u);
            for (int v: cg.adj.get(u)) {
                indeg.put(v, indeg.get(v)-1);
                if (indeg.get(v)==0) { q.addLast(v); metrics.kahnPushes++; }
            }
        }
        metrics.stop();
        return order;
    }
}
