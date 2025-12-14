import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        File file = new File("2022_2_input.txt");
        int wynik = 0;

        wygranyGracz gra = new wygranyGracz();
        wybranyPrzedmiot przedmiot = new wybranyPrzedmiot();

        try {
            Scanner scanner = new Scanner(file);

            while (scanner.hasNextLine()) {
                String linia = scanner.nextLine();
                if (linia.isEmpty()) continue;

                char przeciwnik = linia.charAt(0);
                char ja = linia.charAt(2);

                wynik += gra.wynik(przeciwnik, ja);
                wynik += przedmiot.wybranyPrzedmiot(ja);
            }

            scanner.close();
            System.out.println("Twój wynik: " + wynik);

        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }
}
