package com.prepquest.config;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.Statement;
import java.io.BufferedReader;
import java.io.InputStreamReader;

@Component
@RequiredArgsConstructor
public class SchemaInitializer {
    
    private final DataSource dataSource;
    
    @EventListener(ApplicationReadyEvent.class)
    public void initializeSchema() {
        try {
            ensureUsersRoleColumnCompatible();

            // Only initialize schema if tables don't exist
            // (Hibernate will handle schema updates when ddl-auto=update)
            if (!tableExists("users")) {
                executeSqlScript();
                System.out.println("✓ Database schema initialized successfully");
            } else {
                System.out.println("✓ Database schema already exists");
            }
        } catch (Exception e) {
            System.err.println("⚠ Schema initialization skipped: " + e.getMessage());
        }
    }

    private void ensureUsersRoleColumnCompatible() {
        try (Connection conn = dataSource.getConnection();
             Statement stmt = conn.createStatement()) {
            // Ensure role column matches schema definition: VARCHAR(50)
            stmt.executeUpdate("ALTER TABLE users MODIFY COLUMN role VARCHAR(50) NOT NULL DEFAULT 'USER'");
            System.out.println("✓ Ensured users.role column is compatible");
        } catch (Exception e) {
            // Ignore when users table doesn't exist yet; schema.sql creation handles first boot.
        }
    }
    
    private boolean tableExists(String tableName) {
        try (Connection conn = dataSource.getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.executeQuery("SELECT 1 FROM " + tableName + " LIMIT 1");
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    private void executeSqlScript() throws Exception {
        try (Connection conn = dataSource.getConnection();
             BufferedReader reader = new BufferedReader(
                 new InputStreamReader(
                     getClass().getClassLoader().getResourceAsStream("schema.sql")))) {
            
            StringBuilder sql = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty() && !line.startsWith("--")) {
                    sql.append(line).append("\n");
                    
                    if (sql.toString().endsWith(";\n")) {
                        executeSql(conn, sql.toString());
                        sql = new StringBuilder();
                    }
                }
            }
            
            if (sql.length() > 0) {
                executeSql(conn, sql.toString());
            }
        }
    }
    
    private void executeSql(Connection conn, String sql) throws Exception {
        try (Statement stmt = conn.createStatement()) {
            stmt.executeUpdate(sql);
        }
    }
}
