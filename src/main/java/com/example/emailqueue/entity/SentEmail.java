package com.example.emailqueue.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "sent_emails", schema = "t2404e")
public class SentEmail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String recipient;

    private String subject;

    @Column(columnDefinition = "TEXT")
    private String body;

    /**
     * Lưu danh sách productId dạng "1,2,3" để trace lại
     */
    private String productIds;

    private Long templateId;

    @Enumerated(EnumType.STRING)
    private EmailStatus status;

    private String errorMessage;

    private LocalDateTime createdAt = LocalDateTime.now();
    private LocalDateTime sentAt;

    public SentEmail() {
    }

    public SentEmail(String recipient, String subject, String body,
                     String productIds, Long templateId, EmailStatus status,
                     String errorMessage, LocalDateTime sentAt) {
        this.recipient = recipient;
        this.subject = subject;
        this.body = body;
        this.productIds = productIds;
        this.templateId = templateId;
        this.status = status;
        this.errorMessage = errorMessage;
        this.sentAt = sentAt;
        this.createdAt = LocalDateTime.now();
    }

    // getters & setters

    public Long getId() {
        return id;
    }

    public String getRecipient() {
        return recipient;
    }

    public void setRecipient(String recipient) {
        this.recipient = recipient;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getBody() {
        return body;
    }

    public void setBody(String body) {
        this.body = body;
    }

    public String getProductIds() {
        return productIds;
    }

    public void setProductIds(String productIds) {
        this.productIds = productIds;
    }

    public Long getTemplateId() {
        return templateId;
    }

    public void setTemplateId(Long templateId) {
        this.templateId = templateId;
    }

    public EmailStatus getStatus() {
        return status;
    }

    public void setStatus(EmailStatus status) {
        this.status = status;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getSentAt() {
        return sentAt;
    }

    public void setSentAt(LocalDateTime sentAt) {
        this.sentAt = sentAt;
    }
}
