// Simple Function that creates 3 Strings the first to get a literal declared and the third one is created by concatenating the first and last name and separating them by space. Lastly we print out the new variable.


public class StringMaster {

	public static void main(String[] args) {
		
		String firstName = "John";
		String lastName = "Doe";
		String fullName = firstName + " " + lastName;

		System.out.println(fullName);
	}
}