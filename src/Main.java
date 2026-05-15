public class Main {

    public static void main(String[] args) {

        // ── Small graph (10 vertices) ──────────────────────────────────────
        System.out.println("===== Small Graph (10 vertices) =====");
        Graph small = new Graph();
        for (int i = 0; i < 10; i++) {
            small.addVertex(new Vertex(i));
        }

        // Add edges
        int[][] edges = {
            {0,1},{0,2},{1,3},{1,4},{2,5},{2,6},
            {3,7},{4,7},{5,8},{6,9}
        };
        for (int[] e : edges) {
            small.addEdge(e[0], e[1]);
        }

        small.printGraph();
        System.out.println();

        // Run traversals on small graph and show order
        Experiment smallExp = new Experiment();
        smallExp.runTraversals(small);

        // ── Medium graph (30 vertices) ─────────────────────────────────────
        System.out.println("\n===== Medium Graph (30 vertices) =====");
        Graph medium = new Graph();
        for (int i = 0; i < 30; i++) medium.addVertex(new Vertex(i));
        java.util.Random rand = new java.util.Random(42);
        for (int i = 0; i < 60; i++) {
            int f = rand.nextInt(30), t = rand.nextInt(30);
            if (f != t) medium.addEdge(f, t);
        }
        new Experiment().runTraversals(medium);

        // ── Large graph (100 vertices) ─────────────────────────────────────
        System.out.println("\n===== Large Graph (100 vertices) =====");
        Graph large = new Graph();
        for (int i = 0; i < 100; i++) large.addVertex(new Vertex(i));
        java.util.Random rand2 = new java.util.Random(99);
        for (int i = 0; i < 200; i++) {
            int f = rand2.nextInt(100), t = rand2.nextInt(100);
            if (f != t) large.addEdge(f, t);
        }
        new Experiment().runTraversals(large);

        // ── Full experiment with comparison table ──────────────────────────
        System.out.println("\n===== Full Experiment (suppressing traversal output) =====");
        Experiment exp = new Experiment();
        exp.runMultipleTests();
        exp.printResults();
    }
}
