package com.zubin.repository;

import com.zubin.model.Post;

import java.sql.Connection;
import java.sql.SQLException;

public interface IPostRepository {

    public Post createPost(Connection connection, String userName, String content) throws SQLException;
}
