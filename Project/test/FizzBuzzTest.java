import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class FizzBuzzTest {
    FizzBuzz fb = new FizzBuzz();
    @Test void normalNumber() { assertEquals("1", fb.convert(1)); }
    @Test void multipleOf3()  { assertEquals("Fizz", fb.convert(3)); }
    @Test void multipleOf5()  { assertEquals("Buzz", fb.convert(5)); }
    @Test void multipleOf15() { assertEquals("FizzBuzz", fb.convert(15)); }
    @Test void lastNumber()   { assertEquals("Buzz", fb.convert(100)); }
}
