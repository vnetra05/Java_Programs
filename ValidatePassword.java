package String;
import java.util.regex.*;
import java.util.*;
public class ValidatePassword {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter password: ");
		String password = sc.nextLine();
		if(password.matches("(?=.*[A-Z])(?=.*[a-z])(?=.*[0-9])(?=.*[@#$%&_]).{8,}")) {
			System.out.println("Valid Password");
		}else {
			System.out.println("Invalid Password");
		}
	}

}
// ?= positive look ahead
// . any character
// * zero or no characters