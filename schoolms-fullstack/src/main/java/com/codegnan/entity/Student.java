package com.codegnan.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Student {
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Integer studentId;
	    private String firstName;
	    private String lastName;
	    private Integer enrollmentYear;
		public Student() {
			super();
			// TODO Auto-generated constructor stub
		}
		public Student(Integer studentId, String firstName, String lastName, Integer enrollmentYear) {
			super();
			this.studentId = studentId;
			this.firstName = firstName;
			this.lastName = lastName;
			this.enrollmentYear = enrollmentYear;
		}
		public Integer getStudentId() {
			return studentId;
		}
		public void setStudentId(Integer studentId) {
			this.studentId = studentId;
		}
		public String getFirstName() {
			return firstName;
		}
		public void setFirstName(String firstName) {
			this.firstName = firstName;
		}
		public String getLastName() {
			return lastName;
		}
		public void setLastName(String lastName) {
			this.lastName = lastName;
		}
		public Integer getEnrollmentYear() {
			return enrollmentYear;
		}
		public void setEnrollmentYear(Integer enrollmentYear) {
			this.enrollmentYear = enrollmentYear;
		}
		@Override
		public String toString() {
			return "Student [studentId=" + studentId + ", firstName=" + firstName + ", lastName=" + lastName
					+ ", enrollmentYear=" + enrollmentYear + "]";
		}
	    
	}


