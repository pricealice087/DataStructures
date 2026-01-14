package edu.ncsu.csc316.dsa.sorter;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


/**
 * Test cases for InsertionSorter
 * 
 * @author Dr. King
 * @author Alice Price adprice3
 */
public class InsertionSorterTest {
	
	private Sorter<Integer> integerSorter;
	
	/**
	 * Construct instances of the insertion sorter class
	 */
	@BeforeEach
	public void setUp() {
		integerSorter = new InsertionSorter<Integer>();
	}
	
	/**
	 * Test sorting unique integers with no duplicates
	 */
	@Test
	public void testSortIntegers() {
		Integer[] data = {10, 9, 8, 7, 6, 5, 4, 3, 2, 1};
		integerSorter.sort(data);
		Integer[] expected = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
		assertArrayEquals(expected, data);
		
		
		
	}
	
	/**
	 * Test sorting integers that have duplicates
	 */
	@Test
	public void testSortIntegersWithDuplicates() {
		Integer[] data = {10, 10, 8, 7, 10, 5, 10, 3, 2, 1};
		integerSorter.sort(data);
		Integer[] expected = {1, 2, 3, 5, 7, 8, 10, 10, 10, 10};
		assertArrayEquals(expected, data);
	}
	
	/**
	 * Test sorting an empty array of integers
	 */
	@Test
	public void testSortIntegersEmpty() {
		Integer[] data = {};
		Integer[] expected = {};
		integerSorter.sort(data);
		assertArrayEquals(expected, data);
	}
	
	// TODO: add additional test cases (as needed) for checking
	// additional boundary cases, exception conditions, etc.
}
