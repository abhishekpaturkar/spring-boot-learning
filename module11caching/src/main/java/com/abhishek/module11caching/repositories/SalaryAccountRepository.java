package com.abhishek.module11caching.repositories;

import com.abhishek.module11caching.entities.SalaryAccount;
import org.springframework.data.repository.CrudRepository;

public interface SalaryAccountRepository extends CrudRepository<SalaryAccount, Long> {
}
