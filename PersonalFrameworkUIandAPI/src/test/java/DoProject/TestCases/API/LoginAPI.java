package DoProject.TestCases.API;

import DoPrepare.Globals.ConfigsGlobal;
import DoPrepare.Globals.EndPointGlobal;
import DoPrepare.Helpers.PropertiesHelper;
import DoPrepare.Keywords.ApiKeywords;
import DoPrepare.Listeners.TestListener;
import io.qameta.allure.Step;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.openqa.selenium.json.Json;
import org.testng.Assert;
import org.testng.TestListenerAdapter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import static DoPrepare.Keywords.ApiKeywords.extractJsonFromHtmlWrappedResponse;
import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;


public class LoginAPI {

    @Test(testName = "TC_Login_API_001 API verifies login successfully with valid registered credentials")
    public void verifyLoginWithValidCredentials()
    {
        RequestSpecification requestSpecification = given();
        requestSpecification.baseUri(ConfigsGlobal.BASE_URI);
        requestSpecification.basePath(EndPointGlobal.EP_LOGIN);
        requestSpecification.contentType(ContentType.MULTIPART);
        requestSpecification.filter(new AllureRestAssured());
        requestSpecification.multiPart("email", ConfigsGlobal.EMAIL);
        requestSpecification.multiPart("password", ConfigsGlobal.PASSWORD);

        Response response = requestSpecification.when().post();
        response.prettyPrint();

//        JsonPath jsonPath = ApiKeywords.extractJsonFromHtmlWrappedResponse(response);
//        Assert.assertNotNull(jsonPath.getInt("responseCode"), "responseCode field is null");
//        Assert.assertEquals(jsonPath.getInt("responseCode"), 200, "The content of the responseCode field is not as expected");
//        Assert.assertNotNull(jsonPath.getString("message"), "message field is null");
//        Assert.assertEquals(jsonPath.getString("message"), "User exists!", "The content of the message field is not as expected");

        JsonPath jsonPath = response.jsonPath();
        Assert.assertNotNull(jsonPath.get("responseCode"), "responseCode field is null");
        Assert.assertEquals((int)jsonPath.get("responseCode"), 200, "The content of the responseCode field is not as expected");
        Assert.assertNotNull(jsonPath.get("message"), "message field is null");
        Assert.assertEquals(jsonPath.get("message"), "User exists!", "The content of the message field is not as expected");
    }

    @Test(testName = "TC_Login_API_002 API returns bad request when email parameter is missing")
    public void rejectWhenEmailIsMissing()
    {
        RequestSpecification requestSpecification = given();
        requestSpecification.baseUri(ConfigsGlobal.BASE_URI);
        requestSpecification.basePath(EndPointGlobal.EP_LOGIN);
        requestSpecification.contentType(ContentType.MULTIPART);
        requestSpecification.filter(new AllureRestAssured());
        requestSpecification.multiPart("password", ConfigsGlobal.PASSWORD);

        Response response = requestSpecification.when().post();
        response.prettyPrint();
//        JsonPath jsonPath = ApiKeywords.extractJsonFromHtmlWrappedResponse(response);
//        Assert.assertNotNull(jsonPath.getInt("responseCode"), "responseCode field is null");
//        Assert.assertEquals(jsonPath.getInt("responseCode"), 400, "The content of the responseCode field is not as expected");
//        Assert.assertNotNull(jsonPath.getString("message"), "message field is null");
//        Assert.assertEquals(jsonPath.getString("message"), "Bad request, email or password parameter is missing in POST request.", "The content of the message field is not as expected");

        JsonPath jsonPath = response.jsonPath();
        Assert.assertNotNull(jsonPath.get("responseCode"), "responseCode field is null");
        Assert.assertEquals((int)jsonPath.get("responseCode"), 400, "The content of the responseCode field is not as expected");
        Assert.assertNotNull(jsonPath.get("message"), "message field is null");
        Assert.assertEquals(jsonPath.get("message"), "Bad request, email or password parameter is missing in POST request.", "The content of the message field is not as expected");
    }

