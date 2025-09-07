package io.github.coderodde.lists;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import org.junit.Before;
import org.junit.Test;

/**
 *
 * @author Rodion "rodde" Efremov
 * @version 1.1.0 (Sep 7, 2025)
 * @since 1.0.0 (Sep 3, 2025)
 */
public abstract class ExtendedDequeListTest {
    
    protected ExtendedDequeList<Integer> list;
    
    public abstract ExtendedDequeList<Integer> getList();
    
    @Before
    public void beforeTest() {
        list = getList();
    }
    
    @Test
    public void addFirst() {
        list.addFirst(1);
        list.addFirst(2);
        list.addFirst(3);
        
        assertEquals(Integer.valueOf(3), list.get(0));
        assertEquals(Integer.valueOf(2), list.get(1));
        assertEquals(Integer.valueOf(1), list.get(2));
        
        list.clear();
    }
    
    @Test
    public void addLast() {
        list.addLast(1);
        list.addLast(2);
        list.addLast(3);
        
        assertEquals(Integer.valueOf(1), list.get(0));
        assertEquals(Integer.valueOf(2), list.get(1));
        assertEquals(Integer.valueOf(3), list.get(2));
        
        list.clear();
    }
    
    @Test
    public void clear() {
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        
        assertEquals(4, list.size());
        
        list.clear();
        
        assertEquals(0, list.size());
        assertTrue(list.isEmpty());
    }
    
    @Test
    public void removeFirst() {
        list.add(1);
        list.add(2);
        list.add(3);
        
        assertEquals(Integer.valueOf(1), list.removeFirst());
        assertEquals(Integer.valueOf(2), list.removeFirst());
        assertEquals(Integer.valueOf(3), list.removeFirst());
    }
    
    @Test
    public void removeLast() {
        list.add(1);
        list.add(2);
        list.add(3);
        
        assertEquals(Integer.valueOf(3), list.removeLast());
        assertEquals(Integer.valueOf(2), list.removeLast());
        assertEquals(Integer.valueOf(1), list.removeLast());
    }
}
