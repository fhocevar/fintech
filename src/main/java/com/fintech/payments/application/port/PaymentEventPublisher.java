package com.fintech.payments.application.port; import java.util.UUID; public interface PaymentEventPublisher{void publishPaymentCreated(UUID paymentId);}
