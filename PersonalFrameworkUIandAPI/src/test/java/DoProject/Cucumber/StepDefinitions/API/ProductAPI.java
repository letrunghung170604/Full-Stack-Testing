package DoProject.Cucumber.StepDefinitions.API;

import DoPrepare.Globals.ConfigsGlobal;
import DoPrepare.Globals.EndPointGlobal;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.http.ContentType;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;

import java.io.File;

import static io.restassured.RestAssured.given;

public class ProductAPI {

    private RequestSpecification requestSpecification;
    private Response response;
    private JsonPath jsonPath;

    @Given("the product API endpoint has been configured")
    public void theProductAPIEndpointHasBeenConfigured() {

        requestSpecification = given();
        requestSpecification.baseUri(ConfigsGlobal.BASE_URI);
        requestSpecification.basePath(EndPointGlobal.EP_PRODUCT);
        requestSpecification.filter(new AllureRestAssured());
        requestSpecification.contentType("application/json");
    }

    @When("a product request is submitted with a valid GET method")
    public void aProductRequestIsSubmittedWithAValidGETMethod() {

        response = requestSpecification.when().get();
    }


    @And("the product API response contains a product catalog")
    public void theProductAPIResponseContainsAProductCatalog() {

        String jsonSchema = "src/test/resources/Schemas/ProductAPI_TC1";
        response.then().assertThat().body(JsonSchemaValidator.matchesJsonSchema(new File(jsonSchema)));
    }

    @Then("each product in the product API response contains all required fields")
    public void eachProductInTheProductAPIResponseContainsAllRequiredFields() {

        String jsonSchema = "src/test/resources/Schemas/ProductAPI_TC2";
        response.then().assertThat().body(JsonSchemaValidator.matchesJsonSchema(new File(jsonSchema)));
    }

    @Then("each product category in the product API response contains the expected nested structure")
    public void eachProductCategoryInTheProductAPIResponseContainsTheExpectedNestedStructure() {

        String jsonSchema = "src/test/resources/Schemas/ProductAPI_TC3";
        response.then().assertThat().body(JsonSchemaValidator.matchesJsonSchema(new File(jsonSchema)));
    }

    @Then("each product in the product API response contains usable baseline field values")
    public void eachProductInTheProductAPIResponseContainsUsableBaselineFieldValues() {

        String jsonSchema = "src/test/resources/Schemas/ProductAPI_TC4";
        response.then().assertThat().body(JsonSchemaValidator.matchesJsonSchema(new File(jsonSchema)));
    }

    @When("a product request is submitted with an unsupported POST method")
    public void aProductRequestIsSubmittedWithAnUnsupportedPOSTMethod() {

        response = requestSpecification.when().post();
    }

    @Then("the product API response contains a business error message for the unsupported request")
    public void theProductAPIResponseContainsABusinessErrorMessageForTheUnsupportedRequest() {

        jsonPath = response.jsonPath();
        Assert.assertNotNull(jsonPath.get("responseCode"), "responseCode field is null");
        Assert.assertEquals((int)jsonPath.get("responseCode"), 405, "The content of the responseCode field is not as expected");
        Assert.assertNotNull(jsonPath.get("message"), "message field is null");
        Assert.assertEquals(jsonPath.get("message"), "This request method is not supported.", "The content of the message field is not as expected");
    }
}
