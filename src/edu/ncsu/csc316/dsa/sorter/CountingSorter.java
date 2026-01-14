/**
 * @file CountingSorter.java
 * @author Alice Price
 */
package edu.ncsu.csc316.dsa.sorter;
import java.lang.Integer;
import java.util.ArrayList;
import java.util.List;
public class CountingSorter<E extends Identifiable> implements Sorter<E> {
	
	/**
	 * Uses countingSort algorithm to sort the given array.
	 * @param data the array to be sorted.
	 */
	@Override
	public void sort(E[] data) {
		int min = data[0].getId();
		int max = data[0].getId();
		// Finds the minimum and maximum points
		for (int i = 0; i < data.length; i++) {
			if (data[i].getId() < min) {
				min = data[i].getId();
			}
			if (data[i].getId() > max) {
				max = data[i].getId();
			}
			
		}
		// Range of values in the array
		int k = max - min + 1;
		int[] B = new int[k];
		for (int i = 0; i < data.length; i++) {
			B[ data[i].getId() - min ] = B[data[i].getId() - min] + 1;
		}
		// Cumulative count
		for (int i = 1; i < k; i++) {
			B[i] += B[i-1];
			
		}
		// Creates the result array and decrements the frequency
		List<E> result = new ArrayList<E>(data.length);
		for(int i = data.length - 1; i >= 0; i--) {
			int element = data[i].getId();
			result.set(B[ element - min ], data[i]);
			B[element - min ] =- 1;
			
			
		}
		// Copy the result to the original array.
		for (int i = 0; i < data.length; i++) {
			data[i] = result.get(i);
		}
		
		
		
	}
	
	

}
