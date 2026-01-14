/**
 * @file Student.java
 * @author Alice Price adprice3
 * Student class 
 */
package edu.ncsu.csc316.dsa.data;

import java.util.Objects;

import edu.ncsu.csc316.dsa.sorter.Identifiable;

public class Student implements Comparable<Student>, Identifiable{
	private String first;
	private String last;
	private int id;
	private int creditHours;
	private double gpa;
	private String unityID;
	
	/**
	 * If no arguments are presented, default settings are used.
	 */
	public Student() {
		this.setFirst("John");
		this.setLast("Doe");
		this.setId(1);
		this.setCreditHours(12);
		this.setGpa(3.0);
		this.setUnityID("jdoe1");
	}
	
	public Student(String first, String last, int id, int creditHours, double gpa, String unityId) {
		this.setFirst(first);
		this.setLast(last);
		this.setId(id);
		this.setGpa(gpa);
		this.setCreditHours(creditHours);
		this.setUnityID(unityId);
	}

	
	/*
	 * Returns the student's first name.
	 * @return first name.
	 */
	public String getFirst() {
		return first;
	}



	/**
	 * Sets the student's first name.
	 * @param first name to set.
	 */
	public void setFirst(String first) {
		this.first = first;
	}



	/**
	 * Returns the student's last name.
	 * @return last name.
	 */
	public String getLast() {
		return last;
	}
	
	/**
	 * Sets the student's last name.
	 * @param last name to set.
	 */
	public void setLast(String last) {
		this.last = last;
	}


	/**
	 * Returns the student id number.
	 * @return id number.
	 */
	public int getId() {
		return id;
	}



	/**
	 * Sets the student id number.
	 * @param id number to set.
	 */
	public void setId(int id) {
		this.id = id;
	}



	/**
	 * Returns the number of credit hours. 
	 * @return number of credit hours.
	 */
	public int getCreditHours() {
		return creditHours;
	}



	/**
	 * Sets the number of credit hours for the student.
	 * @param creditHours number of hours to set.
	 */
	public void setCreditHours(int creditHours) {
		this.creditHours = creditHours;
	}



	/**
	 * Returns the student's GPA.
	 * @return GPA
	 */
	public double getGpa() {
		return gpa;
	}



	/**
	 * Sets the student's GPA
	 * @param gpa gpa to set.
	 */
	public void setGpa(double gpa) {
		this.gpa = gpa;
	}



	/**
	 * Returns the student's unityID.
	 * @return unityID.
	 */
	public String getUnityID() {
		return unityID;
	}



	/**
	 * Sets the unityID.
	 * @param unityID ID to set.
	 */
	public void setUnityID(String unityID) {
		this.unityID = unityID;
	}

	/**
	 * Hashcode override method.
	 * @return object hashcode
	 */
	@Override
	public int hashCode() {
		return Objects.hash(first, last, unityID);
	}



	/**
	 * equals method override.
	 * @param obj object to compare to.
	 * @return true if the students have the same name and unityID.
	 */
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Student other = (Student) obj;
		return Objects.equals(first, other.first) && Objects.equals(last, other.last)
				&& Objects.equals(unityID, other.unityID);
	}


	/**
	 * Compares 2 students.
	 * @param s Student to compare.
	 * @return 0 if the objects are the same, -1 if this < s, 1 if this > s.
	 */
	@Override
	public int compareTo(Student s) {
		// TODO Auto-generated method stub
		return 0;
	}



	/**
	 * toString method override.
	 * @return a string of all fields.
	 */
	@Override
	public String toString() {
		return "Student [first=" + first + ", last=" + last + ", id=" + id + ", creditHours=" + creditHours + ", gpa="
				+ gpa + ", unityID=" + unityID + "]";
	}
	
	

}
