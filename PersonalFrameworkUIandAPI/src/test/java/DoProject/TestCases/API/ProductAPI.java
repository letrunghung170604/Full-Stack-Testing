package DoProject.TestCases.API;

import DoPrepare.Globals.ConfigsGlobal;
import DoPrepare.Globals.EndPointGlobal;
import DoPrepare.Keywords.ApiKeywords;
import DoPrepare.Listeners.TestListener;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import java.io.File;
import java.net.http.WebSocket;

import static io.restassured.RestAssured.given;


public class ProductAPI {


    @Test(testName = "TC_Product_API_001 API retrieves full product catalog successfully")
    public void verifyProductCatalogIsRetrievedSuccessfully()
    {
        String jsonSchema = "src/test/resources/Schemas/ProductAPI_TC1";
        RequestSpecification requestSpecification = given();
        requestSpecification.baseUri(ConfigsGlobal.BASE_URI);
        requestSpecification.basePath(EndPointGlobal.EP_PRODUCT);
        requestSpecification.filter(new AllureRestAssured());
        requestSpecification.contentType("application/json");


        Response response = requestSpecification.when().get();
        response.prettyPrint();
        response.then().assertThat().body(JsonSchemaValidator.matchesJsonSchema(new File(jsonSchema)));
    }

    @Test(testName = "TC_Product_API_002 API returns product objects with required fields")
    public void verifyReturnedProductsContainRequiredFields()
    {
        String jsonSchema = "src/test/resources/Schemas/ProductAPI_TC2";
        RequestSpecification requestSpecification = given();
        requestSpecification.baseUri(ConfigsGlobal.BASE_URI);
        requestSpecification.basePath(EndPointGlobal.EP_PRODUCT);
        requestSpecification.filter(new AllureRestAssured());
        requestSpecification.contentType("application/json");

        Response response = requestSpecification.when().get();
        response.prettyPrint();
        response.then().assertThat().body(JsonSchemaValidator.matchesJsonSchema(new File(jsonSchema)));
    }

    @Test(testName = "TC_Product_API_003 API returns nested category structure correctly")
    public void verifyReturnedProductsContainNestedCategoryStructure()
    {
        String jsonSchema = "src/test/resources/Schemas/ProductAPI_TC3";
        RequestSpecification requestSpecification = given();
        requestSpecification.baseUri(ConfigsGlobal.BASE_URI);
        requestSpecification.basePath(EndPointGlobal.EP_PRODUCT);
        requestSpecification.filter(new AllureRestAssured());
        requestSpecification.contentType("application/json");

        Response response = requestSpecification.when().get();
        response.prettyPrint();
        response.then().assertThat().body(JsonSchemaValidator.matchesJsonSchema(new File(jsonSchema)));
    }

    @Test(testName = "TC_Product_API_004 API returns product data in a usable baseline format")
    public void verifyReturnedProductDataIsUsableInBaselineFormat()
    {
        String jsonSchema = "src/test/resources/Schemas/ProductAPI_TC4";
        RequestSpecification requestSpecification = given();
        requestSpecification.baseUri(ConfigsGlobal.BASE_URI);
        requestSpecification.basePath(EndPointGlobal.EP_PRODUCT);
        requestSpecification.filter(new AllureRestAssured());
        requestSpecification.contentType("application/json");

        Response response = requestSpecification.when().get();
        response.prettyPrint();
        response.then().assertThat().body(JsonSchemaValidator.matchesJsonSchema(new File(jsonSchema)));
    }

    @Test(testName = "TC_Product_API_005 API rejects unsupported POST method with specified business response")
    public void rejectWhenPostMethodIsUsedOnProductsList()
    {
        RequestSpecification requestSpecification = given();
        requestSpecification.baseUri(ConfigsGlobal.BASE_URI);
        requestSpecification.basePath(EndPointGlobal.EP_PRODUCT);
        requestSpecification.filter(new AllureRestAssured());
        requestSpecification.contentType("application/json");

        Response response = requestSpecification.when().post();
        response.prettyPrint();
//        JsonPath jsonPath = ApiKeywords.extractJsonFromHtmlWrappedResponse(response);
//        Assert.assertNotNull(jsonPath.getInt("responseCode"), "responseCode field is null");
//        Assert.assertEquals(jsonPath.getInt("responseCode"), 405, "The content of the responseCode field is not as expected");
//        Assert.assertNotNull(jsonPath.getString("message"), "message field is null");
//        Assert.assertEquals(jsonPath.getString("message"), "This request method is not supported.", "The content of the message field is not as expected");


        JsonPath jsonPath = response.jsonPath();
        Assert.assertNotNull(jsonPath.get("responseCode"), "responseCode field is null");
        Assert.assertEquals((int)jsonPath.get("responseCode"), 405, "The content of the responseCode field is not as expected");
        Assert.assertNotNull(jsonPath.get("message"), "message field is null");
        Assert.assertEquals(jsonPath.get("message"), "This request method is not supported.", "The content of the message field is not as expected");

    }
}
