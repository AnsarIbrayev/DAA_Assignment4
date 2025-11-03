package graph.scc;

import util.JsonGraphLoader;
import java.util.*;

public class Condensation {
    public static class CGraph {
        public List<List<String>> components;
        public Map<Integer, Set<Integer>> adj = new LinkedHashMap<>();
    }

    public static CGraph build(JsonGraphLoader.Graph g, List<List<String>> comps) {
        CGraph cg = new CGraph();
        cg.components = comps;
        Map<String,Integer> nodeToComp = new HashMap<>();
        for (int i=0;i<comps.size();i++) {
            for (String v: comps.get(i)) nodeToComp.put(v,i);
        }
        for (int i=0;i<comps.size();i++) cg.adj.put(i, new LinkedHashSet<>());
        for (int i=0;i<comps.size();i++) {
            for (String v: comps.get(i)) {
                for (JsonGraphLoader.Edge e: g.adj.getOrDefault(v, Collections.emptyList())) {
                    int j = nodeToComp.get(e.to);
                    if (i!=j) cg.adj.get(i).add(j);
                }
            }
        }
        return cg;
    }
}
