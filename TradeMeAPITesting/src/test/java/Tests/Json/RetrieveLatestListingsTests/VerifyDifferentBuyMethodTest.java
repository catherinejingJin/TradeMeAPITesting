package Tests.Json.RetrieveLatestListingsTests;

import Base.BaseTest;
import TradeMeAPIs.Models.RetrieveLatestListing.ListingItem;
import TradeMeAPIs.Models.RetrieveLatestListing.ListingResponse;
import TradeMeAPIs.utils.ApiUtils;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class VerifyDifferentBuyMethodTest extends BaseTest {
    @Story("Filter by Buy method")
    @Test(description = "story-1235")
    public void VerifyBuyAllListResult()
    {
        Response response = given()
                .spec(ApiUtils.getRequestSpecWithOAuth())
                .queryParam("buy", "BuyNow")
                .when()
                .get(BaseTest.LISTINGS_ENDPOINT)
                .then()
                .statusCode(200)
                .body("TotalCount", greaterThan(0))
                .extract().response();

        ListingResponse listingResponse = response.as(ListingResponse.class);
        for(ListingItem item: listingResponse.getList()){
            assert(item.getHasBuyNow());
        }
    }
}