    @Test(testName = "TC_Login_API_003 API returns bad request when password parameter is missing")
    public void rejectWhenPasswordIsMissing()
    {
        RequestSpecification requestSpecification = given();
        requestSpecification.baseUri(ConfigsGlobal.BASE_URI);
        requestSpecification.basePath(EndPointGlobal.EP_LOGIN);
        requestSpecification.contentType(ContentType.MULTIPART);
        requestSpecification.filter(new AllureRestAssured());
        requestSpecification.multiPart("email", ConfigsGlobal.EMAIL);

        Response response = requestSpecification.when().post();
        response.prettyPrint();
//        JsonPath jsonPath = ApiKeywords.extractJsonFromHtmlWrappedResponse(response);
//        Assert.assertNotNull(jsonPath.getInt("responseCode"), "responseCode field is null");
//        Assert.assertEquals(jsonPath.getInt("responseCode"), 400, "The content of the responseCode field is not as expected");
//        Assert.assertNotNull(jsonPath.getString("message"), "message field is null");
//        Assert.assertEquals(jsonPath.getString("message"), "Bad request, email or password parameter is missing in POST request.", "The content of the message field is not as expected");

        JsonPath jsonPath = response.jsonPath();
        Assert.assertNotNull(jsonPath.get("responseCode"), "responseCode field is null");
        Assert.assertEquals((int)jsonPath.get("responseCode"), 400, "The content of the responseCode field is not as expected");
        Assert.assertNotNull(jsonPath.get("message"), "message field is null");
        Assert.assertEquals(jsonPath.get("message"), "Bad request, email or password parameter is missing in POST request.", "The content of the message field is not as expected");
    }

    @Test(testName = "TC_Login_API_004 API returns bad request when both email and password parameters are missing")
    public void rejectWhenEmailAndPasswordAreMissing()
    {
        RequestSpecification requestSpecification = given();
        requestSpecification.baseUri(ConfigsGlobal.BASE_URI);
        requestSpecification.basePath(EndPointGlobal.EP_LOGIN);
        requestSpecification.contentType(ContentType.MULTIPART);
        requestSpecification.filter(new AllureRestAssured());

        Response response = requestSpecification.when().post();
        response.prettyPrint();
//        JsonPath jsonPath = ApiKeywords.extractJsonFromHtmlWrappedResponse(response);
//        Assert.assertNotNull(jsonPath.getInt("responseCode"), "responseCode field is null");
//        Assert.assertEquals(jsonPath.getInt("responseCode"), 400, "The content of the responseCode field is not as expected");
//        Assert.assertNotNull(jsonPath.getString("message"), "message field is null");
//        Assert.assertEquals(jsonPath.getString("message"), "Bad request, email or password parameter is missing in POST request.", "The content of the message field is not as expected");

        JsonPath jsonPath = response.jsonPath();
        Assert.assertNotNull(jsonPath.get("responseCode"), "responseCode field is null");
        Assert.assertEquals((int)jsonPath.get("responseCode"), 400, "The content of the responseCode field is not as expected");
        Assert.assertNotNull(jsonPath.get("message"), "message field is null");
        Assert.assertEquals(jsonPath.get("message"), "Bad request, email or password parameter is missing in POST request.", "The content of the message field is not as expected");
    }

