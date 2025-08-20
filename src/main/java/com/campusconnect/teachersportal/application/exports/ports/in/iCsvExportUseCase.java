package com.campusconnect.teachersportal.application.exports.ports.in;

import org.springframework.http.ResponseEntity;

public interface iCsvExportUseCase {
    ResponseEntity<String> exportCanteenReservations(String docenteId);
    ResponseEntity<String> exportStoreOrders(String docenteId);
}
