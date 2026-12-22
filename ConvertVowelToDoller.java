package String;
import java.util.regex.*;
import java.util.*;

public class ConvertVowelToDoller {

	public static void main(String[] args) {
		String s = "Hello";
		String result = s.replaceAll("[aeiouAEIOU]","\\$");
		System.out.println(result);

	}

}
