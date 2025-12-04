package com.zubin.service;

import com.zubin.db.ConnectionFactory;
import com.zubin.exception.DataAccessException;
import com.zubin.exception.ResourceNotFoundException;
import com.zubin.model.Post;
import com.zubin.model.User;
import com.zubin.repository.impl.PostRepositoryPostgres;
import com.zubin.repository.impl.UserRepositoryPostgres;

import java.sql.Connection;
import java.sql.SQLException;

public class PostService {

    private final UserRepositoryPostgres userRepositoryPostgres;
    private final PostRepositoryPostgres postRepositoryPostgres;

    public PostService() {
        this.userRepositoryPostgres = new UserRepositoryPostgres();
        this.postRepositoryPostgres = new PostRepositoryPostgres();
    }

    public Post CreatePostForUser(long userId, String content) throws Exception {
        Connection connection = null;
        try {
            connection = ConnectionFactory.getConnection();
            connection.setAutoCommit(false);

            Post currentPost = postRepositoryPostgres.createPost(connection, userId, content);
//            Thread.sleep(30000);
            // if (true) throw new Exception("Catastrophic failure");
            int incrementPostCountUser = userRepositoryPostgres.incrementPostCount(connection, userId);

            if (incrementPostCountUser > 0) {
                connection.commit();
                return currentPost;
            }
            else{
                throw new ResourceNotFoundException("User", userId);
            }
        }
//        catch (InterruptedException e) {
//            rollbackQuietly(connection);
//            throw new DataAccessException("Sleep timer interrupted", e);
//        }
        catch (SQLException e) {
            rollbackQuietly(connection);
            throw new DataAccessException("Unable to create post", e);
        }
        finally {
            closeQuietly(connection); // if connection is not rolled back and connection is closed. then postgresql will auto commit
        }
    }

    private void closeQuietly(Connection connection){
        if (connection != null) {
            try {
                connection.setAutoCommit(true);
                connection.close();
            } catch (SQLException e) {
                System.err.println("Failed to close connection: " + e.getMessage());
            }
        }
    }

    private void rollbackQuietly(Connection connection){
        if (connection != null) {
            try {
                connection.rollback();
                System.out.println("Transaction rolled back");
            } catch (SQLException e) {
                System.err.println("Failed to rollback: " + e.getMessage());
            }
        }
    }
}
