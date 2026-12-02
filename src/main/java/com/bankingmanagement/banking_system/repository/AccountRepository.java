package com.bankingmanagement.banking_system.repository;

import com.bankingmanagement.banking_system.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account, Long> {

}

