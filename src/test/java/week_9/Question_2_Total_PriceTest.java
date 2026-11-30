package week_9;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static week_9.Question_2_Total_Price.calculateTotalPrice;

public class Question_2_Total_PriceTest {

    @Test
    public void testCalculateTotalPrice() {

        // TODO Arrange - create two variables, one with an example price
        //  and one with an example quantity
        int price = 10;
        int quantity = 3;

        // TODO Action - call the calculateTotalPrice with the example data
        //  and store the result
        int totalPrice = calculateTotalPrice(price, quantity);

        // TODO Assert - calculate the expected total price with a calculator
        //  use assertEquals to check that the expected total is the same
        //  as the result received from calling the method
        int expectedTotal = 30;
        assertEquals(expectedTotal, totalPrice);

    }
}
