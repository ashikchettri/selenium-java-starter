package com.api.tests.users;

import com.api.framework.models.User;
import com.api.tests.base.BaseTest;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class UserApiTest extends BaseTest {

    private static final String USERS_ENDPOINT = "/users";

    @Test(description = "Verify GET all users returns 200 and non-empty list")
    public void testGetAllUsers() {
        logger.info("Test: Get all users");

        Response response = apiClient.get(USERS_ENDPOINT);

        assertThat(response.getStatusCode())
                .as("Status code should be 200")
                .isEqualTo(200);

        User[] users = response.as(User[].class);
        assertThat(users)
                .as("Users list should not be empty")
                .isNotEmpty();

        logger.info("Found {} users", users.length);
    }

    @Test(description = "Verify GET single user by ID returns correct user")
    public void testGetUserById() {
        logger.info("Test: Get user by ID");
        int userId = 1;

        Response response = apiClient.get(USERS_ENDPOINT + "/" + userId);

        assertThat(response.getStatusCode())
                .as("Status code should be 200")
                .isEqualTo(200);

        User user = response.as(User.class);
        assertThat(user.getId())
                .as("User ID should match requested ID")
                .isEqualTo(userId);
        assertThat(user.getName())
                .as("User name should not be null")
                .isNotNull();
        assertThat(user.getEmail())
                .as("User email should not be null")
                .isNotNull();

        logger.info("Retrieved user: {} ({})", user.getName(), user.getEmail());
    }

    @Test(description = "Verify GET non-existent user returns 404")
    public void testGetNonExistentUser() {
        logger.info("Test: Get non-existent user");
        int nonExistentUserId = 99999;

        Response response = apiClient.get(USERS_ENDPOINT + "/" + nonExistentUserId);

        assertThat(response.getStatusCode())
                .as("Status code should be 404 for non-existent user")
                .isEqualTo(404);

        logger.info("Correctly received 404 for non-existent user");
    }

    @Test(description = "Verify POST creates a new user")
    public void testCreateUser() {
        logger.info("Test: Create new user");

        User newUser = new User("John Doe", "johndoe", "john.doe@example.com");

        Response response = apiClient.post(USERS_ENDPOINT, newUser);

        assertThat(response.getStatusCode())
                .as("Status code should be 201 for created resource")
                .isEqualTo(201);

        User createdUser = response.as(User.class);
        assertThat(createdUser.getId())
                .as("Created user should have an ID")
                .isGreaterThan(0);
        assertThat(createdUser.getName())
                .as("Created user name should match")
                .isEqualTo(newUser.getName());

        logger.info("Created user with ID: {}", createdUser.getId());
    }

    @Test(description = "Verify PUT updates an existing user")
    public void testUpdateUser() {
        logger.info("Test: Update existing user");
        int userId = 1;

        User updatedUser = new User("Updated Name", "updateduser", "updated@example.com");

        Response response = apiClient.put(USERS_ENDPOINT + "/" + userId, updatedUser);

        assertThat(response.getStatusCode())
                .as("Status code should be 200 for updated resource")
                .isEqualTo(200);

        User returnedUser = response.as(User.class);
        assertThat(returnedUser.getName())
                .as("User name should be updated")
                .isEqualTo(updatedUser.getName());

        logger.info("Successfully updated user {}", userId);
    }

    @Test(description = "Verify DELETE removes a user")
    public void testDeleteUser() {
        logger.info("Test: Delete user");
        int userId = 1;

        Response response = apiClient.delete(USERS_ENDPOINT + "/" + userId);

        assertThat(response.getStatusCode())
                .as("Status code should be 200 for deleted resource")
                .isEqualTo(200);

        logger.info("Successfully deleted user {}", userId);
    }
}
