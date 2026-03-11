package graph;

import array.DynamicArray;

/**
 * Graph using adjacency list representation.
 * Vertices are 0..n-1. Each vertex has a DynamicArray of neighbor indices.
 */
public class Graph {
    private final DynamicArray[] adj;
    private final int vertexCount;

    /** Create graph with n vertices (0 to n-1). */
    public Graph(int n) {
        vertexCount = n;
        adj = new DynamicArray[n];
        for (int i = 0; i < n; i++) {
            adj[i] = new DynamicArray();
        }
    }

    /** Add an edge from u to v (and v to u if undirected). This implementation is directed. */
    public void addEdge(int u, int v) {
        if (u < 0 || u >= vertexCount || v < 0 || v >= vertexCount) {
            throw new IllegalArgumentException("Invalid vertex index");
        }
        adj[u].add(v);
    }

    /** BFS from source vertex. Returns string of visited vertex order. */
    public String bfs(int source) {
        boolean[] visited = new boolean[vertexCount];
        StringBuilder sb = new StringBuilder();
        // Use our Queue for BFS
        queue.Queue q = new queue.Queue();
        q.enqueue(source);
        visited[source] = true;
        while (!q.isEmpty()) {
            int u = q.dequeue();
            sb.append(u).append(" ");
            for (int i = 0; i < adj[u].size(); i++) {
                int v = adj[u].get(i);
                if (!visited[v]) {
                    visited[v] = true;
                    q.enqueue(v);
                }
            }
        }
        return sb.toString().trim();
    }

    /** DFS from source. Returns string of visited vertex order. */
    public String dfs(int source) {
        boolean[] visited = new boolean[vertexCount];
        StringBuilder sb = new StringBuilder();
        dfsRec(source, visited, sb);
        return sb.toString().trim();
    }

    private void dfsRec(int u, boolean[] visited, StringBuilder sb) {
        visited[u] = true;
        sb.append(u).append(" ");
        for (int i = 0; i < adj[u].size(); i++) {
            int v = adj[u].get(i);
            if (!visited[v]) {
                dfsRec(v, visited, sb);
            }
        }
    }

    public int getVertexCount() {
        return vertexCount;
    }
}
