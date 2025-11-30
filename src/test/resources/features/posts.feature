Feature: JSONPlaceholder API Testing

  Scenario: Create a new post
    Given I create a new post with:
      | title | Learn API Testing |
      | body  | Practicing API testing with JSONPlaceholder |
      | userId | 101 |
    Then the response status should be 201
    And the response field "title" should be "Learn API Testing"
    And the response field "body" should be "Practicing API testing with JSONPlaceholder"
    And the response field "userId" should be 101
    And the response should match schema "createPostSchema.json"

  Scenario: Retrieve posts
    When I send a GET request to "/posts"
    Then the response status should be 200
    And every post in the response should have a non-null id
    And the response should match schema "getPostsSchema.json"

  Scenario: Delete a post
    When I delete post with id 1
    Then the response status should be 200
    And the response should match schema "deletePostSchema.json"

  Scenario: Update a post
    When I update post with id 1 using:
      | title | Updated Post Title |
      | body  | This is the updated body content. |
      | userId | 99 |
    Then the response status should be 200
    And the response field "title" should be "Updated Post Title"
    And the response field "body" should be "This is the updated body content."
    And the response field "userId" should be 99
    And the response should match schema "updatePostSchema.json"
