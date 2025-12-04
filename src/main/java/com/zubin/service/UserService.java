package com.zubin.service;

import com.zubin.db.ConnectionFactory;
import com.zubin.exception.DataAccessException;
import com.zubin.exception.ValidationException;
import com.zubin.model.User;
import com.zubin.repository.impl.UserRepositoryPostgres;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Optional;

public class UserService {

    private UserRepositoryPostgres userRepositoryPostgres;

    public UserService(){
        userRepositoryPostgres = new UserRepositoryPostgres();
    }

    public User getOrCreateUser(String userName) throws DataAccessException {
        Connection connection = null;
        try {
            validateUserName(userName);

            connection = ConnectionFactory.getConnection();
            connection.setAutoCommit(false);

            Optional<User> user = userRepositoryPostgres.getUserByName(connection, userName);
            if (user.isPresent()) {
                return user.get();
            }
            else{
                User newUser = userRepositoryPostgres.createUser(connection, userName);
                connection.commit();
                System.out.println("Created new user: " + newUser);
                return newUser;
            }
        } catch (SQLException e) {
            rollbackQuietly(connection);
            throw new DataAccessException("Failed to get or create user: " + userName, e);
        }
        catch (ValidationException e) {
            rollbackQuietly(connection);
            throw e;
        }
        finally {
            closeQuietly(connection);
        }
    }


    /**
     * Validate user name.
     */
    private void validateUserName(String userName) {
        if (userName == null || userName.trim().isEmpty()) {
            throw new ValidationException("User name cannot be empty");
        }

        if (userName.length() < 3) {
            throw new ValidationException("name", userName, "must be at least 3 characters");
        }

        if (userName.length() > 50) {
            throw new ValidationException("name", userName, "must not exceed 50 characters");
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
