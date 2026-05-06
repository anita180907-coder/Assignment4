package graph;
import java.util.*;

public class BreadthFirstSearch<V> extends Search<V> {
    @Override
    public void search(Vertex<V> start) {
        Queue<Vertex<V>> queue = new LinkedList<>();
        Set<Vertex<V>> visited = new HashSet<>();
        queue.add(start);
        visited.add(start);
        distances.put(start, 0.0);
        while (!queue.isEmpty()) {
            Vertex<V> current = queue.poll();
            for (Vertex<V> neighbor : current.getAdjacentVertices().keySet()) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                    distances.put(neighbor, distances.get(current) + 1);
                    previous.put(neighbor, current);
                }
            }
        }
    }
}
