package String;
import java.util.regex.*;
public class RemoveAllCharInStringExceptAlpha {

	public static void main(String[] args) {
		String s = "HelloWorld@123";
		String result = s.replaceAll("[^a-zA-Z]","");
		System.out.print(result);
	}

}
