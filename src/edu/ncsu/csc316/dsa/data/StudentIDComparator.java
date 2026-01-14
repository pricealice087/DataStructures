package edu.ncsu.csc316.dsa.data;

import java.util.Comparator;

public class StudentIDComparator implements Comparator<Student>{

	/**
	 * Compares 2 students based on student ID.
	 * @param s1 student 1.
	 * @param s2 student 2.
	 * @return 0 if 1=2, -1 if 1<2, 1 if 1>2.
	 * 
	 */
	@Override
	public int compare(Student s1, Student s2) {
		int id1 = s1.getId();
		int id2 = s2.getId();
		if (id1 == id2) {
			return 0;
		}
		if ( id1 < id2 ) {
			return -1;
		}
		
		return 1;
	}

}
