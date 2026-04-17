package users;

import java.util.Random;
import java.util.Scanner;
import com.odu.Accounts;


/*
 * TODO
 * import jar file;
 */

public class Admin extends User{

	/*
	 * TODO
	 * Create Constructor
	 */
	public Admin() {
		super();
	}
	public Admin(String username, String password) {
		super(username, password);
	}
	
	
	
	public void createAccount(Scanner in, Accounts accounts) {
		
		/*
		 * TODO
		 * ASKS FOR A USERNAME AND PASSWORD for a new account. 
		 * Call the addAccount method from the jar file
		 */
		System.out.println("Type a USERNAME: ");
		String username = in.next();
		System.out.println("Type a PASSWORD");
		String password = in.next();
		accounts.addAccount(username, password);
	}
		
	private String generatePassword() {
		
		/*
		 * TODO
		 * Generate a random string of 8 characters and return it
		 */		
		Random random = new Random();
		String string = "";
		for(int i = 0 ; i < 8; i ++) {
			string.concat(Character.toString((char)random.nextInt(33, 127)));
		}
		return "";
	}
	
}
