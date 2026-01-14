/*
 * @file Sorter.java
 * @author Alice Price adprice3
 * Interface for the sorting methods.
 */
package edu.ncsu.csc316.dsa.sorter;

public interface Sorter<E> {
	/**
	 * Sort method that all Sorters will contain.
	 * @param data the data set to be sorted.
	 */
	public void sort(E[] data);

}
