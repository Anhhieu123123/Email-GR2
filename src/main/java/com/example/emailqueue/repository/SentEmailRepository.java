package com.example.emailqueue.repository;

import com.example.emailqueue.entity.SentEmail;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SentEmailRepository extends JpaRepository<SentEmail, Long> {
}
