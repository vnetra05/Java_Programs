package String;
import java.util.*;
public class Pangram {

	public static void main(String[] args) {
		//the quick brown fox jumps over the lazy dog
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a sentance: ");
		String s = sc.nextLine();
		s=s.toLowerCase();
		boolean pangram = true;
		for(char ch='a'; ch<='z'; ch++) {
			if(s.indexOf(ch)==-1) {
				pangram = false;
				break;
			}
		}
		if(pangram) {
			System.out.println("Pangram");
		}else {
			System.out.println("Not a Pangram");
		}
	}

}
