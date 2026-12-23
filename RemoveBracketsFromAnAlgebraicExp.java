package String;
import java.util.*;
import java.util.regex.*;
public class RemoveBracketsFromAnAlgebraicExp {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter an expression: ");
		String s = sc.nextLine();
		String result = s.replaceAll("[(){}\\[\\]]","");
		System.out.println("Result: "+ result);

	}

}
