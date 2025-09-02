package com.example.mcp.server;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.socket.config.annotation.*;

@Configuration
@EnableWebSocket
public class WebSocketConfig implements WebSocketConfigurer {

    private final McpServer mcpServer;

    public WebSocketConfig(McpServer mcpServer) {
        this.mcpServer = mcpServer;
    }

    @Override
    public void registerWebSocketHandlers(WebSocketHandlerRegistry registry) {
        registry.addHandler(mcpServer, "/mcp").setAllowedOrigins("*");
    }
}
