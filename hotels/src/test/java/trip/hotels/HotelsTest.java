package trip.hotels;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HotelsTest {
    @Test
    void threeNights() throws InterruptedException {
        Thread.sleep(10_000); // Slow on purpose, like the tests in a bigger app.
        assertEquals(270, Hotels.price(3));
    }
}
