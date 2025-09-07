
package io.github.coderodde.lists;

import java.util.NoSuchElementException;

/**
 *
 * @param <E> the element type.
 * 
 * @author Rodion "rodde" Efremov
 * @version 1.0.0 (Sep 3, 2025)
 * @since 1.0.0 (Sep 3, 2025)
 */
public class ArrayDequeList<E> extends ExtendedDequeList<E> {
    
    private static final int DEFAULT_CAPACITY = 8;
    private static final int MINIMUM_CAPACITY = 8;
    
    private E[] data;
    private int size;
    private int headIndex;
    long modCount;
    
    public ArrayDequeList(int capacity) {
        data = (E[]) new Object[Math.max(capacity, MINIMUM_CAPACITY)];
    }
    
    public ArrayDequeList() {
        this(DEFAULT_CAPACITY);
    }
    
    /**
     *
     * @param element
     * @return
     */
    @Override
    public boolean add(E element) {
        ensureCapacity(size + 1);
        int index = (headIndex + size) % data.length;
        data[index] = element;
        incrementSize();
        return true;
    }
    
    /**
     *
     * @param element
     */
    @Override
    public void addFirst(E element) {
        ensureCapacity(size + 1);
        incrementSize();
        
        if (headIndex == 0) {
            headIndex = data.length - 1;
        } else {
            headIndex--;
        }
        
        data[headIndex] = element;
    } 
    
    @Override
    public void addLast(E element) {
        add(element);
        // No incrementSize() here as it is called in add(element).
    }
    
    @Override
    public void clear() {
        size = 0;
        data = (E[]) new Object[DEFAULT_CAPACITY];
        modCount++;
    }
    
    @Override
    public E get(int index) {
        checkAccessIndex(index);
        return data[(headIndex + index) % data.length];
    }
    
    @Override
    public boolean isEmpty() {
        return size == 0;
    }
    
    /**
     *
     * @return
     */
    @Override
    public E removeFirst() {
        checkNotEmpty();
        E value = data[headIndex];
        headIndex = (headIndex + 1) % data.length;
        decrementSize();
        return value;
    }
    
    public E removeLast() {
        checkNotEmpty();
        E value = data[(headIndex + size - 1) % data.length];
        decrementSize();
        return value;
    }
    
    public int size() {
        return size;
    }
    
    private void checkNotEmpty() {
        if (size == 0) {
            throw new NoSuchElementException("size == 0");
        }
    }
    
    private void checkAccessIndex(int index) {
        if (index < 0) {
            throw new IndexOutOfBoundsException(
                    String.format("index(%d) < 0", index));
        }
        
        if (index >= size) {
            throw new IndexOutOfBoundsException(
                    String.format("index(%d) >= size(%d)", index, size));
        }
    }
    
    private void ensureCapacity(int requestedCapacity) {
        if (requestedCapacity > data.length) {
            int nextCapacity = 2 * data.length;
            
            while (nextCapacity < requestedCapacity) {
                nextCapacity *= 2;
            }
            
            E[] newStorageData = (E[]) new Object[nextCapacity];
            
            int logicalPrefixLength = data.length - headIndex;
            int logicalSuffixLength = headIndex;
            
            System.arraycopy(data, 
                             headIndex, 
                             newStorageData, 
                             0, 
                             logicalPrefixLength);
            
            System.arraycopy(data,
                             0,
                             newStorageData, 
                             logicalPrefixLength, 
                             logicalSuffixLength);
            
            data = newStorageData;
            headIndex = 0;
        }
    }
    
    private void incrementSize() {
        size++;
        modCount++;
    }
    
    private void decrementSize() {
        size--;
        modCount++;
    }
}
