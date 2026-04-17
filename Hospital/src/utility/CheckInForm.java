package utility;

import java.time.LocalDate;
import java.util.ArrayList;

public class CheckInForm {
	
	private LocalDate dateOfBirth;
	String name;
	LocalDate dob ;
	String phoneNumber;
	String gender;
	String eContactName;
	String eContactNumber;
	ArrayList<String> symptoms;
	ArrayList<String> allergies;
	
	public CheckInForm() {
		
	}
	public CheckInForm(String name, LocalDate dob, String phoneNumber, String gender, String eContactName, String eContactNumber, ArrayList <String> symptoms, ArrayList<String> allergies) {
		this.name = name;
		this.dob = dob;
		this.phoneNumber = phoneNumber;
		this.gender = gender;
		this.eContactName = eContactName;
		this.eContactNumber = eContactNumber;
		this.symptoms = symptoms;
		this.allergies = allergies;
	}
	@Override
	public boolean equals(Object obj) {
		if(this == obj) {
			return true;
		}
		else if(!(obj instanceof CheckInForm)) {
			return false;
		}
		else {
			CheckInForm temp = (CheckInForm)obj;
			return(temp.getName().equals(this.getName())  && this.gender.equals(temp.getGender()) && this.phoneNumber.equals(temp.getPhoneNumber()));
		}
			
	}
	public LocalDate getDateOfBirth() {
		return dateOfBirth;
	}
	public void setDateOfBirth(LocalDate dateOfBirth) {
		this.dateOfBirth = dateOfBirth;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public LocalDate getDob() {
		return dob;
	}
	public void setDob(LocalDate dob) {
		this.dob = dob;
	}
	public String getPhoneNumber() {
		return phoneNumber;
	}
	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getEContactName() {
		return eContactName;
	}
	public void setEContactName(String eContactName) {
		this.eContactName = eContactName;
	}
	public String getEContactNumber() {
		return eContactNumber;
	}
	public void setEContactNumber(String eContactNumber) {
		this.eContactNumber = eContactNumber;
	}
	public ArrayList<String> getSymptoms() {
		return symptoms;
	}
	public void setSymptoms(ArrayList<String> symptoms) {
		this.symptoms = symptoms;
	}
	public ArrayList<String> getAllergies() {
		return allergies;
	}
	public void setAllergies(ArrayList<String> allergies) {
		this.allergies = allergies;
	}
	
	
	/*
	 * TODO Create Constructor and setters and getters
	 */
}
