
import java.util.LinkedList;

public class hashmapImplementation{    
    private static final int INITIAL_CAPACITY = 16; // Default size of the hash table
    private LinkedList<Entry<K, V>>[] table;

    @SuppressWarnings("unchecked")
    public HashMap() {
        table = (LinkedList<Entry<K, V>>[]) new LinkedList[INITIAL_CAPACITY];
        for (int i = 0; i < INITIAL_CAPACITY; i++) {
            table[i] = new LinkedList<>();
        }
    }

    static class Entry<K, V> {
        final K key;
        V value;

        Entry(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    private int getIndex(K key) {
        return Math.abs(key.hashCode() % table.length); // Ensure the index is non-negative
    }

    public void put(K key, V value) {
        if (key == null) {
            throw new IllegalArgumentException("Null keys are not supported.");
        }

        int index = getIndex(key);
        LinkedList<Entry<K, V>> bucket = table[index];

        // Check if the key exists and update its value
        for (Entry<K, V> entry : bucket) {
            if (entry.key.equals(key)) {
                entry.value = value;
                return;
            }
        }

        // If key does not exist, add a new entry
        bucket.add(new Entry<>(key, value));
    }

    public V get(K key) {
        if (key == null) {
            throw new IllegalArgumentException("Null keys are not supported.");
        }

        int index = getIndex(key);
        LinkedList<Entry<K, V>> bucket = table[index];

        for (Entry<K, V> entry : bucket) {
            if (entry.key.equals(key)) {
                return entry.value;
            }
        }
        return null; // Return null if the key is not found
    }

    public void remove(K key) {
        if (key == null) {
            throw new IllegalArgumentException("Null keys are not supported.");
        }

        int index = getIndex(key);
        LinkedList<Entry<K, V>> bucket = table[index];

        // Search and remove the key-value pair
        bucket.remonveIf(entry -> entry.key.equals(key));
    }

    public boolean containsKey(K key) {
        if (key == null) {
            throw new IllegalArgumentException("Null keys are not supported.");
        }

        int index = getIndex(key);
        LinkedList<Entry<K, V>> bucket = table[index];

        for (Entry<K, V> entry : bucket) {
            if (entry.key.equals(key)) {
                return true;
            }
        }
        return false;
    }

    public void display() {
        for (int i = 0; i < table.length; i++) {
            if (!table[i].isEmpty()) {
                System.out.print("Bucket " + i + ": ");
                for (Entry<K, V> entry : table[i]) {
                    System.out.print("[" + entry.key + " : " + entry.value + "] ");
                }
                System.out.println();
            }
        }
    }

    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();

        try {
            map.put("One", 1);
            map.put("Two", 2);
            map.put("Three", 3);

            System.out.println("Value for 'One': " + map.get("One"));
            System.out.println("Contains 'Two': " + map.containsKey("Two"));

            map.display();

            map.remove("Two");
            System.out.println("Contains 'Two' after removal: " + map.containsKey("Two"));

            map.display();

        } catch (IllegalArgumentException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }


}