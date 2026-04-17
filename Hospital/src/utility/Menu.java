package utility;

import java.time.LocalDate;
import com.odu.Accounts;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

/*
 * TODO
 * import jar file;
 */

import users.Admin;
import users.Doctor;
import users.Patient;

public class Menu {
	
	
	private Accounts doctor = new Accounts("Doctors");
	private Accounts patient = new Accounts("Patients");
	private Accounts admin = new Accounts("Administrator");
	
	
	private ArrayList<CheckInForm> currentCheckIns = new ArrayList<>();
	private ArrayList<Patient> allPatients = new ArrayList<>();
	private ArrayList<Doctor> allDoctors = new ArrayList<>();

	public Menu() {
		
	}
	
	public void viewMainMenu() {
		/*
		 * TODO Create a method which creates a sign in/check in page like in the instructions
		 */
		Boolean active = true;
		while(active) {	
			Scanner in = new Scanner(System.in);
			System.out.println("Type the number for the option\n1.\tSignIn\n2.)\tPatient Check In\n3.)\tQuit\n");
			int option = in.nextInt();
			in.nextLine();
			if(option == 1) {
				login(in);
			}
			else if(option == 2) {
				checkIn(in);
			}
			else if(option ==3) {
				break;
			}
		}
	}
	
	private void viewPatientMenu(String username, String password, Scanner in) {
		/*
		 * TODO Create a method which creates a Patient menu like in the instructions
		 */
		Boolean active = true;
		while(active) {
			System.out.println("Welcome to the menu, What do you want to do?");
			System.out.println("Type the number for the option");
			System.out.println("1.) View your medical records");
			System.out.println("2.) pick up medication");
			System.out.println("3.) Pay Medical Bills");
			System.out.println("4.) Sign out");
			int option = in.nextInt();
			in.nextLine();
			Patient patient = new Patient();
			for(Patient p : allPatients) {
				if(p.getUsername().equals(username) && p.getPassword().equals(password)) {
					patient = p;
				}
			}
			if(option == 1) {
				patient.printMedicalRecords();
			}
			else if(option == 2) {
				patient.pickUpMedication(in);
			}
			else if(option == 3 ) {
				patient.payMedicalBill(in);
				
			}
			else if (option == 4) {
				return;
			}
		}
		
	}
	
	private void viewAdminMenu(String username, String password, Scanner in) {
		/*
		 * TODO Create a method which creates a Admin menu like in the instructions
		 */
		Boolean active = true;
		while(active) {
			System.out.println("Welcome to the menu, What do you want to do?");
			System.out.println("Type the number for the option");
			System.out.println("1.) Create a Doctor");
			System.out.println("2.) Sign Out");
			int option = in.nextInt();
			in.nextLine();
			if(option == 1) {
				Admin admin = new Admin(username, password);
				admin.createAccount(in, doctor);
				
			}
			else if(option == 2) {
				return;
			}
		}
		
		
	}
	
	private void viewDoctorMenu(String username, String password, Scanner in) {
		/*
		 * TODO Create a method which creates a doctor menu like in the instructions
		 */
		Boolean active = true;
		Doctor doctor = new Doctor();
		for(Doctor d : allDoctors) {
			if(d.getUsername().equals(username) && d.getPassword().equals(password))
				doctor = d;
		}
		while(active) {
			
			System.out.println("Welcome to the menu, What do you want to do?");
			System.out.println("Type the number for the option");
			System.out.println("1.) Manage Waiting Room");
			
			System.out.println("2.) Manage A Patient");
			
			System.out.println("3.) Sign Out");
			
			int option = in.nextInt();
			in.nextLine();
			if(option == 1) {
				doctor.manageWaitingRoom(currentCheckIns,in,allPatients);
			}
			else if(option == 2) {
				doctor.getPatient(in,allPatients);
			}
			else if (option == 3) {
				return;
			}
		}
	}
	
