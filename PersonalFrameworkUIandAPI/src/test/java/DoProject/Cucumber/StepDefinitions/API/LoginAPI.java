package DoProject.Cucumber.StepDefinitions.API;

import DoPrepare.Globals.ConfigsGlobal;
import DoPrepare.Globals.EndPointGlobal;
import DoPrepare.Keywords.ApiKeywords;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import org.testng.annotations.Listeners;

import static io.restassured.RestAssured.given;

public class LoginAPI {

    private RequestSpecification requestSpecification;
    private Response response;
    private JsonPath jsonPath;

    @Given("the login API endpoint has been configured")
    public void theLoginAPIEndpointHasBeenConfigured() {

        requestSpecification = given();
        requestSpecification.baseUri(ConfigsGlobal.BASE_URI);
        requestSpecification.basePath(EndPointGlobal.EP_LOGIN);
        requestSpecification.contentType(ContentType.MULTIPART);
        requestSpecification.filter(new AllureRestAssured());
    }

    @When("a login request is submitted with valid registered credentials")
    public void aLoginRequestIsSubmittedWithValidRegisteredCredentials() {

        requestSpecification.multiPart("email", ConfigsGlobal.EMAIL);
        requestSpecification.multiPart("password", ConfigsGlobal.PASSWORD);
        response = requestSpecification.when().post();
    }

    @When("a login request is submitted without an email")
    public void aLoginRequestIsSubmittedWithoutAnEmail() {

        requestSpecification.multiPart("password", ConfigsGlobal.PASSWORD);
        response = requestSpecification.when().post();
    }

    @When("a login request is submitted without a password")
    public void aLoginRequestIsSubmittedWithoutAPassword() {

        requestSpecification.multiPart("email", ConfigsGlobal.EMAIL);
        response = requestSpecification.when().post();
    }

    @When("a login request is submitted without an email and password")
    public void aLoginRequestIsSubmittedWithoutAnEmailAndPassword() {
        response = requestSpecification.when().post();
        response.prettyPrint();
        jsonPath = ApiKeywords.extractJsonFromHtmlWrappedResponse(response);
    }

    @When("a login request is submitted with an existing email and an incorrect password")
    public void aLoginRequestIsSubmittedWithAnExistingEmailAndAnIncorrectPassword() {

        requestSpecification.multiPart("email", ConfigsGlobal.EMAIL);
        requestSpecification.multiPart("password", "ValidPass");
        response = requestSpecification.when().post();
    }

    @When("a login request is submitted with a non-existing email")
    public void aLoginRequestIsSubmittedWithANonExistingEmail() {

        requestSpecification.multiPart("email", "notfound@example.com");
        requestSpecification.multiPart("password", "ValidPass");
        response = requestSpecification.when().post();
    }

    @When("a login request is submitted with an empty email")
    public void aLoginRequestIsSubmittedWithAnEmptyEmail() {

        requestSpecification.multiPart("email", "");
        requestSpecification.multiPart("password", ConfigsGlobal.PASSWORD);
        response = requestSpecification.when().post();
    }

    @When("a login request is submitted with an empty password")
    public void aLoginRequestIsSubmittedWithAnEmptyPassword() {

        requestSpecification.multiPart("email", ConfigsGlobal.EMAIL);
        requestSpecification.multiPart("password", "");
        response = requestSpecification.when().post();
    }

    @When("a login request is submitted with an empty email and password")
    public void aLoginRequestIsSubmittedWithAnEmptyEmailAndPassword() {


        requestSpecification.multiPart("email", "");
        requestSpecification.multiPart("password", "");
        response = requestSpecification.when().post();
    }

    @Then("the login response code is {int}")
    public void theLoginResponseCodeIs(int expectedResponseCode) {

        jsonPath = response.jsonPath();
        Assert.assertNotNull(jsonPath.get("responseCode"), "responseCode field is null");
        Assert.assertEquals((int)jsonPath.get("responseCode"), expectedResponseCode, "The content of the responseCode field is not as expected"
        );
    }

    @And("the login response message is {string}")
    public void theLoginResponseMessageIs(String expectedMessage) {

        jsonPath = response.jsonPath();
        Assert.assertNotNull(jsonPath.get("message"), "message field is null");
        Assert.assertEquals(jsonPath.get("message"), expectedMessage, "The content of the message field is not as expected");
    }
}