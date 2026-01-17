package com.fulda.sahaj.demo.Reviews.Models;

import java.time.LocalDateTime;

/**
 * Model class representing a Review for a product in the webshop system.
 * 
 * <p>This class models a product review with its basic attributes including product reference,
 * product name (duplicated for display purposes), user name, review text, and date.
 * The Review model serves as the data structure for storing and displaying product reviews.
 * 
 * <p><strong>Model Attributes:</strong>
 * <ul>
 *   <li>productId - Reference identifier to the product being reviewed</li>
 *   <li>productName - Duplicate product name for display purposes (denormalized for performance)</li>
 *   <li>userName - The name of the user who wrote the review</li>
 *   <li>reviewText - The text content of the review</li>
 *   <li>date - The date and time when the review was created</li>
 * </ul>
 * 
 * @author Sahaj Bikram Malla
 * @since 1.0
 */
public class Review {
    /**
     * Reference identifier to the product being reviewed.
     * This links the review to a specific product in the system.
     */
    private Long productId;
    
    /**
     * Duplicate product name for display purposes.
     * This is denormalized data to avoid joins when displaying reviews,
     * allowing for better performance in read operations.
     */
    private String productName;
    
    /**
     * The name of the user who wrote the review.
     * This identifies the author of the review.
     */
    private String userName;
    
    /**
     * The text content of the review.
     * This contains the actual review text written by the user.
     */
    private String reviewText;
    
    /**
     * The date and time when the review was created.
     * Stored as LocalDateTime to represent both date and time information.
     */
    private LocalDateTime date;

    /**
     * Default constructor required for JSON deserialization and object creation.
     */
    public Review() {
        // Default constructor for JSON deserialization
    }

    /**
     * Constructs a new Review with all attributes specified.
     * 
     * @param productId the reference identifier to the product being reviewed
     * @param productName the duplicate product name for display purposes
     * @param userName the name of the user who wrote the review
     * @param reviewText the text content of the review
     * @param date the date and time when the review was created
     */
    public Review(Long productId, String productName, String userName, String reviewText, LocalDateTime date) {
        this.productId = productId;
        this.productName = productName;
        this.userName = userName;
        this.reviewText = reviewText;
        this.date = date;
    }

    /**
     * Gets the reference identifier to the product being reviewed.
     * 
     * @return the product identifier, or null if not set
     */
    public Long getProductId() {
        return productId;
    }

    /**
     * Sets the reference identifier to the product being reviewed.
     * 
     * @param productId the product identifier to set
     */
    public void setProductId(Long productId) {
        this.productId = productId;
    }

    /**
     * Gets the duplicate product name for display purposes.
     * 
     * @return the product name displayed with the review
     */
    public String getProductName() {
        return productName;
    }

    /**
     * Sets the duplicate product name for display purposes.
     * 
     * @param productName the product name to set
     */
    public void setProductName(String productName) {
        this.productName = productName;
    }

    /**
     * Gets the name of the user who wrote the review.
     * 
     * @return the user name who authored the review
     */
    public String getUserName() {
        return userName;
    }

    /**
     * Sets the name of the user who wrote the review.
     * 
     * @param userName the user name to set
     */
    public void setUserName(String userName) {
        this.userName = userName;
    }

    /**
     * Gets the text content of the review.
     * 
     * @return the review text content
     */
    public String getReviewText() {
        return reviewText;
    }

    /**
     * Sets the text content of the review.
     * 
     * @param reviewText the review text to set
     */
    public void setReviewText(String reviewText) {
        this.reviewText = reviewText;
    }

    /**
     * Gets the date and time when the review was created.
     * 
     * @return the review creation date and time as LocalDateTime
     */
    public LocalDateTime getDate() {
        return date;
    }

    /**
     * Sets the date and time when the review was created.
     * 
     * @param date the review creation date and time to set
     */
    public void setDate(LocalDateTime date) {
        this.date = date;
    }
}
