package DateTimeFormatter;
import java.time.*;
import java.time.format.*;
public class CurrentDateAndTimeTogether {

	public static void main(String[] args) {
		LocalDateTime date = LocalDateTime.now();
		DateTimeFormatter a = DateTimeFormatter.ofPattern("dd/MM/yyyy hh:mm:ss");
		System.out.println(date.format(a));		
	}

}
