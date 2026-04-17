package users;

import java.text.Format;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;
import java.util.Scanner;
import com.odu.Accounts;
import utility.CheckInForm;
import utility.Diagnosis;
import utility.MedicalRecord;
import utility.Medicine;

public class Doctor extends User{
	
	private ArrayList<Patient> patients = new ArrayList<Patient>();
	String name = "";
	
	
	public Doctor() {
		super();
	}

	public Doctor(String username, String password, ArrayList<Patient> patients) {
		super(username, password);
		this.patients = patients;
	}

	public ArrayList<Patient> getPatients() {
		return patients;
	}

	public void setPatients(ArrayList<Patient> patients) {
		this.patients = patients;
	}
	
	
	private void viewPatients() {
		
		/*
		 * TODO Prints patients. You can loop through all patients and print them by line
		 */
		
		int count = 0;
		if (patients == null) {
			System.out.println("No Patients");
			return;
		}
		else
		{
			for (Patient patient: patients) {
				System.out.println(patient.getName());
				
			}
		}
		
		
	}

	private void viewWaitingRoom(ArrayList<CheckInForm> currentCheckIns) {
		
		if(currentCheckIns.isEmpty())
			System.out.println("No one is waiting");
		else
			for(CheckInForm form : currentCheckIns) 
				System.out.println(form.getName());
	}
	
	public void manageWaitingRoom(ArrayList<CheckInForm> currentCheckIns, Scanner in, ArrayList<Patient> allPatients) {
		if (currentCheckIns.isEmpty()) {
			System.out.println("No one waiting");
			return;
		}
		viewWaitingRoom(currentCheckIns);
		System.out.println("Which patient do you want to move from the waiting room? ");
		String name = in.nextLine();
		boolean stop = false;
		this.name = name;
		for(int i = 0 ; i < currentCheckIns.size(); i ++) {
			if(currentCheckIns.get(i).getName().equals(name)) {
				for(Patient patient: allPatients) {
					if(patient.getCurrentCheckIn().equals(currentCheckIns.get(i))) {
						patients.add(patient);
					}
				}
				for(Patient patient : patients) {
					System.out.println("patient print list");
					System.out.println(patient.getName());
				}
				stop = true;
			}
			if(!stop) {
				System.out.println("that patient is not in the check in list");
				break;
			}
		}
		
		
	}
	
	public void getPatient(Scanner in, ArrayList<Patient>allPatients) {
		
		/*
		 * TODO Ask for the patient you want to manage and pass this into patientManagementmentMenu()
		 */
		System.out.println(name);
		System.out.println("What patient do you want to manage?");
		for(Patient patient : patients) {
			System.out.println(patient.getName());
		}
		String name = in.nextLine();
		boolean stop = false;
		Patient p;
		for(Patient patient : patients) {
			if(patient.getName().equals(name)) {				
				patientManagementMenu(in, patient, allPatients);
				break;
			}
			if(!stop) {
				System.out.println("that patient does not exist");
				break;
			}
		}
		
		
		if (patients.isEmpty()) {
			System.out.println("No one waiting");
			return;
		}
		
	}
	
	private void patientManagementMenu(Scanner in, Patient patientObj, ArrayList<Patient> allPatients) {
		
		/*
		 * TODO Creates a menu for doctors when analyzing a patient. This menu should have 
		 * 	1. Getting Vitals
		 * 	2. Getting Severity
		 * 	3. Make a Diagnosis
		 * 	4. Create a Prescription
		 * 
		 * When finished, add the information into a medical record and set the currentCheckIn to null
		 *
		 */
		String severity = "";
		String vitals = "";
		MedicalRecord mr = patientObj.getAllRecords().get(patientObj.getAllRecords().size()-1);
		System.out.println("Medical record is: " + patientObj.getAllRecords().get(patientObj.getAllRecords().size()-1).getDateOfVisit());
		
		
		System.out.println("1. Getting Vitals\n2. Getting Severity\n3. Make a Diagnosis\n4. Create a Prescription");
		int option = in.nextInt();
		in.nextLine();
		if(option==1) {
			vitals = takeVitals(patientObj);
		}
		if(option==2) {
			severity = determineSeverity();
		}
		if(option==3) {
			makeDiagnosis(in, vitals, severity, patientObj, mr, allPatients);
		}
		if(option==4) {
			givePrescription(in, patientObj, mr, allPatients);
		}
		System.out.println("Medical record is: "  +  patientObj.getAllRecords().get(patientObj.getAllRecords().size()-1).getDateOfVisit() );

	}
	
