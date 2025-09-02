package com.example.mcp.client;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.*;
import org.springframework.web.socket.client.standard.StandardWebSocketClient;

import jakarta.annotation.PostConstruct;
import java.util.HashMap;
import java.util.Map;

@Component
public class McpClient {

    private final ObjectMapper mapper = new ObjectMapper();

    @PostConstruct
    public void runClient() {
        StandardWebSocketClient client = new StandardWebSocketClient();

        client.doHandshake(new WebSocketHandler() {
            @Override
            public void afterConnectionEstablished(WebSocketSession session) throws Exception {
                System.out.println("MCP Client: Connected to server.");

                // List all databases
                Map<String, Object> listRequest = new HashMap<>();
                listRequest.put("id", 1);
                listRequest.put("method", "listDatabases");
                session.sendMessage(new TextMessage(mapper.writeValueAsString(listRequest)));

                // Find one database
                Map<String, Object> findRequest = new HashMap<>();
                findRequest.put("id", 2);
                findRequest.put("method", "findDatabase");

                Map<String, Object> params = new HashMap<>();
                params.put("name", "orders");
                findRequest.put("params", params);

                session.sendMessage(new TextMessage(mapper.writeValueAsString(findRequest)));
            }

            @Override
            public void handleMessage(WebSocketSession session, WebSocketMessage<?> message) throws Exception {
                System.out.println("MCP Client received: " + message.getPayload());
            }

            @Override
            public void handleTransportError(WebSocketSession session, Throwable exception) {
                exception.printStackTrace();
            }

            @Override
            public void afterConnectionClosed(WebSocketSession session, CloseStatus closeStatus) {
                System.out.println("MCP Client: Connection closed.");
            }

            @Override
            public boolean supportsPartialMessages() {
                return false;
            }
        }, "ws://localhost:8080/mcp");
    }
}
