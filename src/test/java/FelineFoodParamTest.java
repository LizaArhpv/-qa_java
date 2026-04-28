import com.example.Feline;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import java.util.List;

import static org.junit.Assert.assertEquals;

@RunWith(Parameterized.class)
public class FelineFoodParamTest {
    private final String animalKind;
    private final List<String> answer;

    public FelineFoodParamTest(String animalKind, List answer) {
        this.animalKind = animalKind;
        this.answer = answer;
    }

    @Parameterized.Parameters(name = "Вид животного: {0}. Еда: {1}")
    public static Object[][] getData() {
        return new Object[][] {
                {"Травоядное", List.of("Трава", "Различные растения")},
                {"Хищник", List.of("Животные", "Птицы", "Рыба")}
        };
    }

    Feline feline = new Feline();

    @Test
    public void getFoodTest() throws Exception {
        assertEquals("Еда не соответствует виду животного", answer, feline.getFood(animalKind));
    }

}