package com.busbooking.backend.config;

import com.busbooking.backend.model.Bus;
import com.busbooking.backend.repository.BusRepository;
import java.util.List;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * Seeds a few demo buses on first start so a fresh database is not empty.
 * Idempotent: it does nothing when the bus table already has rows.
 */
@Component
public class DataSeeder implements CommandLineRunner {

    private final BusRepository busRepository;

    public DataSeeder(BusRepository busRepository) {
        this.busRepository = busRepository;
    }

    @Override
    public void run(String... args) {
        if (busRepository.count() > 0) {
            return;
        }
        busRepository.saveAll(List.of(
            bus("Demo Express 1", "Hyderabad", "Bangalore", 899.0),
            bus("Demo Express 2", "Hyderabad", "Chennai", 999.0),
            bus("Demo Express 3", "Bangalore", "Chennai", 699.0),
            bus("Demo Express 4", "Hyderabad", "Vijayawada", 549.0),
            bus("Demo Express 5", "Chennai", "Coimbatore", 649.0)
        ));
    }

    private Bus bus(String name, String fromCity, String toCity, double price) {
        Bus bus = new Bus();
        bus.setName(name);
        bus.setFromCity(fromCity);
        bus.setToCity(toCity);
        bus.setPrice(price);
        return bus;
    }
}
