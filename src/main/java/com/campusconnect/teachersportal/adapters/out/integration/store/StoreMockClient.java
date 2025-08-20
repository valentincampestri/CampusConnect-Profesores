package com.campusconnect.teachersportal.adapters.out.integration.store;

import com.campusconnect.teachersportal.application.store.ports.out.iStorePort;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
@Profile("mock")
public class StoreMockClient implements iStorePort {
    
    @Override
    public List<Map<String, Object>> getOrders(String docenteId) {
        // Mock implementation - return sample store orders
        return List.of(
            Map.of(
                "orderId", "STO001",
                "fecha", "2024-01-15",
                "items", List.of("Cuaderno", "Bolígrafos"),
                "total", 12.00
            ),
            Map.of(
                "orderId", "STO002",
                "fecha", "2024-01-18",
                "items", List.of("Marcadores", "Papel"),
                "total", 18.50
            )
        );
    }
    
    @Override
    public String getOrdersCsv(String docenteId) {
        // Mock CSV export
        return "Order ID,Date,Items,Total\n" +
               "STO001,2024-01-15,\"Cuaderno, Bolígrafos\",12.00\n" +
               "STO002,2024-01-18,\"Marcadores, Papel\",18.50\n";
    }
}
