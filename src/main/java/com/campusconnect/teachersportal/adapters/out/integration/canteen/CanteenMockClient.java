package com.campusconnect.teachersportal.adapters.out.integration.canteen;

import com.campusconnect.teachersportal.application.canteen.ports.out.iCanteenPort;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
@Profile("mock")
public class CanteenMockClient implements iCanteenPort {
    
    @Override
    public List<Map<String, Object>> getReservations(String docenteId) {
        // Mock implementation - return sample canteen orders
        return List.of(
            Map.of(
                "orderId", "CAN001",
                "fecha", "2024-01-15",
                "items", List.of("Almuerzo completo", "Bebida"),
                "total", 15.50
            ),
            Map.of(
                "orderId", "CAN002",
                "fecha", "2024-01-16", 
                "items", List.of("Sandwich", "Café"),
                "total", 8.00
            )
        );
    }
    
    @Override
    public String getReservationsCsv(String docenteId) {
        // Mock CSV export
        return "Order ID,Date,Items,Total\n" +
               "CAN001,2024-01-15,\"Almuerzo completo, Bebida\",15.50\n" +
               "CAN002,2024-01-16,\"Sandwich, Café\",8.00\n";
    }
}
