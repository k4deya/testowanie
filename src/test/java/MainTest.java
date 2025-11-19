import org.example.Main;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class MainTest {
    @Test
    @DisplayName("Sprawdza sumę dla dwóch liczb dodatnich")
    public void testSuma() {
        int liczbaA = 10;
        int liczbaB = 30;

        int wynik = Main.suma(liczbaA, liczbaB);

        Assertions.assertEquals(40, wynik);
    }
    @Test
    @DisplayName("Sprawdza sumę dla dwóch liczb z liczbą ujemną")
    public void drugiTestSuma(){
        int liczbaA = -20;
        int liczbaB = 30;

        int wynik = Main.suma(liczbaA, liczbaB);

        Assertions.assertEquals(10, wynik);
    }

    @Test
    @DisplayName("znajduje liczbe w wyrazie")
    public void szukanieInta(){
        String wyraz = "treb7uchet";

        int wynik = Main.liczba(wyraz);

        Assertions.assertEquals(77, wynik);
    }

    @Test
    @DisplayName("Oblicza sumę cyfr w wyrazie")
    public void sumaWPliku(){
        int wynik = Main.sumaWPliku();

        Assertions.assertEquals(54605, wynik);
    }
}
