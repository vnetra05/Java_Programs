package String;

public class RemoveSpecialCharacters {

	public static void main(String[] args) {
		String s = "Hello@123#Java!";
		String result = s.replaceAll("[^a-zA-Z0-9]","");
		System.out.println(result);
	}

}
