import org.junit.jupiter.api.Assertions;
import org.mossimo.Main;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    @DisplayName("sum of bound 10: 3 + 6 + 9 = 18")
    void testSum() {
        int lowerBound = 7;
        int upperBound = 3;
        int expected = 18;
        int actual = Main.sum(lowerBound, upperBound);

        Assertions.assertEquals(expected, actual);
    }

    // -------- CountVowels --------
    @Test
    @DisplayName("countVowels: hello -> 2")
    void testCountVowels() {
        String str = "hello";
        int expected = 2;
        int actual = Main.countVowels(str);

        Assertions.assertEquals(expected, actual);
    }

    @Test
    @DisplayName("countVowels: hello -> 2")
    void testCountVowels2() {
        String str = "hello";
        int expected = 2;
        int actual = Main.countVowels(str);

        Assertions.assertEquals(expected, actual);
    }

    @Test
    @DisplayName("countVowels: \"\" -> 0")
    void testCountVowels3() {
        String str = "";
        int expected = 0;
        int actual = Main.countVowels(str);

        Assertions.assertEquals(expected, actual);
    }

    @Test
    @DisplayName("countVowels: null -> 0")
    void testCountVowels4 () {
        String str = null;
        int expected = 0;
        int actual = Main.countVowels(str);

        Assertions.assertEquals(expected, actual);

    }
}
