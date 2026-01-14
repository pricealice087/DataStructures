package edu.ncsu.csc316.dsa.data;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import org.junit.jupiter.api.BeforeEach;

import edu.ncsu.csc316.dsa.data.Student;
import edu.ncsu.csc316.dsa.sorter.InsertionSorter;
import edu.ncsu.csc316.dsa.sorter.Sorter;

class StudentTest {
	Student s1 = new Student();
	Student s2 = new Student("James", "Smith", 0, 12, 4.0, "jsmith");
	Student s3 = new Student("Jane", "Doe", 5, 12, 3.5, "jdoe3");
	
	
	/**
	 * Tests insertion sorting students
	 */
	@Test
	public void insertionSortTest() {
		StudentIDComparator sample = new StudentIDComparator();
		InsertionSorter<Student> s = new InsertionSorter<Student>(sample);
		Student[] data = { s1, s2, s3 };
		Student[] expectedId = { s2, s1, s3 };
		s.sort(data);
		assertArrayEquals(data, expectedId);
		StudentGPAComparator sample2 = new StudentGPAComparator();
		s.setComparator(sample2);
		Student[] expectedGpa = { s1, s3, s2 };
		s.sort(data);
		assertArrayEquals(data, expectedGpa);
		
	}

}
