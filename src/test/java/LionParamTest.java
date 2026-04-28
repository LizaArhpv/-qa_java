import com.example.Feline;
import com.example.Lion;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import static org.junit.Assert.assertEquals;

@RunWith(Parameterized.class)
public class LionParamTest {

    private final String sex;
    private final boolean hasMane;

    public LionParamTest(String sex, boolean hasMane) {
        this.sex = sex;
        this.hasMane = hasMane;
    }

    Feline feline;

    @Parameterized.Parameters(name = "Пол: {0}. Грива: {1}")
    public static Object[][] getParams() {
        return new Object[][] {
                {"Самка", false},
                {"Самец", true},
        };
    }

    @Test
    public void haveManeTest() throws Exception {
        Lion lion = new Lion(sex, feline);
        assertEquals("Что-то не так с гривой", hasMane, lion.doesHaveMane());
    }
}