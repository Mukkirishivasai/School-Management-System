package com.codegnan.dto.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class StudentRequest {
	@NotBlank(message="FirstName is required and must not be blank.")
	private String firstName;
	@NotBlank(message="LastName is required and must not be blank.")
	private String lastName;
	@NotNull(message="enrollment year is required")
	private Integer enrollmentYear;
	@Min(value=1990,message="enrollment year must be 1990 or later")
	@Max(value=2100,message="enrollment year must be 2100 or before")
	public StudentRequest() {
		super();
		// TODO Auto-generated constructor stub
	}
	public StudentRequest(@NotBlank(message = "FirstName is required and must not be blank.") String firstName,
			@NotBlank(message = "LastName is required and must not be blank.") String lastName,
			@NotNull(message = "enrollment year is required") Integer enrollmentYear) {
		super();
		this.firstName = firstName;
		this.lastName = lastName;
		this.enrollmentYear = enrollmentYear;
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
	

}
