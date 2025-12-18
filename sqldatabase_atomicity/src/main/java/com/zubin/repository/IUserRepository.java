package com.zubin.repository;

import com.zubin.model.User;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Optional;

public interface IUserRepository {

    Optional<User> getUserByName(Connection connection, String username) throws SQLException;

    Optional<User> getUserById(Connection connection, long id) throws SQLException;

    User createUser(Connection connection, String userName) throws SQLException;

    int incrementPostCount(Connection connection, long id) throws SQLException;
}
