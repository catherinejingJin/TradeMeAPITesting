package Tests.Json.ListItemTests;

import Base.BaseTest;
import TradeMeAPIs.Models.ListAnItem.Response.ListingItemResultResponse;
import TradeMeAPIs.utils.ApiUtils;
import TradeMeAPIs.utils.TestDataReader;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import java.io.IOException;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertNotNull;


public class ListItemJsonFileTest extends BaseTest {
    @Story("List a general item json file")
    @Test(description = "Happy path Json file")
    public void testListGeneralItemFromJsonFile() throws IOException {
        String requestBody = TestDataReader.readJsonAsString("listGeneralItem.json");

        Response response = given()
                .spec(ApiUtils.getRequestSpecWithOAuth())
                .body(requestBody)
                .when()
                .post(BaseTest.LIST_ITEM_ENDPOINT)
                .then()
                .statusCode(200)
                .extract()
                .response();
        ListingItemResultResponse listingItemResultResponse = response.as(ListingItemResultResponse.class);
        assert(listingItemResultResponse.getSuccess());
        assertNotNull(listingItemResultResponse.getListingId());
        assertNotNull(listingItemResultResponse.getDescription());
    }

}
