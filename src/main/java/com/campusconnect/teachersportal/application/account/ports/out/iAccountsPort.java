package com.campusconnect.teachersportal.application.account.ports.out;

import java.math.BigDecimal;

public interface iAccountsPort {
    BigDecimal getAccountBalance(String docenteId);
}
