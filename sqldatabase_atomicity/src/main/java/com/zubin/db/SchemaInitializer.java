package com.zubin.db;

import com.zubin.model.Post;
import com.zubin.model.User;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class SchemaInitializer {
    private static final String CREATE_USERS_TABLE = String.format("""
                CREATE TABLE IF NOT EXISTS users (
                    %s SERIAL PRIMARY KEY,
                    %s VARCHAR(100) NOT NULL,
                    %s INT NOT NULL DEFAULT 0
                );
            """, User.COL_ID, User.COL_USERNAME, User.COL_POSTCOUNT);

    private static final String CREATE_POSTS_TABLE = String.format("""
                        CREATE TABLE IF NOT EXISTS posts (
                            %s SERIAL PRIMARY KEY,
                            %s INT NOT NULL,
                            %s TEXT NOT NULL,
                            %s TIMESTAMP NOT NULL DEFAULT NOW(),
                            CONSTRAINT fk_posts_user
                                FOREIGN KEY (%s)
                                REFERENCES users(%s)
                                ON DELETE CASCADE
                        );
                    """, Post.COL_ID, Post.COL_USER_ID, Post.COL_CONTENT, Post.COL_CREATED_AT,
            Post.COL_USER_ID, User.COL_ID);

    public static void initialize() {
        try (Connection conn = ConnectionFactory.getConnection(); Statement stmt = conn.createStatement()) {
//            stmt.execute("DROP TABLE IF EXISTS posts CASCADE;");
//            stmt.execute("DROP TABLE IF EXISTS users CASCADE;");

            stmt.execute(CREATE_USERS_TABLE);
            stmt.execute(CREATE_POSTS_TABLE);

            System.out.println("Database schema verified / created successfully.");

        } catch (SQLException e) {
            throw new RuntimeException("Failed to initialize schema: " + e.getMessage(), e);
        }
    }

}
