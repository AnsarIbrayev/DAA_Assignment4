package util;

public class Metrics {
    private long startTime;
    private long endTime;
    public long dfsVisits;
    public long dfsEdges;
    public long kahnPushes;
    public long kahnPops;
    public long relaxations;

    public void start(){ startTime = System.nanoTime(); }
    public void stop(){ endTime = System.nanoTime(); }
    public long elapsedNanos(){ return endTime - startTime; }
    public double elapsedMillis(){ return (endTime - startTime)/1_000_000.0; }
}
