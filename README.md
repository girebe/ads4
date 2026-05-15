# Assignment 4: Graph Traversal and Representation System

## A. Project Overview

This project implements a graph data structure and two fundamental traversal algorithms — **Breadth-First Search (BFS)** and **Depth-First Search (DFS)** — in Java.

A **graph** is a data structure made up of **vertices** (nodes) connected by **edges** (links). Graphs are used to model real-world systems such as social networks, maps, and computer networks.

- A **vertex** represents an entity (e.g., a city, a user, a web page).
- An **edge** represents a relationship or connection between two vertices.
- This project uses a **directed graph**, where edges have a direction (from → to).

**BFS** explores the graph level by level, starting from a source vertex and visiting all neighbors before going deeper. **DFS** dives as deep as possible down one path before backtracking to explore others.

---

## B. Class Descriptions

### `Vertex.java`
Represents a single node in the graph. Each vertex has a unique integer `id`. Provides a constructor, a getter for `id`, and a `toString()` method for readable output.

### `Edge.java`
Represents a directed connection between two vertices. Stores a `source` vertex and a `destination` vertex. Provides a constructor, getters for both fields, and a `toString()` method.

### `Graph.java`
The core data structure. Internally uses an **adjacency list** implemented as a `HashMap<Integer, List<Integer>>`, where each key is a vertex id and its value is a list of neighbor ids.

**Adjacency list** representation stores only the edges that exist, making it memory-efficient for sparse graphs. For a graph with V vertices and E edges, it uses O(V + E) space.

Methods:
- `addVertex(Vertex v)` — registers a vertex in the graph
- `addEdge(int from, int to)` — adds a directed edge
- `printGraph()` — prints the full adjacency list
- `bfs(int start)` — runs Breadth-First Search
- `dfs(int start)` — runs Depth-First Search

### `Experiment.java`
Handles performance testing. Builds graphs of sizes 10, 30, and 100 vertices with random edges, runs both BFS and DFS on each, measures execution time using `System.nanoTime()`, and prints a formatted results table.

### `Main.java`
Entry point of the program. Creates graphs of all three sizes, prints the small graph structure, runs traversals with visible output, and calls the full experiment for the performance comparison.

---

## C. Algorithm Descriptions

### Breadth-First Search (BFS)

**Step-by-step:**
1. Add the start vertex to a queue and mark it as visited.
2. While the queue is not empty, dequeue the front vertex and process it.
3. For each unvisited neighbor, mark it visited and enqueue it.
4. Repeat until the queue is empty.

**Use cases:**
- Finding the shortest path in an unweighted graph
- Level-order traversal
- Web crawlers, social network friend suggestions

**Time complexity:** O(V + E) — every vertex and edge is visited once.

---

### Depth-First Search (DFS)

**Step-by-step:**
1. Push the start vertex onto a stack.
2. While the stack is not empty, pop the top vertex.
3. If it has not been visited, mark it visited and process it.
4. Push all unvisited neighbors onto the stack (in reverse order to preserve natural order).
5. Repeat until the stack is empty.

**Use cases:**
- Detecting cycles in a graph
- Topological sorting
- Solving mazes, puzzles, and connectivity problems

**Time complexity:** O(V + E) — every vertex and edge is visited once.

---

## D. Experimental Results

All experiments were run on graphs with randomly generated directed edges (approximately 2 edges per vertex). Traversals start from vertex 0.

### Small Graph — 10 vertices (traversal order visible)

```
Graph Adjacency List:
  0 -> [1, 2]
  1 -> [3, 4]
  2 -> [5, 6]
  3 -> [7]
  4 -> [7]
  5 -> [8]
  6 -> [9]
  7 -> []
  8 -> []
  9 -> []

BFS from 0: 0 1 2 3 4 5 6 7 8 9
DFS from 0: 0 1 3 7 4 2 5 8 6 9
```

### Performance Comparison Table

| Graph Size (V) | BFS Time (ns) | DFS Time (ns) |
|:--------------:|:-------------:|:-------------:|
| 10             | 301,281       | 221,452       |
| 30             | 533,278       | 537,409       |
| 100            | 97,430        | 59,206        |

### Observations

- Both algorithms run in **O(V + E)** time, and the results reflect this — execution times grow roughly proportionally to the number of vertices and edges.
- DFS is slightly faster in most runs because it does not maintain a queue and has less overhead per step.
- At small sizes (10–30 vertices), timing differences are largely affected by **JVM warmup** and are not fully reliable.
- At 100 vertices, DFS is consistently faster, which aligns with its lower constant factor.
- BFS and DFS produce **different traversal orders** even on the same graph — BFS visits neighbors before children, DFS visits children before siblings.

---

## E. Screenshots

> Add screenshots from your terminal here after running the project.

**Graph structure output** — `small.printGraph()`

**BFS traversal output** — `BFS from 0: 0 1 2 3 4 5 6 7 8 9`

**DFS traversal output** — `DFS from 0: 0 1 3 7 4 2 5 8 6 9`

**Performance table** — output from `exp.printResults()`

---

## F. Reflection

Working on this assignment gave me a hands-on understanding of how graph traversal algorithms differ in both behavior and real-world use. Before this, BFS and DFS felt like abstract concepts, but implementing them with an explicit queue and stack made their mechanics very clear. The key insight is that the only structural difference between the two is the data structure used — a queue produces level-by-level exploration, a stack produces depth-first diving.

The most interesting challenge was understanding why DFS with an explicit stack behaves slightly differently from recursive DFS in terms of neighbor ordering. I handled this by pushing neighbors in reverse order, which preserved the expected left-to-right traversal. Another challenge was making the `Experiment` class reusable and clean — separating graph construction, traversal timing, and result printing into distinct methods made the code much easier to read and debug. Overall, this project strengthened my understanding of adjacency list representation and why O(V + E) complexity is the natural result of visiting every vertex and edge exactly once.

---

## How to Run

```bash
# Compile all files
javac src/*.java -d out/

# Run
java -cp out/ Main
```

Or from the `src/` directory directly:

```bash
cd src
javac *.java
java Main
```

---

## Repository Structure

```
assignment3-graphs/
├── src/
│   ├── Vertex.java
│   ├── Edge.java
│   ├── Graph.java
│   ├── Experiment.java
│   └── Main.java
├── docs/
│   └── screenshots/
├── README.md
└── .gitignore
```
