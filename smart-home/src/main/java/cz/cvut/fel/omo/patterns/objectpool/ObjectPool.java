package cz.cvut.fel.omo.patterns.objectpool;
import java.util.Stack;

public class ObjectPool<T> {
    private final Stack<T> availableObjects = new Stack<>();
    private final Class<T> clazz;

    public ObjectPool(Class<T> clazz, int initialSize) {
        this.clazz = clazz;
        try {
            for (int i = 0; i < initialSize; i++) {
                availableObjects.push(clazz.getDeclaredConstructor().newInstance());
            }
        } catch (Exception e) {
            throw new RuntimeException("Chyba při inicializaci poolu: " + e.getMessage(), e);
        }
    }

    public void addToObjectPool(T object) {
        availableObjects.push(object);
    }

    public T borrowObject() {
        return availableObjects.pop();
    }

    public void returnObject(T object) {
        availableObjects.push(object);
    }

    public int size() {
        return availableObjects.size();
    }

    public boolean isEmpty() {
        return availableObjects.isEmpty();
    }
}
