package com.fulda.sahaj.demo.Reviews.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.fulda.sahaj.demo.Products.DTO.ProductDetailDTO;
import com.fulda.sahaj.demo.Products.Facades.ProductDetailFacade;
import com.fulda.sahaj.demo.Reviews.Models.Review;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Controller for handling review-related requests.
 * 
 * <p>This controller manages the creation and display of product reviews.
 * It handles both POST requests (traditional form submission) and WebSocket/STOMP
 * messages for real-time review submission. Reviews can be submitted via HTTP POST
 * or published as WebSocket messages, enabling live updates without page reloads.
 * 
 * @author Sahaj Bikram Malla
 * @since 1.0
 */
@Controller
public class ReviewController {

    @Autowired
    private ProductDetailFacade productDetailFacade;

    /**
     * Handles POST requests to submit a new review for a product.
     * Creates a Review instance with the current date and time, then
     * redirects back to the product detail page with the review added to the model.
     * 
     * @param model the Spring model to add attributes for the view
     * @param productId the identifier of the product being reviewed
     * @param productName the name of the product being reviewed
     * @param userName the name of the user submitting the review
     * @param reviewText the text content of the review
     * @return the name of the product detail template view
     */
    @PostMapping("/reviews")
    public String submitReview(
            Model model,
            @RequestParam Long productId,
            @RequestParam String productName,
            @RequestParam String userName,
            @RequestParam String reviewText) {
        
        // Create a Review instance with current date and time
        // Date format: yyyy-MM-dd HH:mm:ss
        LocalDateTime currentDate = LocalDateTime.now();
        Review review = new Review(productId, productName, userName, reviewText, currentDate);
        
        // Get product details to display on the page
        List<ProductDetailDTO> products = productDetailFacade.getProductDetailsById(productId);
        model.addAttribute("products", products);
        
        // Add the review to the model
        model.addAttribute("review", review);
        
        return "ProductDetailPage";
    }

    /**
     * Handles WebSocket/STOMP messages for review submission.
     * 
     * <p>This method listens to messages published to /shop/review (where /shop is
     * the application destination prefix). It sets the current date and time on the
     * received Review and broadcasts it to all subscribers of /topic/reviews.
     * 
     * <p>This enables real-time review updates without page reloads, allowing multiple
     * users to see reviews as they are submitted simultaneously from different clients.
     * 
     * @param review the Review object received via WebSocket/STOMP message
     * @return the Review object with date set, broadcasted to /topic/reviews
     */
    @MessageMapping("/review")
    @SendTo("/topic/reviews")
    public Review handleReviewMessage(Review review) {
        // Set the current date and time on the received review
        // Date format: yyyy-MM-dd HH:mm:ss
        review.setDate(LocalDateTime.now());
        // Return the review to be broadcasted to all subscribers of /topic/reviews
        return review;
    }
}
