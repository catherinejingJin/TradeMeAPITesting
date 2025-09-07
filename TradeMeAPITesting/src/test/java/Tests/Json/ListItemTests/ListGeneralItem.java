package Tests.Json.ListItemTests;


import Base.BaseTest;
import TradeMeAPIs.Models.ListAnItem.Request.Attribute;
import TradeMeAPIs.Models.ListAnItem.Request.ListingItemRequest;
import TradeMeAPIs.Models.ListAnItem.Request.ShippingOption;
import TradeMeAPIs.Models.ListAnItem.Response.ListingItemResultResponse;
import TradeMeAPIs.utils.ApiUtils;
import io.qameta.allure.Story;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import java.util.Arrays;
import java.util.List;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertNotNull;

public class ListGeneralItem extends BaseTest {
        @Story("List a general item")
        @Test(description = "Happy path for list a general item with auction")
        public void verifyListAGeneralItemSuccessfully()
        {
            ListingItemRequest listingItemRequest = createListingItemRequest();
            Response response = given()
                    .spec(ApiUtils.getRequestSpecWithOAuth())
                    .body(listingItemRequest)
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

    protected ListingItemRequest createListingItemRequest() {
        // Create shipping options
        ShippingOption shippingOption = ShippingOption.builder()
                .type("Custom")
                .price("40.0")
                .method("Courier NZ Wide")
                .build();

        // Create attributes
        List<Attribute> attributes = Arrays.asList(
                Attribute.builder().name("BikeApproximateValue").value("500").build(),
                Attribute.builder().name("EngineSize").value("4500").build(),
                Attribute.builder().name("Kilometres").value("10000").build(),
                Attribute.builder().name("BikeMake").value("Keeway").build(),
                Attribute.builder().name("BikeModel").value("K1200S").build(),
                Attribute.builder().name("OnRoadCosts").value("True").build(),
                Attribute.builder().name("Year").value("2006").build()
        );

        // Create Listing Request
        return ListingItemRequest.builder()
                .category("2508")
                .description(Arrays.asList("The best Audi you'll find anywhere!"))
                .startPrice("69.00")
                .reservePrice("69.00")
                .duration("Three")
                .pickup("Forbid")
                .isBrandNew("true")
                .shippingOptions(Arrays.asList(shippingOption))
                .paymentMethods(Arrays.asList(1))
                .attributes(attributes)
                .build();
    }
}
