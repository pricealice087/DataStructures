/**
 * @file SelectionSorter.java
 * @author Alice Price adprice3
 * Selection sort class
 */
package edu.ncsu.csc316.dsa.sorter;

import java.util.Comparator;

public class SelectionSorter<E extends Comparable<E>> extends AbstractComparisonSorter<E> {
	
	/** Comparison Method */
    private Comparator<E> comparator;
    
    public SelectionSorter() {
    	this(null);
    	
    }
    
    /**
     * Creates a new object with the specified comparator.
     * @param comparator comparison method to set.
     */
    public SelectionSorter(Comparator<E> comparator) {
        setComparator(comparator);
    }
    
    /**
     * Sets the comparator.
     * @param comparator comparison method to set.
     */
    private void setComparator(Comparator<E> comparator) {
        if(comparator == null) {
            this.comparator = new NaturalOrder();
        } else {
            this.comparator = comparator;
        }
    }

    /**
     * Selection sort algorithm.
     * @param data data to sort.
     */
	@Override
	public void sort(E[] data) {
		for (int i = 0; i < data.length; i++) {
			int min = i;
			for (int j = i + 1; j < data.length; j++) {
				if (comparator.compare(data[j], data[min]) < 0) {
					min = j;
					
				}
				
			}
			if (i != min) {
				E temp = data[i];
				data[i] = data[min];
				data[min] = temp;
			}
		}
		
		
	}
	
}