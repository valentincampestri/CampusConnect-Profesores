package com.campusconnect.teachersportal.application.canteen.ports.in;

import java.util.List;
import java.util.Map;

public interface iCanteenQuery {
    List<Map<String, Object>> getReservations(String docenteId);
}
