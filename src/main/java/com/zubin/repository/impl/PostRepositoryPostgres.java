package com.zubin.repository.impl;

import com.zubin.model.Post;

import java.sql.*;
import java.time.LocalDateTime;

public class PostRepositoryPostgres {

    public Post createPost(Connection connection, long userId, String content) throws SQLException {
        String sql =  String.format("INSERT INTO posts (%s, %s) VALUES (?, ?) RETURNING *", Post.COL_USER_ID, Post.COL_CONTENT);
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setLong(1, userId);
            stmt.setString(2, content);

            try  (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToPost(rs);
                }
                throw new SQLException("Insert into post query executed but no rows returned by Postgresql");
            }
        }
    }

    private Post mapResultSetToPost(ResultSet resultSet) throws SQLException {
        Timestamp timestamp = resultSet.getTimestamp(Post.COL_CREATED_AT);
        // Convert the SQL Timestamp directly to a modern LocalDateTime
        LocalDateTime localDateTime = timestamp.toLocalDateTime();

        return new Post(
                resultSet.getLong(Post.COL_ID),
                resultSet.getLong(Post.COL_USER_ID),
                resultSet.getString(Post.COL_CONTENT),
                localDateTime
        );
    }
}
