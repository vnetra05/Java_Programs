package String;
import java.util.regex.*;
public class RegularExperssions {

	public static void main(String[] args) {
		String s = "Hello123";
		Pattern p = Pattern.compile("[0-9]+"); //storing
		Matcher m = p.matcher(s); //searching
		if(m.find()) {
			System.out.println("Number found: "+m.group());
		}
	}

}
