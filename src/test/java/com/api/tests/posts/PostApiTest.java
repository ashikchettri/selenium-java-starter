package com.api.tests.posts;

import com.api.framework.models.Post;
import com.api.tests.base.BaseTest;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

public class PostApiTest extends BaseTest {

    private static final String POSTS_ENDPOINT = "/posts";

    @Test(description = "Verify GET all posts returns 200 and expected count")
    public void testGetAllPosts() {
        logger.info("Test: Get all posts");

        Response response = apiClient.get(POSTS_ENDPOINT);

        assertThat(response.getStatusCode())
                .as("Status code should be 200")
                .isEqualTo(200);

        Post[] posts = response.as(Post[].class);
        assertThat(posts)
                .as("Posts list should have 100 items")
                .hasSize(100);

        logger.info("Retrieved {} posts", posts.length);
    }

    @Test(description = "Verify GET single post by ID")
    public void testGetPostById() {
        logger.info("Test: Get post by ID");
        int postId = 1;

        Response response = apiClient.get(POSTS_ENDPOINT + "/" + postId);

        assertThat(response.getStatusCode())
                .as("Status code should be 200")
                .isEqualTo(200);

        Post post = response.as(Post.class);
        assertThat(post.getId())
                .as("Post ID should match requested ID")
                .isEqualTo(postId);
        assertThat(post.getTitle())
                .as("Post title should not be empty")
                .isNotBlank();
        assertThat(post.getBody())
                .as("Post body should not be empty")
                .isNotBlank();

        logger.info("Retrieved post: {}", post.getTitle());
    }

    @Test(description = "Verify GET posts filtered by userId")
    public void testGetPostsByUserId() {
        logger.info("Test: Get posts by user ID");
        int userId = 1;

        Response response = apiClient.get(POSTS_ENDPOINT, Map.of("userId", userId));

        assertThat(response.getStatusCode())
                .as("Status code should be 200")
                .isEqualTo(200);

        Post[] posts = response.as(Post[].class);
        assertThat(posts)
                .as("Posts should not be empty")
                .isNotEmpty();

        for (Post post : posts) {
            assertThat(post.getUserId())
                    .as("All posts should belong to user " + userId)
                    .isEqualTo(userId);
        }

        logger.info("Found {} posts for user {}", posts.length, userId);
    }

    @Test(description = "Verify POST creates a new post")
    public void testCreatePost() {
        logger.info("Test: Create new post");

        Post newPost = new Post(1, "Test Post Title", "This is the body of the test post.");

        Response response = apiClient.post(POSTS_ENDPOINT, newPost);

        assertThat(response.getStatusCode())
                .as("Status code should be 201 for created resource")
                .isEqualTo(201);

        Post createdPost = response.as(Post.class);
        assertThat(createdPost.getId())
                .as("Created post should have an ID")
                .isGreaterThan(0);
        assertThat(createdPost.getTitle())
                .as("Created post title should match")
                .isEqualTo(newPost.getTitle());
        assertThat(createdPost.getBody())
                .as("Created post body should match")
                .isEqualTo(newPost.getBody());

        logger.info("Created post with ID: {}", createdPost.getId());
    }

    @Test(description = "Verify PATCH partially updates a post")
    public void testPartialUpdatePost() {
        logger.info("Test: Partial update post");
        int postId = 1;

        Map<String, String> partialUpdate = Map.of("title", "Partially Updated Title");

        Response response = apiClient.patch(POSTS_ENDPOINT + "/" + postId, partialUpdate);

        assertThat(response.getStatusCode())
                .as("Status code should be 200 for updated resource")
                .isEqualTo(200);

        Post updatedPost = response.as(Post.class);
        assertThat(updatedPost.getTitle())
                .as("Post title should be updated")
                .isEqualTo("Partially Updated Title");

        logger.info("Successfully partially updated post {}", postId);
    }

    @Test(description = "Verify response time is within acceptable limits")
    public void testResponseTime() {
        logger.info("Test: Verify response time");

        long maxResponseTime = config.getApiTimeout();

        Response response = apiClient.get(POSTS_ENDPOINT);

        assertThat(response.getTime())
                .as("Response time should be less than " + maxResponseTime + "ms")
                .isLessThan(maxResponseTime);

        logger.info("Response time: {}ms", response.getTime());
    }
}
