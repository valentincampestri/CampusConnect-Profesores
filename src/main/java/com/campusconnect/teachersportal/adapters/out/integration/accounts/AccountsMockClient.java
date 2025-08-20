package com.campusconnect.teachersportal.adapters.out.integration.accounts;

import com.campusconnect.teachersportal.application.account.ports.out.iAccountsPort;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
@Profile("mock")
public class AccountsMockClient implements iAccountsPort {
    
    @Override
    public BigDecimal getAccountBalance(String docenteId) {
        // Mock implementation - return sample account balance
        return new BigDecimal("2500.00");
    }
}
