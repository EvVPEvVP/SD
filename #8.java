import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class DateExample {
    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public static void main(String[] args) {
        String dateString = "2024-05-13 14:30:00";
        try {
            LocalDateTime dateTime = LocalDateTime.parse(dateString, FORMATTER);
            System.out.println("Date: " + dateTime);
        } catch (DateTimeParseException e) {
            System.out.println("Не получилось разобрать дату: " + dateString);
        }
    }
}
