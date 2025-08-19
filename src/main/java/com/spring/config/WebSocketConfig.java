package com.spring.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.*;

@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        // Client যেখান থেকে connect করবে
        registry.addEndpoint("/ws-cv")
                .setAllowedOriginPatterns("*")
                .withSockJS();  // fallback support
    }

    @Override
    public void configureMessageBroker(MessageBrokerRegistry registry) {
        // Client কে কোথায় মেসেজ পাঠাবে সার্ভার
        registry.enableSimpleBroker("/topic");
        registry.setApplicationDestinationPrefixes("/app");
    }
}
