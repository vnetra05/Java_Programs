package String;
import java.util.regex.*;
import java.util.*;
public class ValidateEmailAddress {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Email Address: ");
		String email = sc.nextLine();
		if(email.matches("[a-zA-Z0-9]+@[a-zA-Z]+\\.[a-zA-Z]{2,}")){
			System.out.println("Valid Email Address");
		}else {
			System.out.println("Invalid Email Address");
		}

	}

}
