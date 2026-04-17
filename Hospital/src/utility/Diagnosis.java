package utility;

import java.util.ArrayList;

public class Diagnosis {
	String diagnosis;
	ArrayList<String> symptoms;
	String severity;
	Medicine medicine;
	public Diagnosis() {
		
	}
	public Diagnosis(String diagnosis, ArrayList<String> symptoms, String severity) {
		this.diagnosis = diagnosis;
		this.symptoms = symptoms;
		this.severity = severity;
	}
	public Diagnosis(String diagnosis, ArrayList<String> symptoms, String severity, Medicine medicine) {
		this.diagnosis = diagnosis;
		this.symptoms = symptoms;
		this.severity = severity;
		this.medicine = medicine;
	}

	public String getDiagnosis() {
		return diagnosis;
	}

	public void setDiagnosis(String diagnosis) {
		this.diagnosis = diagnosis;
	}

	public ArrayList<String> getSymptoms() {
		return symptoms;
	}

	public void setSymptoms(ArrayList<String> symptoms) {
		this.symptoms = symptoms;
	}

	public String getSeverity() {
		return severity;
	}

	public void setSeverity(String severity) {
		this.severity = severity;
	}

	public Medicine getMedicine() {
		return medicine;
	}

	public void setMedicine(Medicine medicine) {
		this.medicine = medicine;
	}
	
	
	
}
