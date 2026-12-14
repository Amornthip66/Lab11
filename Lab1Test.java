import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.Test;
import org.junit.jupiter.api.DisplayName;

public class Lab1Test {
      @Test
      @DisplayName("TC05: ทดสอบคำณวนหาBMI ในกรณีเกณฑ์ปกติ")
      public void test05() {
            Lab1 lab1 = new Lab1();
            double weight = 70.0;
            double height = 170.0;
            double actualBMI = Lab1.calculateBMI(weight, height);
            String actualCategory = Lab1.getBMICategory(actualBMI);
            assertEquals(20.0, actualBMI, 0.01);
            assertEquals("Normal weight", actualCategory);

      }
}
