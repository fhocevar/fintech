package com.fintech.payments.application.usecase;
import com.fintech.payments.application.dto.PaymentResponse;import com.fintech.payments.domain.repository.PaymentRepository;import org.springframework.stereotype.Service;import java.util.UUID;
@Service public class GetPaymentUseCase{private final PaymentRepository repo;public GetPaymentUseCase(PaymentRepository repo){this.repo=repo;} public PaymentResponse execute(UUID id){return repo.findById(id).map(PaymentResponse::fromDomain).orElseThrow(()->new IllegalArgumentException("Payment not found"));}}
