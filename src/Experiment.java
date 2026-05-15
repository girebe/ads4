import java.util.Random;

public class Experiment {

    // Holds timing results
    private long[] bfsTimes;
    private long[] dfsTimes;
    private int[] sizes;

    public Experiment() {
        sizes = new int[]{10, 30, 100};
        bfsTimes = new long[sizes.length];
        dfsTimes = new long[sizes.length];
    }

    // Run both BFS and DFS on a given graph and measure their time
    public void runTraversals(Graph g) {
        int startVertex = 0;

        // Measure BFS time
        long bfsStart = System.nanoTime();
        g.bfs(startVertex);
        long bfsEnd = System.nanoTime();

        // Measure DFS time
        long dfsStart = System.nanoTime();
        g.dfs(startVertex);
        long dfsEnd = System.nanoTime();

        System.out.println("  BFS time: " + (bfsEnd - bfsStart) + " ns");
        System.out.println("  DFS time: " + (dfsEnd - dfsStart) + " ns");
    }

    // Build graphs of different sizes, run both algorithms, store results
    public void runMultipleTests() {
        Random random = new Random(42);

        for (int i = 0; i < sizes.length; i++) {
            int size = sizes[i];
            Graph g = buildGraph(size, random);

            // Measure BFS
            long bfsStart = System.nanoTime();
            g.bfs(0);
            long bfsEnd = System.nanoTime();
            bfsTimes[i] = bfsEnd - bfsStart;

            // Measure DFS
            long dfsStart = System.nanoTime();
            g.dfs(0);
            long dfsEnd = System.nanoTime();
            dfsTimes[i] = dfsEnd - dfsStart;
        }
    }

    // Print a formatted comparison table of results
    public void printResults() {
        System.out.println("\n========== Performance Results ==========");
        System.out.printf("%-15s %-20s %-20s%n", "Graph Size", "BFS Time (ns)", "DFS Time (ns)");
        System.out.println("-".repeat(55));
        for (int i = 0; i < sizes.length; i++) {
            System.out.printf("%-15d %-20d %-20d%n", sizes[i], bfsTimes[i], dfsTimes[i]);
        }
        System.out.println("=========================================");
    }

    // Helper: build a graph with n vertices and random edges
    private Graph buildGraph(int n, Random random) {
        Graph g = new Graph();

        // Add all vertices
        for (int i = 0; i < n; i++) {
            g.addVertex(new Vertex(i));
        }

        // Add random directed edges (roughly 2 edges per vertex)
        int edgeCount = n * 2;
        for (int i = 0; i < edgeCount; i++) {
            int from = random.nextInt(n);
            int to = random.nextInt(n);
            if (from != to) {
                g.addEdge(from, to);
            }
        }

        return g;
    }
}
