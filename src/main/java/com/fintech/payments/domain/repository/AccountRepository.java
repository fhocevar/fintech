package com.fintech.payments.domain.repository;
import com.fintech.payments.domain.model.Account;import java.util.*;
public interface AccountRepository{Account save(Account account);Optional<Account> findById(UUID id);Optional<Account> findByUserId(UUID userId);}
