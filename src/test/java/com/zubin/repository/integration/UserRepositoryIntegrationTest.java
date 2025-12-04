package com.zubin.repository.integration;

import com.zubin.db.ConnectionFactory;
import com.zubin.db.SchemaInitializer;
import com.zubin.model.User;
import com.zubin.repository.impl.UserRepositoryPostgres;
import org.junit.jupiter.api.*;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class UserRepositoryIntegrationTest {
    public Connection connection;
    public UserRepositoryPostgres repository;

    @BeforeAll
    public void setupAll() throws SQLException{
        connection = ConnectionFactory.getConnection();
        repository = new UserRepositoryPostgres();
    }

    @BeforeEach
    public void setup() throws SQLException{
        try  (Statement statement = connection.createStatement()) {
            statement.execute("DROP TABLE IF EXISTS posts CASCADE;");
            statement.execute("DROP TABLE IF EXISTS users CASCADE;");
            SchemaInitializer.initialize();
        }
        connection.setAutoCommit(false);
    }

    @AfterEach
    public void tearDown() throws SQLException{
        connection.rollback();
    }

    @AfterAll
    public void tearDownAll() throws SQLException{
        connection.close();
    }

    @Test
    void TestCreateUser() throws SQLException{
        String userName = "Alice";

        User user = repository.createUser(connection,userName);

        assertNotNull(user);
        assertNotNull(user.getId());
        assertEquals(0, user.getPostCount());
        assertEquals(userName, user.getUsername());
        System.out.println("✅ Test passed! Created user: " + user);
    }

    @Test
    void TestIncrementPostCount() throws SQLException{
        String userName = "Alice";

        User user = repository.createUser(connection,userName);
        int usersAffected = repository.incrementPostCount(connection,user.getId());
        assertEquals(1, usersAffected, String.format("Post count incremented for %s users but 1 was expected", usersAffected));


        Optional<User> updatedUser = repository.getUserById(connection, user.getId());

        assertTrue(updatedUser.isPresent(), "User not found by id search query");
        assertEquals(user.getId(), updatedUser.get().getId(), "User id doesn't match");
        assertEquals(user.getPostCount() + 1, updatedUser.get().getPostCount(), "Post count not incremented");

        System.out.println("✅ Test passed! Post count incremented: " + updatedUser.get());
    }
}
