
import com.example.Feline;
import com.example.Lion;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;

import static org.junit.Assert.assertEquals;

@RunWith(MockitoJUnitRunner.class)
public class LionTests {

    @Mock
    Feline feline;


    @Test
    public void getKittensTest() throws Exception {
        Lion lion = new Lion("Самец", feline);
        Mockito.when(lion.getKittens()).thenReturn(1); //то есть это не подходит?
        lion.getKittens();
        Mockito.verify(feline, Mockito.times(1)).getKittens();
    }

    @Test
    public void getFoodTest() throws Exception {
        Lion lion = new Lion("Самец", feline);
        lion.getFood();
        Mockito.verify(feline, Mockito.times(1)).getFood("Хищник");
    }

    @Test
    public void sexExceptionTest() throws Exception {
        try {
            Lion lion = new Lion("Мужской", feline);
            Assert.fail("Ожидалось исключение, но его не было");
        } catch (Exception exception) {
            String expectedMessage = "Используйте допустимые значения пола животного - самец или самка";
            assertEquals("Ожидалось другое сообщение", expectedMessage, exception.getMessage());
        }
    }
}