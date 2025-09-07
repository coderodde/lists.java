package io.github.coderodde.lists;

/**
 *
 * @author Rodion "rodde" Efremov
 * @version 1.1.0 (Sep 7, 2025)
 * @since 1.0.0 (Sep 3, 2025)
 */
public class ArrayDequeListTest extends ExtendedDequeListTest {
    
    @Override
    public ArrayDequeList<Integer> getList() {
        return new ArrayDequeList<>(); 
    }
}
