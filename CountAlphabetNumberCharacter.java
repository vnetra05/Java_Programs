package String;

public class CountAlphabetNumberCharacter {

	public static void main(String[] args) {
		String s = "Hello@123";
		int alpha = 0;
        int number = 0;
        int special = 0;
		for(int i=0; i<s.length(); i++) {
			char ch = s.charAt(i);
			if((ch >= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'z')) {
				alpha++;
			}else if(ch>='0' && ch<='9') {
				number++;
			}else {
				special++;
			}
		}
		System.out.println("Alphabets: " + alpha);
        System.out.println("Numbers: " + number);
        System.out.println("Special Characters: " + special);
	}

}
