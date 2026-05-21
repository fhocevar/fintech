package com.fintech.payments.domain.repository;
import com.fintech.payments.domain.model.LedgerEntry;import java.util.*;
public interface LedgerRepository{LedgerEntry save(LedgerEntry entry);List<LedgerEntry> findByTransactionId(UUID transactionId);List<LedgerEntry> findByAccountId(UUID accountId);}
