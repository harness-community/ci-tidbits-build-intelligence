package trip.cars;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CarsTest {
    @Test
    void twoDays() throws InterruptedException {
        Thread.sleep(10_000); // Slow on purpose, like the tests in a bigger app.
        assertEquals(80, Cars.price(2));
    }
}