	private String takeVitals(Patient patientObj) {
		/*
		 * TODO Calls 
		 * 	1. generateTemp()
		 *  2. generateBloodPressure()
		 *  3. generateRestingHeartRate()
		 *  4. generateWeight()
		 *  
		 *  Return these as a String
		 */
		String vitals = String.format("Temperature: %s\nBlood Pressure: %s\nRestingHeartRate: %s\nWeight: %s\n ", generateTemp(),generateBloodPressure(),generateRestingHeartRate(),generateWeight());
		return vitals;
		
	}
	private float generateTemp() {
		/*
		 * TODO Generates a temperature between 95-102
		 */
		Random rand = new Random();
		return rand.nextFloat(95, 103);
		
	}
	private String generateBloodPressure() {
		/*
		 * TODO Generates blood pressure
		 * bloodSystolicPressure between 90-190
		 * bloodDiastolicPressure between 70-130
		 * 
		 * Return it as a String like bloodSystolicPressure/bloodDiastolicPressure
		 */
		Random rand = new Random();
		int bloodSystolicPressure = rand.nextInt(90,191);
		int bloodDiastolicPressure = rand.nextInt(70,131);
		return bloodSystolicPressure + "/"+bloodDiastolicPressure;
	}
	private int generateRestingHeartRate() {
		/*
		 * TODO Generates a heart rate between 45-120
		 */
		Random rand = new Random();
		return rand.nextInt(45,121);
	}
	private float generateWeight() {
		/*
		 * TODO Generates a heart rate between 80-350
		 */
		Random rand = new Random();
		
		return rand.nextInt(80,351);
	}
	private String determineSeverity() {
		/*
		 * TODO Generates a random string of Low, Medium, High
		 */
		Random rand = new Random();
		String[] severityList = {"Low","Medium","High"}; 
		return severityList[rand.nextInt(0,3)];
		
	}
	private void makeDiagnosis(Scanner in, String vitals, String severity, Patient patientObj, MedicalRecord recordObj,ArrayList<Patient> allPatients) {
		/*
		 * TODO Print the vitals, severity, symptoms, and allergies and prompt the doctor for a diagnosis
		 */
		System.out.println(vitals);
		System.out.println(severity);
		for(String symptom : patientObj.getCurrentCheckIn().getSymptoms()) {
			System.out.print(symptom +", ");
		}
		System.out.println();
		for(String allergy : patientObj.getAllergies()) {
			System.out.print(allergy + ", ");
		}
		System.out.println("\n What is your diagnosis? ");
		String dia = in.nextLine();
		Diagnosis diagnosis = new Diagnosis(dia, patientObj.getCurrentCheckIn().getSymptoms(), severity);
		recordObj.setDiagnosisObj(diagnosis);
		for(Patient patient: allPatients) {
			if(patient.getUsername().equals(patientObj.getUsername()) && patient.getPassword().equals(patientObj.getPassword())) {
				patient = patientObj;
				break;
			}
		}
		

		
	}
	private void givePrescription(Scanner in, Patient patientObj, MedicalRecord recordObj,ArrayList<Patient>allPatients) {
		/*
		 * TODO Print the prompt the doctor for the medicine and dose being prescribing patients
		 */
		System.out.println("What is the medicine to be prescribed? ");
		String medicineName = in.nextLine();
		System.out.println("What is the dosage of the medicine?");
		int dosage = in.nextInt();
		Medicine medicine = new Medicine(medicineName, dosage, this);
		recordObj.setMedicine(medicine);
		for(Patient patient: allPatients) {
			if(patient.getUsername().equals(patientObj.getUsername()) && patient.getPassword().equals(patientObj.getPassword())) {
				patient = patientObj;
				break;
			}
		}
		
		
	}
}
