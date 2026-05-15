import java.util.*;

public class Graph {

    // Adjacency list: maps each vertex id to its list of neighbor ids
    private Map<Integer, List<Integer>> adjacencyList;
    // Stores all registered vertices
    private Map<Integer, Vertex> vertices;

    public Graph() {
        adjacencyList = new HashMap<>();
        vertices = new HashMap<>();
    }

    // Register a vertex in the graph
    public void addVertex(Vertex v) {
        vertices.put(v.getId(), v);
        adjacencyList.putIfAbsent(v.getId(), new ArrayList<>());
    }

    // Add a directed edge from one vertex id to another
    public void addEdge(int from, int to) {
        if (!adjacencyList.containsKey(from) || !adjacencyList.containsKey(to)) {
            throw new IllegalArgumentException("Both vertices must exist before adding an edge.");
        }
        adjacencyList.get(from).add(to);
    }

    // Print the full adjacency list representation
    public void printGraph() {
        System.out.println("Graph Adjacency List:");
        for (Map.Entry<Integer, List<Integer>> entry : adjacencyList.entrySet()) {
            System.out.println("  " + entry.getKey() + " -> " + entry.getValue());
        }
    }

    // Breadth-First Search starting from vertex with given id
    // Explores neighbors level by level using a Queue
    public void bfs(int start) {
        if (!adjacencyList.containsKey(start)) return;

        Set<Integer> visited = new HashSet<>();
        Queue<Integer> queue = new LinkedList<>();

        // Enqueue the starting vertex
        queue.add(start);
        visited.add(start);

        System.out.print("BFS from " + start + ": ");

        while (!queue.isEmpty()) {
            int current = queue.poll();
            System.out.print(current + " ");

            // Visit all unvisited neighbors, add them to the queue
            for (int neighbor : adjacencyList.get(current)) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }
        System.out.println();
    }

    // Depth-First Search starting from vertex with given id
    // Dives as deep as possible before backtracking, using a Stack
    public void dfs(int start) {
        if (!adjacencyList.containsKey(start)) return;

        Set<Integer> visited = new HashSet<>();
        Stack<Integer> stack = new Stack<>();

        // Push the starting vertex
        stack.push(start);

        System.out.print("DFS from " + start + ": ");

        while (!stack.isEmpty()) {
            int current = stack.pop();

            // Only process if not visited yet
            if (!visited.contains(current)) {
                visited.add(current);
                System.out.print(current + " ");

                // Push neighbors in reverse order to maintain natural order
                List<Integer> neighbors = adjacencyList.get(current);
                for (int i = neighbors.size() - 1; i >= 0; i--) {
                    int neighbor = neighbors.get(i);
                    if (!visited.contains(neighbor)) {
                        stack.push(neighbor);
                    }
                }
            }
        }
        System.out.println();
    }

    public Map<Integer, List<Integer>> getAdjacencyList() {
        return adjacencyList;
    }

    public int getVertexCount() {
        return vertices.size();
    }
}
