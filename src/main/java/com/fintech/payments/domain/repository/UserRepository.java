package com.fintech.payments.domain.repository;
import com.fintech.payments.domain.model.User;import java.util.*;
public interface UserRepository{User save(User user);Optional<User> findById(UUID id);Optional<User> findByEmail(String email);boolean existsByEmail(String email);}
