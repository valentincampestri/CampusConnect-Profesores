package com.campusconnect.teachersportal.application.account.ports.in;

import java.math.BigDecimal;

public interface iAccountQuery {
    BigDecimal getAccountBalance(String docenteId);
}
