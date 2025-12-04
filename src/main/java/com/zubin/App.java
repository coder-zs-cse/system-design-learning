package com.zubin;

import com.zubin.db.SchemaInitializer;
import com.zubin.exception.DataAccessException;
import com.zubin.exception.ResourceNotFoundException;
import com.zubin.exception.ValidationException;
import com.zubin.model.Post;
import com.zubin.model.User;
import com.zubin.service.PostService;
import com.zubin.service.UserService;

public class App {
    public static void main(String[] args) {
        // First ensure schema exists

        PostService postService = new PostService();
        UserService userService = new UserService();

        try {
            SchemaInitializer.initialize();
            String userName = "Priyanshu";
            User myUser = userService.getOrCreateUser(userName);

            String postContent = "Catastrophic failure ";
            Post p = postService.CreatePostForUser(myUser.getId(), postContent);
            System.out.println("Created post: " + p);

            myUser = userService.getOrCreateUser(userName);
            System.out.println("User after posting: " + myUser);

            System.out.println(p);
        } catch (ValidationException e) {
            System.err.println("Validation error: " + e.getMessage());
        } catch (ResourceNotFoundException e) {
            System.err.println("Resource not found error: " + e.getMessage());
        } catch (DataAccessException e) {
            System.err.println("Database error: " + e.getMessage());
            e.printStackTrace();
        }
        catch (Exception e) {
            System.err.println(e);
            e.printStackTrace();
        }
    }
}

