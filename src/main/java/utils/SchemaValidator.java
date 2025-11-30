package utils;

import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;

import java.io.File;

public class SchemaValidator {

    public static void validate(Response response, String schemaName) {
        File schema = new File("src/test/resources/schemas/" + schemaName);
        response.then().assertThat().body(JsonSchemaValidator.matchesJsonSchema(schema));
    }
}
