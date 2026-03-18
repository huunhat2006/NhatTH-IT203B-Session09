package com.traffic;
import com.traffic.engine.IntersectionManager;
import com.traffic.entity.Vehicle;
import org.junit.jupiter.api.Test;

import java.util.concurrent.*;

import static org.junit.jupiter.api.Assertions.*;

class IntersectionManagerTest {
    @Test
    void testSingleVehicle() {
        IntersectionManager manager = new IntersectionManager();
        Vehicle v = new Vehicle("V1");
        manager.enterIntersection(v);
        assertEquals(1, manager.getTotalPassedVehicles());
    }
    @Test
    void test100VehiclesConcurrency() throws InterruptedException {
        int numberOfVehicles = 100;
        IntersectionManager manager = new IntersectionManager();
        ExecutorService executor = Executors.newFixedThreadPool(20);
        CountDownLatch latch = new CountDownLatch(numberOfVehicles);
        for (int i = 0; i < numberOfVehicles; i++) {
            int id = i;
            executor.submit(() -> {
                try {
                    Vehicle v = new Vehicle("V" + id);
                    manager.enterIntersection(v);
                } catch (Exception e) {
                    fail("Error: " + e.getMessage());
                } finally {
                    latch.countDown();
                }
            });
        }
        latch.await();
        executor.shutdown();
        assertEquals(numberOfVehicles, manager.getTotalPassedVehicles());
    }
    @Test
    void testMultipleRuns() throws InterruptedException {
        for (int i = 0; i < 5; i++) {
            test100VehiclesConcurrency();
        }
    }
}