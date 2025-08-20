package com.campusconnect.teachersportal.application.store.ports.out;

import java.util.List;
import java.util.Map;

public interface iStorePort {
    List<Map<String, Object>> getOrders(String docenteId);
    String getOrdersCsv(String docenteId);
}
