package graph;
import java.util.*;

public abstract class Search<V> {
    protected Map<Vertex<V>, Double> distances = new HashMap<>();
    protected Map<Vertex<V>, Vertex<V>> previous = new HashMap<>();
    public abstract void search(Vertex<V> start);
    public List<Vertex<V>> getPath(Vertex<V> target) {
        List<Vertex<V>> path = new ArrayList<>();
        for (Vertex<V> at = target; at != null; at = previous.get(at)) {
            path.add(at);
        }
        Collections.reverse(path);
        return path;
    }
}
