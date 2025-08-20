package com.campusconnect.teachersportal.application.account;

import com.campusconnect.teachersportal.application.account.ports.in.iAccountQuery;
import com.campusconnect.teachersportal.application.account.ports.out.iAccountsPort;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class AccountService implements iAccountQuery {
    
    private final iAccountsPort accountsPort;
    
    public AccountService(iAccountsPort accountsPort) {
        this.accountsPort = accountsPort;
    }
    
    @Override
    public BigDecimal getAccountBalance(String docenteId) {
        return accountsPort.getAccountBalance(docenteId);
    }
}
