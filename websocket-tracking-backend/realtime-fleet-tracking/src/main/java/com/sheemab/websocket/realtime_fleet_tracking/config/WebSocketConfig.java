package com.sheemab.websocket.realtime_fleet_tracking.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

    @Override
    public void configureMessageBroker(MessageBrokerRegistry config) {
        ///topic = broadcast to many people  /queue = private message to one client
        /*
        We can create unlimited topics, for example:
             /topic/drivers
             /topic/ride/123
             /topic/city/delhi
         */
        config.enableSimpleBroker("/topic", "/queue"); // queue for private messages
        config.setApplicationDestinationPrefixes("/app"); //Prefix for messages bound for @MessageMapping handlers
    }


    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        registry.addEndpoint("/ws")
                .setAllowedOriginPatterns("*")
                .withSockJS(); // // SockJS fallback for browsers that don't support websockets
    }
}

