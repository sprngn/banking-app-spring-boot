package com.codewithspg.banking_app.repositories;

import com.codewithspg.banking_app.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account, Long> {

}
