package steps;

import java.util.List;
import io.cucumber.java.en.*;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import utils.SchemaValidator;

import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.junit.Assert.*;

public class PostSteps {

    private Response response;

    @Given("I create a new post with:")
    public void iCreateNewPost(Map<String, String> data) {

        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";

        Map<String, Object> fixedData = new java.util.HashMap<>();
        fixedData.put("title", data.get("title"));
        fixedData.put("body", data.get("body"));
        fixedData.put("userId", Integer.parseInt(data.get("userId"))); // convert to integer

        response = given()
                .header("Content-Type", "application/json")
                .body(fixedData)
                .post("/posts");
    }


    @When("I send a GET request to {string}")
    public void sendGET(String endpoint) {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
        response = given().get(endpoint);
    }

    @When("I delete post with id {int}")
    public void deletePost(int id) {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
        response = given().delete("/posts/" + id);
    }

    @When("I update post with id {int} using:")
    public void updatePost(int id, Map<String, String> data) {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";

        Map<String, Object> fixedData = new java.util.HashMap<>();
        fixedData.put("title", data.get("title"));
        fixedData.put("body", data.get("body"));
        fixedData.put("userId", Integer.parseInt(data.get("userId")));  // FIX: convert to integer

        response = given()
                .header("Content-Type", "application/json")
                .body(fixedData)
                .put("/posts/" + id);
    }


    @Then("the response status should be {int}")
    public void verifyStatus(int statusCode) {
        assertEquals(statusCode, response.statusCode());
    }

    @Then("the response field {string} should be {string}")
    public void verifyFieldString(String field, String value) {
        assertEquals(value, response.jsonPath().getString(field));
    }

    @Then("the response field {string} should be {int}")
    public void verifyFieldInt(String field, int value) {
        assertEquals(value, response.jsonPath().getInt(field));
    }

    @Then("every post in the response should have a non-null id")
    public void checkIds() {
        List<Integer> ids = response.jsonPath().getList("id", Integer.class);
        assertTrue(ids.stream().allMatch(id -> id != null));
    }

    @Then("the response should match schema {string}")
    public void validateSchema(String schemaFile) {
        SchemaValidator.validate(response, schemaFile);
    }
}
