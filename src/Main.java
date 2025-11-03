import util.JsonGraphLoader;
import util.Metrics;
import graph.scc.SCCFinder;
import graph.scc.Condensation;
import graph.topo.TopologicalSort;
import graph.dagsp.DagShortestPaths;

import java.util.*;
import java.nio.file.*;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println("=== Assignment 4: Smart City Scheduling ===");
        String dataPath = "data/small1.json";
        if (args.length>0) dataPath = args[0];
        System.out.println("Loading graph from: " + dataPath);
        JsonGraphLoader.Graph g = JsonGraphLoader.loadFromFile(dataPath);

        Metrics m = new Metrics();
        SCCFinder scc = new SCCFinder(g, m);
        List<List<String>> comps = scc.run();
        System.out.println("Found " + comps.size() + " SCC(s):");
        for (List<String> c: comps) System.out.println(c + " (size=" + c.size() + ")");
        // build condensation
        Condensation.CGraph cg = Condensation.build(g, comps);
        System.out.println("Condensation graph has " + cg.components.size() + " component nodes.");
        System.out.println("Adjacency of condensation graph:");
        for (int u: cg.adj.keySet()) System.out.println(u + " -> " + cg.adj.get(u));

        // topological sort on condensation
        List<Integer> order = TopologicalSort.kahn(cg, m);
        System.out.println("Topological order of components: " + order);

        // For DAG shortest paths, we will use original graph if acyclic; otherwise user can run on condensation.
        // Here we compute a simple topological order of original nodes (naive: flatten comp order)
        List<String> topoNodes = new ArrayList<>();
        for (int cid: order) topoNodes.addAll(cg.components.get(cid));

        DagShortestPaths dsp = new DagShortestPaths(g);
        if (!topoNodes.isEmpty()) {
            DagShortestPaths.Result shortest = dsp.shortestFrom(topoNodes.get(0), topoNodes, m);
            System.out.println("Shortest distances from " + topoNodes.get(0) + ":");
            for (String v: shortest.dist.keySet()) System.out.println(v + " -> " + shortest.dist.get(v));
            DagShortestPaths.Result longest = dsp.longestFrom(topoNodes.get(0), topoNodes, m);
            System.out.println("Longest distances from " + topoNodes.get(0) + ":");
            for (String v: longest.dist.keySet()) System.out.println(v + " -> " + longest.dist.get(v));
        }

        System.out.println("Metrics: dfsVisits=" + m.dfsVisits + ", dfsEdges=" + m.dfsEdges
                + ", kahnPushes=" + m.kahnPushes + ", kahnPops=" + m.kahnPops + ", relaxations=" + m.relaxations);
        System.out.println("Done.");
    }
}
