package com.example.mcp.server;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import java.io.File;
import java.util.List;
import java.util.Map;

@Service
public class DatabaseService {

    private final List<Map<String, String>> databases;

    public DatabaseService() throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        File file = new File("src/main/resources/databases.json");
        databases = mapper.readValue(file, new TypeReference<>() {});
    }

    public List<Map<String, String>> listDatabases() {
        return databases;
    }

    public String findDatabase(String name) {
        return databases.stream()
                .filter(db -> db.get("name").equalsIgnoreCase(name))
                .map(db -> db.get("name") + " (" + db.get("type") + ", " + db.get("size") + ")")
                .findFirst()
                .orElse("Database not found");
    }
}
