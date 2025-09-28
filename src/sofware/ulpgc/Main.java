package sofware.ulpgc;

import java.time.LocalDate;
import java.time.Month;

public class Main {
    public static void main(String[] args) {
        person mario = new person("Mario", LocalDate.of(1989, Month.AUGUST, 12));
        System.out.println(mario);
    }
}