    @Test(testName = "TC_Login_API_005 API returns user-not-found response for incorrect password of an existing user")
    public void rejectIncorrectPasswordForExistingUser()
    {
        RequestSpecification requestSpecification = given();
        requestSpecification.baseUri(ConfigsGlobal.BASE_URI);
        requestSpecification.basePath(EndPointGlobal.EP_LOGIN);
        requestSpecification.contentType(ContentType.MULTIPART);
        requestSpecification.filter(new AllureRestAssured());
        requestSpecification.multiPart("email", ConfigsGlobal.EMAIL);
        requestSpecification.multiPart("password", "ValidPass");

        Response response = requestSpecification.when().post();
        response.prettyPrint();
//        JsonPath jsonPath = ApiKeywords.extractJsonFromHtmlWrappedResponse(response);
//        Assert.assertNotNull(jsonPath.getInt("responseCode"), "responseCode field is null");
//        Assert.assertEquals(jsonPath.getInt("responseCode"), 404, "The content of the responseCode field is not as expected");
//        Assert.assertNotNull(jsonPath.getString("message"), "message field is null");
//        Assert.assertEquals(jsonPath.getString("message"), "User not found!", "The content of the message field is not as expected");

        JsonPath jsonPath = response.jsonPath();
        Assert.assertNotNull(jsonPath.get("responseCode"), "responseCode field is null");
        Assert.assertEquals((int)jsonPath.get("responseCode"), 404, "The content of the responseCode field is not as expected");
        Assert.assertNotNull(jsonPath.get("message"), "message field is null");
        Assert.assertEquals(jsonPath.get("message"), "User not found!", "The content of the message field is not as expected");
    }

    @Test(testName = "TC_Login_API_006 API returns user-not-found response for a non-existing user")
    public void rejectNonExistingUser()
    {
        RequestSpecification requestSpecification = given();
        requestSpecification.baseUri(ConfigsGlobal.BASE_URI);
        requestSpecification.basePath(EndPointGlobal.EP_LOGIN);
        requestSpecification.contentType(ContentType.MULTIPART);
        requestSpecification.filter(new AllureRestAssured());
        requestSpecification.multiPart("email", "notfound@example.com");
        requestSpecification.multiPart("password", "ValidPass");

        Response response = requestSpecification.when().post();
        response.prettyPrint();
//        JsonPath jsonPath = ApiKeywords.extractJsonFromHtmlWrappedResponse(response);
//        Assert.assertNotNull(jsonPath.getInt("responseCode"), "responseCode field is null");
//        Assert.assertEquals(jsonPath.getInt("responseCode"), 404, "The content of the responseCode field is not as expected");
//        Assert.assertNotNull(jsonPath.getString("message"), "message field is null");
//        Assert.assertEquals(jsonPath.getString("message"), "User not found!", "The content of the message field is not as expected");

        JsonPath jsonPath = response.jsonPath();
        Assert.assertNotNull(jsonPath.get("responseCode"), "responseCode field is null");
        Assert.assertEquals((int)jsonPath.get("responseCode"), 404, "The content of the responseCode field is not as expected");
        Assert.assertNotNull(jsonPath.get("message"), "message field is null");
        Assert.assertEquals(jsonPath.get("message"), "User not found!", "The content of the message field is not as expected");
    }

    @Test(testName = "TC_Login_API_007 API returns bad request when email parameter is present but empty")
    public void rejectEmptyEmail()
    {
        RequestSpecification requestSpecification = given();
        requestSpecification.baseUri(ConfigsGlobal.BASE_URI);
        requestSpecification.basePath(EndPointGlobal.EP_LOGIN);
        requestSpecification.contentType(ContentType.MULTIPART);
        requestSpecification.filter(new AllureRestAssured());
        requestSpecification.multiPart("email", "");
        requestSpecification.multiPart("password", ConfigsGlobal.PASSWORD);

        Response response = requestSpecification.when().post();
        response.prettyPrint();
//        JsonPath jsonPath = ApiKeywords.extractJsonFromHtmlWrappedResponse(response);
//        Assert.assertNotNull(jsonPath.getInt("responseCode"), "responseCode field is null");
//        Assert.assertEquals(jsonPath.getInt("responseCode"), 404, "The content of the responseCode field is not as expected");
//        Assert.assertNotNull(jsonPath.getString("message"), "message field is null");
//        Assert.assertEquals(jsonPath.getString("message"), "User not found!", "The content of the message field is not as expected");

        JsonPath jsonPath = response.jsonPath();
        Assert.assertNotNull(jsonPath.get("responseCode"), "responseCode field is null");
        Assert.assertEquals((int)jsonPath.get("responseCode"), 404, "The content of the responseCode field is not as expected");
        Assert.assertNotNull(jsonPath.get("message"), "message field is null");
        Assert.assertEquals(jsonPath.get("message"), "User not found!", "The content of the message field is not as expected");
    }

