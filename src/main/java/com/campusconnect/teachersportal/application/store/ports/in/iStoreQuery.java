package com.campusconnect.teachersportal.application.store.ports.in;

import java.util.List;
import java.util.Map;

public interface iStoreQuery {
    List<Map<String, Object>> getOrders(String docenteId);
}
