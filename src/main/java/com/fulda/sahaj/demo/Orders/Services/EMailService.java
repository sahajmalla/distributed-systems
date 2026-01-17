package com.fulda.sahaj.demo.Orders.Services;

import org.springframework.stereotype.Service;

import java.util.logging.Logger;

/**
 * Service for handling email-related operations.
 * 
 * <p>This service provides methods for sending confirmation emails.
 * Currently, it simulates email sending by logging to the console.
 * 
 * @author Sahaj Bikram Malla
 * @since 1.0
 */
@Service
public class EMailService {

    private static final Logger logger = Logger.getLogger(EMailService.class.getName());

    /**
     * Sends a confirmation email to the user.
     * Currently simulates sending by logging to the console.
     * 
     * @param userId the identifier of the user to send the email to
     */
    public void sendEMail(String userId) {
        logger.info("Email sent to user with ID: " + userId);
    }
}