    @Test(testName = "TC_Login_API_008 API returns bad request when password parameter is present but empty")
    public void rejectEmptyPassword()
    {
        RequestSpecification requestSpecification = given();
        requestSpecification.baseUri(ConfigsGlobal.BASE_URI);
        requestSpecification.basePath(EndPointGlobal.EP_LOGIN);
        requestSpecification.contentType(ContentType.MULTIPART);
        requestSpecification.filter(new AllureRestAssured());
        requestSpecification.multiPart("email", ConfigsGlobal.EMAIL);
        requestSpecification.multiPart("password", "");

        Response response = requestSpecification.when().post();
        response.prettyPrint();
//        JsonPath jsonPath = ApiKeywords.extractJsonFromHtmlWrappedResponse(response);
//        Assert.assertNotNull(jsonPath.getInt("responseCode"), "responseCode field is null");
//        Assert.assertEquals(jsonPath.getInt("responseCode"), 404, "The content of the responseCode field is not as expected");
//        Assert.assertNotNull(jsonPath.getString("message"), "message field is null");
//        Assert.assertEquals(jsonPath.getString("message"), "User not found!", "The content of the message field is not as expected");

        JsonPath jsonPath = response.jsonPath();
        Assert.assertNotNull(jsonPath.get("responseCode"), "responseCode field is null");
        Assert.assertEquals((int)jsonPath.get("responseCode"), 404, "The content of the responseCode field is not as expected");
        Assert.assertNotNull(jsonPath.get("message"), "message field is null");
        Assert.assertEquals(jsonPath.get("message"), "User not found!", "The content of the message field is not as expected");
    }

    @Test(testName = "TC_Login_API_009 API returns bad request when both email and password parameters are present but empty")
    public void rejectWhenBothEmailAndPasswordAreEmpty()
    {
        RequestSpecification requestSpecification = given();
        requestSpecification.baseUri(ConfigsGlobal.BASE_URI);
        requestSpecification.basePath(EndPointGlobal.EP_LOGIN);
        requestSpecification.contentType(ContentType.MULTIPART);
        requestSpecification.filter(new AllureRestAssured());
        requestSpecification.multiPart("email", "");
        requestSpecification.multiPart("password", "");

        Response response = requestSpecification.when().post();
        response.prettyPrint();
//        JsonPath jsonPath = ApiKeywords.extractJsonFromHtmlWrappedResponse(response);
//        Assert.assertNotNull(jsonPath.getInt("responseCode"), "responseCode field is null");
//        Assert.assertEquals(jsonPath.getInt("responseCode"), 404, "The content of the responseCode field is not as expected");
//        Assert.assertNotNull(jsonPath.getString("message"), "message field is null");
//        Assert.assertEquals(jsonPath.getString("message"), "User not found!", "The content of the message field is not as expected");

        JsonPath jsonPath = response.jsonPath();
        Assert.assertNotNull(jsonPath.get("responseCode"), "responseCode field is null");
        Assert.assertEquals((int)jsonPath.get("responseCode"), 404, "The content of the responseCode field is not as expected");
        Assert.assertNotNull(jsonPath.get("message"), "message field is null");
        Assert.assertEquals(jsonPath.get("message"), "User not found!", "The content of the message field is not as expected");
    }


}
