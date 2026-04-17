package utility;

import users.Doctor;

public class Medicine {
	
	String name;
	int doses;
	Doctor doctor;
	
	public Medicine() {
		
	}
	public Medicine(String name, int doses, Doctor doctor) {
		this.name =name;
		this.doses = doses;
		this.doctor = doctor;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getDoses() {
		return doses;
	}

	public void setDoses(int doses) {
		this.doses = doses;
	}

	public Doctor getDoctor() {
		return doctor;
	}

	public void setDoctor(Doctor doctor) {
		this.doctor = doctor;
	}
	
}
