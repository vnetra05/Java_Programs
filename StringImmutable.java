package String;

public class StringImmutable {

	public static void main(String[] args) {
		//String s="Programming";
		//s=s.concat("World");
		//System.out.println(s);
		//System.out.println(s.length);
		//System.out.println(s.charAt(3));
		//System.out.println(s.substring(3));
		//System.out.println(s.substring(0,7)); (start,end)
		//System.out.println(s.indexOf('n'));
		
		String s = "Java,Python,C,Sql";
		String arr[] = s.split(",");
		for(int i=0; i<arr.length; i++) {
			System.out.println(arr[i]);
		}
	}

}
