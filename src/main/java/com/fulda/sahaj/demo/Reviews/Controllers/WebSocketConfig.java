package com.fulda.sahaj.demo.Reviews.Controllers;

import org.springframework.context.annotation.Configuration;
import org.springframework.lang.NonNull;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

/**
 * Configuration class for WebSocket and STOMP message broker setup.
 * 
 * <p>This configuration enables WebSocket support with STOMP protocol for real-time
 * communication. It configures the message broker for topic-based messaging and
 * registers STOMP endpoints that clients can connect to.
 * 
 * <p><strong>Configuration Details:</strong>
 * <ul>
 *   <li>Message Broker: Enabled for /topic destinations</li>
 *   <li>Application Destination Prefix: /shop (for incoming messages)</li>
 *   <li>STOMP Endpoint: /review-websocket (available at ws://localhost:8080/review-websocket)</li>
 * </ul>
 * 
 * @author Sahaj Bikram Malla
 * @since 1.0
 */
@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

    /**
     * Configures the message broker for STOMP messaging.
     * 
     * <p>Enables a simple in-memory message broker to carry messages back to the client
     * on destinations prefixed with "/topic". Also sets the application destination prefix
     * to "/shop" for incoming messages from clients.
     * 
     * @param config the MessageBrokerRegistry to configure
     */
    @Override
    public void configureMessageBroker(@NonNull MessageBrokerRegistry config) {
        // Enable a simple in-memory broker for /topic destinations
        config.enableSimpleBroker("/topic");
        // Set the application destination prefix for incoming messages
        config.setApplicationDestinationPrefixes("/shop");
    }

    /**
     * Registers STOMP endpoints that clients can connect to.
     * 
     * <p>Registers the "/review-websocket" endpoint which will be available at
     * ws://localhost:8080/review-websocket. Clients can use this endpoint to
     * establish WebSocket connections and subscribe to topics.
     * 
     * @param registry the StompEndpointRegistry to register endpoints with
     */
    @Override
    public void registerStompEndpoints(@NonNull StompEndpointRegistry registry) {
        // Register the STOMP endpoint at /review-websocket
        registry.addEndpoint("/review-websocket").withSockJS();
    }
}
