package com.example.emailqueue.controller;

import com.example.emailqueue.entity.EmailTemplate;
import com.example.emailqueue.entity.Product;
import com.example.emailqueue.repository.EmailTemplateRepository;
import com.example.emailqueue.repository.ProductRepository;
import com.example.emailqueue.service.EmailQueueService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/email")
public class EmailController {

    private final ProductRepository productRepository;
    private final EmailTemplateRepository emailTemplateRepository;
    private final EmailQueueService emailQueueService;

    public EmailController(ProductRepository productRepository,
                           EmailTemplateRepository emailTemplateRepository,
                           EmailQueueService emailQueueService) {
        this.productRepository = productRepository;
        this.emailTemplateRepository = emailTemplateRepository;
        this.emailQueueService = emailQueueService;
    }

    @GetMapping
    public String showForm(Model model) {
        List<Product> products = productRepository.findAll();
        List<EmailTemplate> templates = emailTemplateRepository.findByIsActiveTrue();
        model.addAttribute("products", products);
        model.addAttribute("templates", templates);
        model.addAttribute("emailRequest", new EmailRequest());
        return "email-form";
    }

    @PostMapping("/send")
    public String enqueueEmail(@ModelAttribute EmailRequest emailRequest, Model model) {
        emailQueueService.enqueueEmail(
                emailRequest.getRecipient(),
                emailRequest.getSubject(),
                emailRequest.getMessage(),
                emailRequest.getProductIds(),
                emailRequest.getTemplateId()
        );
        model.addAttribute("success", true);
        model.addAttribute("products", productRepository.findAll());
        model.addAttribute("templates", emailTemplateRepository.findByIsActiveTrue());
        model.addAttribute("emailRequest", new EmailRequest());
        return "email-form";
    }

    // API load template theo id để fill subject + message
    @GetMapping("/template/{id}")
    @ResponseBody
    public ResponseEntity<TemplateResponse> getTemplate(@PathVariable Long id) {
        return emailTemplateRepository.findById(id)
                .map(t -> ResponseEntity.ok(
                        new TemplateResponse(t.getId(), t.getSubject(), t.getMessage())
                ))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    public static class EmailRequest {
        private String recipient;
        private String subject;
        private String message;
        private List<Long> productIds;
        private Long templateId;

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

        public String getMessage() {
            return message;
        }

        public void setMessage(String message) {
            this.message = message;
        }

        public List<Long> getProductIds() {
            return productIds;
        }

        public void setProductIds(List<Long> productIds) {
            this.productIds = productIds;
        }

        public Long getTemplateId() {
            return templateId;
        }

        public void setTemplateId(Long templateId) {
            this.templateId = templateId;
        }
    }

    public static class TemplateResponse {
        private Long id;
        private String subject;
        private String message;

        public TemplateResponse(Long id, String subject, String message) {
            this.id = id;
            this.subject = subject;
            this.message = message;
        }

        public Long getId() {
            return id;
        }

        public String getSubject() {
            return subject;
        }

        public String getMessage() {
            return message;
        }
    }
}
