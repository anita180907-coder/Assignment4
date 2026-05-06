package graph;
import java.util.*;

public class WeightedGraph<V> {
    private List<Vertex<V>> vertices = new ArrayList<>();
    public void addVertex(Vertex<V> v) {
        vertices.add(v);
    }
    public void addEdge(Vertex<V> source, Vertex<V> dest, double weight) {
        source.addAdjacentVertex(dest, weight);
    }
    public List<Vertex<V>> getVertices() {
        return vertices;
    }
}
