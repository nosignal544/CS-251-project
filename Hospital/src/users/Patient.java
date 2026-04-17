package users;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

import utility.CheckInForm;
import utility.MedicalRecord;

//import utility.CheckInForm;
//import utility.MedicalRecord;

public class Patient extends User{
	private ArrayList<MedicalRecord> allRecords = new ArrayList<>();
	private CheckInForm currentCheckIn;
	private String name;
	private LocalDate dob; 
	private String address;
	private String phoneNumber;
	private String gender;
	private String emergencyContactName;
	private String emergencyContactNumber;
	private ArrayList<String> allergies = new ArrayList<>();
	
	
	/*
	 * TODO Create Constructor and Setters and Getters
	 */

	public Patient() {
		super();
	}
	public Patient(CheckInForm currentCheckIn) {
		super();
		this.currentCheckIn = currentCheckIn;
		this.name = currentCheckIn.getName();
		this.dob = currentCheckIn.getDateOfBirth();
		this.emergencyContactName = currentCheckIn.getEContactName();
		this.emergencyContactNumber = currentCheckIn.getEContactNumber();
		this.gender = currentCheckIn.getGender();
		this.phoneNumber = currentCheckIn.getPhoneNumber();
		allRecords.add(new MedicalRecord());
	}
	
	public Patient(ArrayList<MedicalRecord> allRecords, CheckInForm currentCheckIn, String name, LocalDate dob,
			String address, String phoneNumber, String gender, String emergencyContactName,
			String emergencyContactNumber, ArrayList<String> allergies) {
		super();
		this.allRecords = allRecords;
		this.currentCheckIn = currentCheckIn;
		this.name = name;
		this.dob = dob;
		this.address = address;
		this.phoneNumber = phoneNumber;
		this.gender = gender;
		this.emergencyContactName = emergencyContactName;
		this.emergencyContactNumber = emergencyContactNumber;
		this.allergies = allergies;
	}

	public ArrayList<MedicalRecord> getAllRecords() {
		return allRecords;
	}

	public void setAllRecords(ArrayList<MedicalRecord> allRecords) {
		this.allRecords = allRecords;
	}

	public CheckInForm getCurrentCheckIn() {
		return currentCheckIn;
	}

	public void setCurrentCheckIn(CheckInForm currentCheckIn) {
		this.currentCheckIn = currentCheckIn;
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

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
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

	public String getEmergencyContactName() {
		return emergencyContactName;
	}

	public void setEmergencyContactName(String emergencyContactName) {
		this.emergencyContactName = emergencyContactName;
	}

	public String getEmergencyContactNumber() {
		return emergencyContactNumber;
	}

	public void setEmergencyContactNumber(String emergencyContactNumber) {
		this.emergencyContactNumber = emergencyContactNumber;
	}

	public ArrayList<String> getAllergies() {
		return allergies;
	}

	public void setAllergies(ArrayList<String> allergies) {
		this.allergies = allergies;
	}

	public void printMedicalRecords() {
		/*
		 * TODO Prints allRecords. You can loop through all records and print them by line
		 */
		int count = 0;
		if (allRecords.isEmpty()) {
			System.out.println("No Medical Records");
			return;
		}
		else {
			for(MedicalRecord r: allRecords) {
				System.out.println(r.toString());
			}
		}
		
	
	}
	
	public void pickUpMedication(Scanner in) {
		/*
		 * TODO asks which medicine they want to pick up. Call setMedicineCollected from medical Record obj.
		 */
		System.out.println("which medicine do you wish to pick up?");
		String medName = in.nextLine();
		boolean collected = false;
		for(MedicalRecord r: allRecords) {
			if(r.getMedicine().getName().equals(medName)) {
				System.out.println("collected");
				r.setMedicineCollected(true);
				collected = true;
			}
		}
		if (!collected) {
			System.out.println("That medicine is not in your medical records.");
		}
		
	}
	
	public void payMedicalBill(Scanner in) {
		/*
		 * TODO Print the amount of money owed by individual
		 * Asks which record they want to Pay. 
		 * Call Pay Method.
		 */
		float cost = 0;
		int count = 1;
		for(MedicalRecord r: allRecords) {
			System.out.println("Medical record " + count + " cost: " + r.getCost());
			count++;
		}
		System.out.println("Which record do you want to Pay? \nType the number of the record");
		allRecords.get(in.nextInt()-1).setPayed(true);
		
		
		
	}
	
	private void pay(MedicalRecord obj, Scanner in) {
		
		/*
		 * Ask for payment method and card info. DOES NOT NEED TO ACTUALLY DO ANYTHING. 
		 * Then set the medical record payed
		 */
		System.out.println("What is your payment method? ");
		in.nextLine();
		System.out.println("What is your card info? ");
		in.nextLine();
		obj.setPayed(true);
	}


}
