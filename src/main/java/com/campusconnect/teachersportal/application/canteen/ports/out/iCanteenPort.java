package com.campusconnect.teachersportal.application.canteen.ports.out;

import java.util.List;
import java.util.Map;

public interface iCanteenPort {
    List<Map<String, Object>> getReservations(String docenteId);
    String getReservationsCsv(String docenteId);
}
