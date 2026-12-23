package DateTimeFormatter;
import java.time.*;
import java.time.format.*;
public class CurrentDate {

	public static void main(String[] args) {
		LocalDate date = LocalDate.now();
		DateTimeFormatter f = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		
		System.out.println(date.format(f));
	}

}
