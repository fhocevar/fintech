package com.fintech.payments.application.dto;
import com.fintech.payments.domain.model.Payment;import java.math.BigDecimal;import java.time.LocalDateTime;import java.util.UUID;
public record PaymentResponse(UUID id,String payerDocument,String receiverDocument,BigDecimal amount,String currency,String status,LocalDateTime createdAt){public static PaymentResponse fromDomain(Payment p){return new PaymentResponse(p.getId(),p.getPayerDocument(),p.getReceiverDocument(),p.getMoney().amount(),p.getMoney().currency().getCurrencyCode(),p.getStatus().name(),p.getCreatedAt());}}
