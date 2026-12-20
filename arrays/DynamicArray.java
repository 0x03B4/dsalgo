public class DynamicArray<T>
{
    private static final int DEFAULT_CAPACITY = 100;
    private static final int GROWTH_FACTOR = 2;

    private T[] data;
    private int size;
    private int capacity;

    public DynamicArray()
    {
        this.initialize();
    }

    @SuppressWarnings("unchecked")
    public DynamicArray(T[] initialData)
    {
        if (initialData != null && initialData.length != 0)
        {
            this.size = initialData.length;
            this.capacity = this.size * GROWTH_FACTOR;
            this.data = (T[]) new Object[this.capacity];

            for (int i = 0; i < initialData.length; i++)
            {
                this.data[i] = initialData[i];
            }
        }

        else 
        {
            this.initialize();
        }
    }
    
    @SuppressWarnings("unchecked")
    private void initialize()
    {
        this.size = 0;
        this.capacity = DEFAULT_CAPACITY;
        data = (T[]) new Object[this.capacity];
    }

    public T get(int index)
    {
        if (index < 0 || index >= this.size)
        {
            throw new ArrayIndexOutOfBoundsException("The index must be between 0 and length - 1");
        }

         return this.data[index];
    }

    public void append(T item)
    {
        if (this.size == this.capacity)
        {
            this.resize();
        }

        this.data[this.size] = item;
        this.size++;
    }


    @SuppressWarnings("unchecked")
    private void resize()
    {
        int newCapacity = this.capacity * GROWTH_FACTOR;
        T[] newData = (T[]) new Object[newCapacity];

        for (int i = 0; i < this.size; i++)
        {
            newData[i] = this.data[i];
        }

        this.data = newData;
        this.capacity = newCapacity;
    }

    public int size()
    {
        return this.size;
    }

    public boolean isEmpty()
    {
        return this.size == 0;
    }

    public void insert(int index, T item)
    {
        if (index < 0 || index > this.size)
        {
            throw new ArrayIndexOutOfBoundsException("The index must be between 0 and size");
        }

        if (this.capacity == this.size)
        {
            this.resize();
        }

        for (int i = this.size - 1; i >= index; i--)
        {
            this.data[i + 1] = this.data[i];
        }

        this.data[index] = item;
        this.size++;
    }

    public T replace(int index, T item)
    {
        if (index < 0 || index >= this.size)
        {
            throw new ArrayIndexOutOfBoundsException("The index must be between 0 and length - 1");
        }

        T replaced = this.data[index];

        this.data[index] = item;
        
        return replaced;
    }

    public T remove(int index)
    {
        if (index < 0 || index >= this.size)
        {
            throw new ArrayIndexOutOfBoundsException("The index must be between 0 and size - 1");
        }

        T removed = this.data[index];

        for (int i = index + 1; i < this.size; i++)
        {
            this.data[i - 1] = this.data[i];
        }

        this.size--;
        this.data[this.size] = null;

        if (this.size < this.capacity / 4)
        {
            this.shrink();
        }

        return removed;
    }


    @SuppressWarnings("unchecked")
    private void shrink()
    {
        int newCapacity = Math.max(DEFAULT_CAPACITY, this.size * GROWTH_FACTOR);

        if (this.capacity <= newCapacity)
        {
            return;
        }

        T[] newData = (T[]) new Object[newCapacity];

        for (int i = 0; i < this.size; i++)
        {
            newData[i] = this.data[i];
        }

        this.data = newData;
        this.capacity = newCapacity;
    }

    @Override
    public String toString()
    {
        StringBuilder arrayAsString = new StringBuilder("{");

        for (int i = 0; i < this.size; i++)
        {
            arrayAsString.append(this.data[i]);

            if (i != this.size - 1)
            {
                arrayAsString.append(", ");
            }
        }

        arrayAsString.append("}");

        return arrayAsString.toString();
    }
}