	private void login(Scanner in) {
		boolean active = true;
		String userType;
		while(active == true) {
			System.out.println("What type of account are you logging into: P(Patient), D(Doctor), P(Pharmacist), or A(Administrator)");

			userType = in.nextLine();
			if(userType.equals("D") || userType.equals("P") || userType.equals("D") || userType.equals("A")) {
				//signIn(in, userType);
				signIn(in,userType);
				break;
			} 
			else{
				System.out.println("Incorrect Input");
			}
		}
		
	}
	
	
	private void signIn(Scanner in, String userType) {
		/*
		 * TODO
		 * Ask for the username and password. 
		 * Depending on the type of user passed in test it against either doctor.signIn(), patient.signIn(), or admin.signIn()
		 * If true call the correct user menu method.
		 */ 
		
		System.out.println("Enter username: ");
		String username = in.nextLine();
		System.out.println("Enter password: ");
		String password = in.nextLine();
		if(userType.equals("D")) {
			if(doctor.signIn(username, password))
			viewDoctorMenu(username, password, in);
		}
		else if(userType.equals("P")) {
			if(patient.signIn(username, password))
			viewPatientMenu(username,password,in);
		}
		else if(userType.equals("A")) {
			if(admin.signIn(username, password))
			viewAdminMenu(username, password, in);
		}
		else
			System.out.println("that sign in does not exist");
		
			
		}
	
	
	private void checkIn(Scanner in) {
		/*
		 * TODO
		 * Ask for patient to fill in a questioner and create a checkin obj
		 * if this patient does not exist create a new patient and add this checkin obj to its current check in
		 * else add this checkin to the existing patients Current check in 
		 */
		
		
		CheckInForm c = new CheckInForm();
		System.out.println("fill in a questionare: ");
		System.out.println("First name: ");
		String fn = in.next();
		System.out.println("Last name: ");
		String ln = in.next();
		String name = fn+" "+ln;
		Boolean existingPatient = false;
		Patient pa = new Patient();
		for(Patient p : allPatients) {
			if(p.getName().equals(name)) {
				pa = p;
				existingPatient = true;
			}
		}
		
		int year = 0;
		int month = 0;
		int day = 0;
		System.out.println("Enter your birth year");
		year = in.nextInt();
		in.nextLine();
		System.out.println("Enter your birth month");
		month = in.nextInt();
		in.nextLine();
		System.out.println("Enter your birth day");
		day = in.nextInt();
		in.nextLine();
		LocalDate dob = LocalDate.of(year, month, day);
		System.out.println("Enter your phone number");
		String phoneNumber = in.nextLine();
		System.out.println("Enter your gender");
		String gender = in.nextLine();
		System.out.println("Enter your emergency contact name");
		String eContactName = in.nextLine();
		System.out.println("Enter your emergency contact number");
		String eContactNumber = in.nextLine();
		ArrayList<String> symptoms = new ArrayList<String>();
		System.out.println("Enter your symptoms, type \"stop\" to stop entering symptoms: ");
		boolean stop = false;
		while(!stop) {
			System.out.println("Enter a symptom");
			String a = in.nextLine();
			if(a.equalsIgnoreCase("stop")) {
				stop = true;
			}
			else{
				symptoms.add(a);
			}
		}
		ArrayList<String> allergies = new ArrayList<String>();
		System.out.println("Enter your allergies, type \"stop\" to stop entering allergies: ");
		stop = false;
		while(!stop) {
			System.out.println("Enter an allergy");
			String a = in.nextLine();
			if(a.equalsIgnoreCase("stop")) {
				stop = true;
			}
			else{
				allergies.add(a);
			}
			
		}
		 currentCheckIns.add(new CheckInForm(name, dob, phoneNumber,gender,eContactName,eContactNumber,symptoms,allergies));
		 if(!existingPatient) {
			 allPatients.add(new Patient(new CheckInForm(name, dob, phoneNumber,gender,eContactName,eContactNumber,symptoms,allergies)));
			 System.out.println("You do not have an account with us, create one.");
			 System.out.println("Enter your user name");
			 String username = in.next();
			 System.out.println("Enter your password");
			 String password = in.next();
			 patient.addAccount(username,password);
			 Patient p = allPatients.get(allPatients.size()-1);
			 p.setUsername(username);
			 p.setPassword(password);
			}
		 else {
			 pa.setCurrentCheckIn(new CheckInForm(name, dob, phoneNumber,gender,eContactName,eContactNumber,symptoms,allergies));
			 
			 
		 }
		
		
	}
}
