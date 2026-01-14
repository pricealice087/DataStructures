package edu.ncsu.csc316.dsa.data;

import java.util.Comparator;

public class StudentGPAComparator implements Comparator<Student>{

	/**
	 * Compares 2 students based on GPA.
	 * @param s1 student 1.
	 * @param s2 student 2.
	 * @return 0 if 1=2, -1 if 1<2, 1 if 1>2.
	 * 
	 */
	@Override
	public int compare(Student s1, Student s2) {
		double gpa1 = s1.getGpa();
		double gpa2 = s2.getGpa();
		if (gpa1 == gpa2) {
			return 0;
		}
		if ( gpa1 < gpa2 ) {
			return -1;
		}
		
		return 1;
	}

}