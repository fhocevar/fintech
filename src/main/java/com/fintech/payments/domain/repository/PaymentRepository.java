package com.fintech.payments.domain.repository;
import com.fintech.payments.domain.model.Payment;import java.util.*;
public interface PaymentRepository{Payment save(Payment payment);Optional<Payment> findById(UUID id);}
