/**
 * @file AbstractComparisonSorter.java
 * @author Alice Price adprice 3
 * Contains common functionality between the sorters.
 */
package edu.ncsu.csc316.dsa.sorter;

import java.util.Comparator;

public abstract class AbstractComparisonSorter<E extends Comparable<E>> implements Sorter<E> {

    /** Comparison method to use */
	private Comparator<E> comparator;
    
	
	/**
	 * Creates a new sorter.
	 * @param comparator comparison method to use.
	 */
    public AbstractComparisonSorter(Comparator<E> comparator) {
        setComparator(comparator);
    }
    
    public AbstractComparisonSorter() {
        setComparator( null );
    }
    
    /**
     * Sets the comparison method.
     * @param comparator method to use.
     */
    private void setComparator(Comparator<E> comparator) {
        if(comparator == null) {
            this.comparator = new NaturalOrder();
        } else {
            this.comparator = comparator;
        }
    }   
    
    /**
     * Private class to contain the compare method.
     */
    class NaturalOrder implements Comparator<E> {
        public int compare(E first, E second) {
            return ((Comparable<E>) first).compareTo(second);
        }
    }
    
    /**
     * Compares the two objects.
     * @param first first object to compare.
     * @param second other object to compare.
     * @return returns 0 if first=second, -1 if first<second, and 1 if first>second.
     */
    public int compare(E first, E second) {
        return comparator.compare(first,  second);
    }
}