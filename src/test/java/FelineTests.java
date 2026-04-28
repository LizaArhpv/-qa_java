import com.example.Feline;
import org.junit.Assert;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.assertEquals;

public class FelineTests {

    Feline feline = new Feline();

    @Test
    public void getKittensTestWithArg() {
        assertEquals("Вернулось неверное значение",4, feline.getKittens(4));
    }

    @Test
    public void noArgGetKittensTest() {
        assertEquals("Вернулось неверное значение",1, feline.getKittens());
    }

    @Test
    public void getFamilyTest() {
        assertEquals("Не вернулось \"Кошачьи\"", "Кошачьи", feline.getFamily());
    }

    @Test
    public void eatMeatTest() throws Exception {
        assertEquals("Вернулось неверное значение", List.of("Животные", "Птицы", "Рыба"), feline.eatMeat());
    }

    @Test
    public void getFoodExceptionTest() throws Exception {
        try {
            feline.getFood("Кот");
            Assert.fail("Ожидалось исключение \"Неизвестный вид животного\", но его не было");
        } catch (Exception exception) {
            String expectedMessage = "Неизвестный вид животного, используйте значение Травоядное или Хищник";
            assertEquals("Ожидалось другое сообщение", expectedMessage, exception.getMessage());
        }
    }

}