package com.campusconnect.teachersportal.application.canteen;

import com.campusconnect.teachersportal.application.canteen.ports.in.iCanteenQuery;
import com.campusconnect.teachersportal.application.canteen.ports.out.iCanteenPort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class CanteenService implements iCanteenQuery {
    
    private final iCanteenPort canteenPort;
    
    public CanteenService(iCanteenPort canteenPort) {
        this.canteenPort = canteenPort;
    }
    
    @Override
    public List<Map<String, Object>> getReservations(String docenteId) {
        return canteenPort.getReservations(docenteId);
    }
}
