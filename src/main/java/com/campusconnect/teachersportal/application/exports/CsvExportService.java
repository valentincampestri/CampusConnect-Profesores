package com.campusconnect.teachersportal.application.exports;

import com.campusconnect.teachersportal.application.exports.ports.in.iCsvExportUseCase;
import com.campusconnect.teachersportal.application.canteen.ports.out.iCanteenPort;
import com.campusconnect.teachersportal.application.store.ports.out.iStorePort;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Service
public class CsvExportService implements iCsvExportUseCase {
    
    private final iCanteenPort canteenPort;
    private final iStorePort storePort;
    
    public CsvExportService(iCanteenPort canteenPort, iStorePort storePort) {
        this.canteenPort = canteenPort;
        this.storePort = storePort;
    }
    
    @Override
    public ResponseEntity<String> exportCanteenReservations(String docenteId) {
        String csvData = canteenPort.getReservationsCsv(docenteId);
        
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.parseMediaType("text/csv; charset=UTF-8"));
        headers.setContentDispositionFormData("attachment", 
            "canteen_reservations_" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss")) + ".csv");
        
        return ResponseEntity.ok()
            .headers(headers)
            .body(csvData);
    }
    
    @Override
    public ResponseEntity<String> exportStoreOrders(String docenteId) {
        String csvData = storePort.getOrdersCsv(docenteId);
        
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.parseMediaType("text/csv; charset=UTF-8"));
        headers.setContentDispositionFormData("attachment", 
            "store_orders_" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss")) + ".csv");
        
        return ResponseEntity.ok()
            .headers(headers)
            .body(csvData);
    }
}
