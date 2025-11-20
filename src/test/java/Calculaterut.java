import com.example.Calculator;
import org.junit.Assert;
import org.junit.Test;

public class Calculaterut {

    @Test
    public void testAdd() {
        Calculator c = new Calculator();
        Assert.assertEquals(5, c.add(2, 3));
    }

    @Test
    public void testMultiply() {
        Calculator c = new Calculator();
        Assert.assertEquals(6, c.multiply(2, 3));
    }
}
