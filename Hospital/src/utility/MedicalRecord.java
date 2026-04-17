package utility;

import java.time.LocalDate;

public class MedicalRecord {
	private Diagnosis diagnosisObj;
	private float cost = 0;
	private Medicine medicine;
	private boolean medicineCollected = false;
	private boolean payed = false;
	private LocalDate dateOfVisit = LocalDate.now();
	
	public MedicalRecord() {
		this.medicineCollected= false;
		this.payed = false;
		this.dateOfVisit = LocalDate.now();
		this.cost = 0;
	}
	public MedicalRecord(Diagnosis diagnosisObj, float cost, Medicine medicine, boolean medicineCollected, boolean payed, LocalDate dateOfVisit) {
		this.diagnosisObj = diagnosisObj;
		this.cost = cost;
		this.medicine = medicine;
		this.medicineCollected = medicineCollected;
		this.payed = payed;
		this.dateOfVisit = dateOfVisit;
	}
	
	public Diagnosis getDiagnosisObj() {
		return diagnosisObj;
	}
	
	public void setDiagnosisObj(Diagnosis diagnosisObj) {
		this.diagnosisObj = diagnosisObj;
	}
	
	public float getCost() {
		return cost;
	}
	
	public void setCost(float cost) {
		this.cost = cost;
	}
	
	public Medicine getMedicine() {
		return medicine;
	}
	
	public void setMedicine(Medicine medicine) {
		this.medicine = medicine;
	}
	
	public boolean getMedicineCollected() {
		return medicineCollected;
	}
	
	public void setMedicineCollected(boolean medicineCollected) {
		this.medicineCollected = medicineCollected;
	}
	
	public boolean getPayed() {
		return payed;
	}
	
	public void setPayed(boolean payed) {
		this.payed = payed;
	}
	
	public LocalDate getDateOfVisit() {
		return dateOfVisit;
	}
	
	public void setDateOfVisit(LocalDate dateOfVisit) {
		this.dateOfVisit = dateOfVisit;
	}
	@Override
	public String toString() {
		return(String.format("Diagnosis: %s\nCost: %f\nMedicine: %s\nMedicine Collected: %b\nPayed: %b\nDate: %s",diagnosisObj.getDiagnosis(), cost, medicine.getName(), medicineCollected, payed, dateOfVisit));
		
	}
	
}
