package com.campusconnect.teachersportal.application.store;

import com.campusconnect.teachersportal.application.store.ports.in.iStoreQuery;
import com.campusconnect.teachersportal.application.store.ports.out.iStorePort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class StoreService implements iStoreQuery {
    
    private final iStorePort storePort;
    
    public StoreService(iStorePort storePort) {
        this.storePort = storePort;
    }
    
    @Override
    public List<Map<String, Object>> getOrders(String docenteId) {
        return storePort.getOrders(docenteId);
    }
}
