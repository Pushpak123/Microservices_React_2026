package com.example.demo.spring_profiles_demo.dto;

public record MailResponse(
        String approach,
        String activeEnvironment,
        String mailServerUrl,
        String supportEmail,
        boolean sendRealEmails,
        String toEmail,
        String subject,
        String message
) {
}
