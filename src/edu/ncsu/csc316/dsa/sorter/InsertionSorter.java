package edu.ncsu.csc316.dsa.sorter;

import java.util.Comparator;

public class InsertionSorter<E extends Comparable<E>> extends AbstractComparisonSorter<E> {
	/** The comparator used for sorting */
	Comparator<E> comparator;
	public InsertionSorter() {
		this(null);
	}
	
	/*
	 * Allows the client to create an object with comparator as the comparison method.
	 * @param comparator the comparator to use in sorting.
	 */
	public InsertionSorter(Comparator<E> comparator) {
		setComparator(comparator);
	}
	
	/**
	 * Sets the comparator to sort with.
	 * @param comparator method to set
	 */
	public void setComparator(Comparator<E> comparator) {
        if(comparator == null) {
            this.comparator = new NaturalOrder();
        } else {
            this.comparator = comparator;
        }
    }

	/**
	 * Sorts the given array in ascending order by iteravely inserting each element into the correct position.
	 * @param data the data to sort.
	 */
	@Override
	public void sort(E[] data) {
		for (int i = 0; i < data.length; i++) {
			E temp = data[i];
			int j = i - 1;
			while (j >= 0 && comparator.compare(temp, data[j]) < 0) {
				data[j+1] = data[j];
				j--;
			}
			data[j+1] = temp;
		}
		
		
	}
	
	

}

