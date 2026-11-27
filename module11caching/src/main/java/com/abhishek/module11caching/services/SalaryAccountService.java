package com.abhishek.module11caching.services;

import com.abhishek.module11caching.entities.Employee;
import com.abhishek.module11caching.entities.SalaryAccount;

public interface SalaryAccountService {
    void createAccount(Employee employee);

    SalaryAccount incrementBalance(Long accountId);
}
