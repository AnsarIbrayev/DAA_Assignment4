package util;

import java.nio.file.*;
import java.util.*;
import org.json.*;

public class JsonGraphLoader {
    public static class Graph {
        public Set<String> nodes = new LinkedHashSet<>();
        public Map<String, List<Edge>> adj = new LinkedHashMap<>();
    }
    public static class Edge { public final String to; public final double weight; public Edge(String t,double w){to=t;weight=w;} }

    public static Graph loadFromFile(String path) throws Exception {
        String txt = new String(Files.readAllBytes(Paths.get(path)));
        JSONObject obj = new JSONObject(txt);
        Graph g = new Graph();
        JSONArray nodes = obj.optJSONArray("nodes");
        if (nodes!=null) {
            for (int i=0;i<nodes.length();i++) g.nodes.add(nodes.getString(i));
        }
        JSONArray edges = obj.optJSONArray("edges");
        if (edges!=null) {
            for (int i=0;i<edges.length();i++) {
                JSONObject e = edges.getJSONObject(i);
                String f = e.getString("from");
                String t = e.getString("to");
                double w = e.has("weight")? e.getDouble("weight") : 1.0;
                g.nodes.add(f); g.nodes.add(t);
                g.adj.computeIfAbsent(f,k->new ArrayList<>()).add(new Edge(t,w));
                g.adj.computeIfAbsent(t,k->new ArrayList<>());
            }
        }
        return g;
    }
}
