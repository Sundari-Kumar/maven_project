import com.example.Calculator;
import org.junit.Assert;
import org.junit.Test;

public class CalculatorIT {

    @Test
    public void testDivide() {
        Calculator c = new Calculator();
        Assert.assertEquals(2, c.divide(10, 5));
    }

    @Test
    public void testSubtract() {
        Calculator c = new Calculator();
        Assert.assertEquals(1, c.subtract(3, 2));
    }
}
