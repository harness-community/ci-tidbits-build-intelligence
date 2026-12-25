package trip.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TripTest {
    @Test
    void costsMoreThanTheFlights() throws InterruptedException {
        Thread.sleep(10_000); // Slow on purpose, like the tests in a bigger app.
        assertTrue(Trip.price(2, 3, 2) > 400);
    }
}
