import java.util.LinkedList;

public class Cache<T> {
    private final int n;
    private final LinkedList<T> elements;

    public Cache(int n) {
        this.n = n;
        this.elements = new LinkedList<>();
    }

    public void add(T item) {
        if (elements.size() >= n) {
            elements.removeFirst();
        }
        elements.addLast(item);
    }

    public boolean remove(T item) {
        return elements.remove(item);
    }

    public boolean exists(T item) {
        return elements.contains(item);
    }

    public T getFirst() {
        if (elements.isEmpty()) {
            return null;
        }
        return elements.getFirst();
    }

    public T getLast() {
        if (elements.isEmpty()) {
            return null;
        }
        return elements.getLast();
    }

    public T getItemByIndex(int i) {
        if (i < 0 || i >= elements.size()) {
            return null;
        }
        return elements.get(i);
    }

    
}