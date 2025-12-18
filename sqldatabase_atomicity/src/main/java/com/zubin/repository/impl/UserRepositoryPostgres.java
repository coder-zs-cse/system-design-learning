package com.zubin.repository.impl;

import com.zubin.exception.ResourceNotFoundException;
import com.zubin.model.User;
import com.zubin.repository.IUserRepository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

public class UserRepositoryPostgres implements IUserRepository {

    @Override
    public Optional<User> getUserByName(Connection connection, String username) throws SQLException {
        String sql = String.format("select * from users where %s=?",  User.COL_USERNAME);
        try (PreparedStatement stmt = connection.prepareStatement(sql)){
            stmt.setString(1, username);
            try (ResultSet rs = stmt.executeQuery()){
                if(rs.next()){
                    return Optional.of(mapResultSetToUser(rs));
                }
                else{
                    return Optional.empty();
                }
            }
        }
        // SQL Exception should be propagated since the service layer should know that SQL Exception has occured.
        // if we handle the exception ourself here, and give other information to service layer, then we are hiding the error
    }

    @Override
    public Optional<User> getUserById(Connection connection, long id) throws SQLException {
        String sql = String.format("select * from users where %s=?",  User.COL_ID);
        try (PreparedStatement stmt = connection.prepareStatement(sql)){
            stmt.setLong(1, id);
            try (ResultSet rs = stmt.executeQuery()){
                if(rs.next()){
                    return Optional.of(mapResultSetToUser(rs));
                }
                else{
                    return Optional.empty();
                }
            }
        }
        // SQL Exception should be propagated since the service layer should know that SQL Exception has occured.
        // if we handle the exception ourself here, and give other information to service layer, then we are hiding the error
    }

    @Override
    public User createUser(Connection connection, String userName) throws SQLException{
        String sql = String.format("INSERT INTO users (%s) values (?) RETURNING *", User.COL_USERNAME);
        try (PreparedStatement stmt = connection.prepareStatement(sql)){
            stmt.setString(1, userName);
            try (ResultSet rs = stmt.executeQuery()){
                if(rs.next()){
                    return mapResultSetToUser(rs);
                }
                else{
                    // we threw an exception because everything is fine but returning no rows by db is unexpected
                    throw new SQLException("Create user query executed but no rows returned");
                }
            }
        }
    }

    @Override
    public int incrementPostCount(Connection connection, long id) throws SQLException{
        String sql = String.format("UPDATE users SET %s = %s + 1 WHERE %s = ?", User.COL_POSTCOUNT, User.COL_POSTCOUNT, User.COL_ID);
        try (PreparedStatement stmt = connection.prepareStatement(sql)){
            stmt.setLong(1, id);

            int rowsAffected = stmt.executeUpdate();
            // Return the count - let SERVICE decide if 0 is an error
            return rowsAffected;
        }
    }

    private User mapResultSetToUser(ResultSet rs) throws SQLException {
        return new User(
                rs.getLong(User.COL_ID),
                rs.getString(User.COL_USERNAME),
                rs.getInt(User.COL_POSTCOUNT)
        );
    }

}