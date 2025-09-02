package com.example.mcp.server;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.*;
import org.springframework.web.socket.handler.TextWebSocketHandler;

import java.util.HashMap;
import java.util.Map;

@Component
public class McpServer extends TextWebSocketHandler {

    private final ObjectMapper mapper = new ObjectMapper();

    @Autowired
    private DatabaseService databaseService;

    @Override
    public void afterConnectionEstablished(WebSocketSession session) {
        System.out.println("MCP Server: Client connected.");
    }

    @Override
    protected void handleTextMessage(WebSocketSession session, TextMessage message) throws Exception {
        Map<String, Object> request = mapper.readValue(message.getPayload(), Map.class);
        String method = (String) request.get("method");

        Map<String, Object> response = new HashMap<>();
        response.put("id", request.get("id"));

        if ("listDatabases".equals(method)) {
            response.put("result", databaseService.listDatabases());
        } else if ("findDatabase".equals(method)) {
            String name = (String) ((Map<String, Object>) request.get("params")).get("name");
            response.put("result", databaseService.findDatabase(name));
        } else {
            response.put("error", "Unknown method: " + method);
        }

        session.sendMessage(new TextMessage(mapper.writeValueAsString(response)));
    }
}
