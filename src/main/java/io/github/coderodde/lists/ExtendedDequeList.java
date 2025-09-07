package io.github.coderodde.lists;

import java.util.Collection;
import java.util.Comparator;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Spliterator;
import java.util.function.UnaryOperator;

/**
 *
 * @author Rodion "rodde" Efremov
 * @version 1.0.0 (Sep 3, 2025)
 * @since 1.0.0 (Sep 3, 2025)
 * @param <E> the element type.
 */
public class ExtendedDequeList<E> implements List<E>, Deque<E> {

    @Override
    public int size() {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    @Override
    public boolean isEmpty() {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    @Override
    public boolean contains(Object o) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public Iterator<E> iterator() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public Object[] toArray() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public <T> T[] toArray(T[] a) {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    @Override
    public boolean add(E e) {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    @Override
    public boolean remove(Object o) {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    @Override
    public boolean containsAll(Collection<?> c) {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    @Override
    public boolean addAll(Collection<? extends E> c) {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    @Override
    public boolean addAll(int index, Collection<? extends E> c) {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    @Override
    public boolean removeAll(Collection<?> c) {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    @Override
    public boolean retainAll(Collection<?> c) {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    @Override
    public void replaceAll(UnaryOperator<E> operator) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void sort(Comparator<? super E> c) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public void clear() {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    @Override
    public E get(int index) {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    @Override
    public E set(int index, E element) {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    @Override
    public void add(int index, E element) {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    @Override
    public E remove(int index) {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    @Override
    public int indexOf(Object o) {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    @Override
    public int lastIndexOf(Object o) {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    @Override
    public ListIterator<E> listIterator() {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    @Override
    public ListIterator<E> listIterator(int index) {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    @Override
    public List<E> subList(int fromIndex, int toIndex) {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    @Override
    public Spliterator<E> spliterator() {
        throw new UnsupportedOperationException("Not supported yet.");    
    }

    @Override
    public void addFirst(E e) {
        throw new UnsupportedOperationException("Not supported yet.");    
    }

    @Override
    public void addLast(E e) {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    @Override
    public E getFirst() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public E getLast() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public E removeFirst() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    @Override
    public E removeLast() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public boolean offerFirst(E e) {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    @Override
    public boolean offerLast(E e) {
        throw new UnsupportedOperationException("Not supported yet."); 
    }
    
    @Override
    public E pollFirst() {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    @Override
    public E pollLast() {
        throw new UnsupportedOperationException("Not supported yet."); 
    }
    
    @Override
    public E peekFirst() {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    @Override
    public E peekLast() {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    @Override
    public boolean removeFirstOccurrence(Object o) {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    @Override
    public boolean removeLastOccurrence(Object o) {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    @Override
    public boolean offer(E e) {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    @Override
    public E remove() {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    @Override
    public E poll() {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    @Override
    public E element() {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    @Override
    public E peek() {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    @Override
    public void push(E e) {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    @Override
    public E pop() {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    @Override
    public Iterator<E> descendingIterator() {
        throw new UnsupportedOperationException("Not supported yet."); 
    }
}
