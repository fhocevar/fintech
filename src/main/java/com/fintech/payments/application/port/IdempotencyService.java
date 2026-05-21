package com.fintech.payments.application.port; public interface IdempotencyService{boolean exists(String key);void save(String key,String value);}
