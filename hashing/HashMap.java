import java.util.Objects;

public class HashMap<K,V>
{
    private static final int DEFAULT_CAPACITY = 16;
    private static final double DEFAULT_LOAD_FACTOR = 0.75;
    private static final Entry<?, ?> REMOVED_ELEMENT = new Entry<>();

    private Object[] data;
    private int size;
    private int capacity;
    private int tombstonesCount;
    private double loadFactor;

    public HashMap()
    {
        this.initialize(DEFAULT_CAPACITY, DEFAULT_LOAD_FACTOR);
    }

    public HashMap(int initialCapacity)
    {
        this.initialize(initialCapacity, DEFAULT_LOAD_FACTOR);
    }

    public HashMap(int initialCapacity, double initialLoadFactor)
    {
        this.initialize(initialCapacity, initialLoadFactor);
    }
    
    private void initialize(int initialCapacity, double initialLoadFactor)
    {
        if (initialCapacity <= 0)
        {
            throw new IllegalArgumentException("The initial capacity cannot be negative or zero.");
        }

        if (initialLoadFactor <= 0 || initialLoadFactor > 1 || Double.isNaN(initialLoadFactor))
        {
            throw new IllegalArgumentException("The load factor cannot be negative or zero or greater than 1.");
        }


        this.size = 0;
        this.capacity = initialCapacity;
        this.tombstonesCount = 0;
        this.loadFactor = initialLoadFactor;

        this.data = new Object[this.capacity];
    }

    public void insert(K key, V value)
    {
        if (key == null)
        {
            throw new IllegalArgumentException("The key cannot be null.");
        }

        int actualDataSize = this.size + this.tombstonesCount;
        double currentLoadFactor = (double) (actualDataSize + 1) / this.capacity;

        if (currentLoadFactor >= this.loadFactor)
        {
            this.resize();
        }

        int firstTombstoneIndex = -1;

        int index = Math.floorMod(key.hashCode(), this.capacity);

        for (int i = 0; i < this.capacity; i++)
        {
            Entry<K, V> currentElement = (Entry<K, V>) this.data[index];
            boolean isTombstone = currentElement == REMOVED_ELEMENT;

            if (currentElement != null && Objects.equals(currentElement.key, key))
            {
                currentElement.value = value;
                return;
            }

            else if (isTombstone && firstTombstoneIndex == -1)
            {
                firstTombstoneIndex = index;
            }

            else if (currentElement == null)
            {
                Entry<K, V> entry = new Entry<>();
                entry.key = key;
                entry.value = value;

                if (firstTombstoneIndex != -1)
                {
                    this.data[firstTombstoneIndex] = entry;
                    this.tombstonesCount--;
                }

                else
                {
                    this.data[index] = entry;
                }

                this.size++;

                return;
            }

            index = (index + 1) % this.capacity;
        }

        if (firstTombstoneIndex != -1)
        {
            Entry<K, V> entry = new Entry<>();
            entry.key = key;
            entry.value = value;

            this.data[firstTombstoneIndex] = entry;

            this.size++;
            this.tombstonesCount--;
        }

        else
        {
            throw new IllegalArgumentException(
                "The hash map has not empty slots." +
                "\nsize: " + this.size +
                "\ntombstones: " + this.tombstonesCount +
                "\ncapacity: " + this.capacity +
                "\nload factor: " + this.loadFactor
            );
        }
    }

    public V update(K key, V value)
    {
        if (key == null)
        {
            throw new IllegalArgumentException("The key cannot be null.");
        }

        int index = Math.floorMod(key.hashCode(), this.capacity);

        for (int i = 0; i < this.capacity; i++)
        {
            if (this.data[index] == null)
            {
                break;
            }

            Entry<K, V> currentElement = (Entry<K, V>) this.data[index];

            if (key.equals(currentElement.key))
            {
                V temp = currentElement.value;
                currentElement.value = value;

                return temp;
            }

            index = (index + 1) % this.capacity;
        }

        throw new IllegalArgumentException("The key=" + key + " does not exist.");
    }

    public V delete(K key)
    {
        if (key == null)
        {
            throw new IllegalArgumentException("The key cannot be null.");
        }

        int index = Math.floorMod(key.hashCode(), this.capacity);

        for (int i = 0; i < this.capacity; i++)
        {
            if (this.data[index] == null)
            {
                break;
            }

            Entry<K, V> currentElement = (Entry<K, V>) this.data[index];

            if (key.equals(currentElement.key))
            {
                V temp = currentElement.value;
                this.data[index] = REMOVED_ELEMENT;
                
                this.size--;
                this.tombstonesCount++;

                return temp;
            }

            index = (index + 1) % this.capacity;
        }

        throw new IllegalArgumentException("The key=" + key + " does not exist.");
    }

    private void resize()
    {
        Object[] dataCopy = this.data;
        int capacityCopy = this.capacity;

        while ((double) (this.size + 1) / this.capacity  >= this.loadFactor)
        {
            if (this.capacity > Integer.MAX_VALUE / 2)
            {
                throw new IllegalStateException("The hash map has reached maximum capacity.");
            }

            this.capacity = this.capacity * 2;
        }

        this.tombstonesCount = 0;
        this.data = new Object[this.capacity];

        for (int i = 0; i < capacityCopy; i++)
        {
            if (dataCopy[i] == null || dataCopy[i] == REMOVED_ELEMENT)
            {
                continue;
            }

            Entry<K, V> currentElement = (Entry<K, V>) dataCopy[i];
            int index = Math.floorMod(currentElement.key.hashCode(), this.capacity);

            while (this.data[index] != null)
            {
                index = (index + 1) % this.capacity;
            }

            this.data[index] = currentElement;
        }
    }

    private static class Entry<K, V>
    {
        public K key = null;
        public V value = null;
    }
}
