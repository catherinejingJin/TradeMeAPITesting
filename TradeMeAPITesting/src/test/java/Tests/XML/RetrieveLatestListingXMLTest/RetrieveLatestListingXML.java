package Tests.XML.RetrieveLatestListingXMLTest;

import Base.BaseTest;
import TradeMeAPIs.utils.ApiUtils;
import io.qameta.allure.Story;
import io.restassured.path.xml.XmlPath;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import org.w3c.dom.Node;

import java.util.List;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.*;

public class RetrieveLatestListingXML extends BaseTest{
    @Story("Retrieve lates listing return xml")
    @Test(suiteName = "Retrieve latest listing XML test")
    public void RetriveAllLatestListingXML() {
        Response response = given()
                .spec(ApiUtils.getRequestSpecWithOAuth())
                .when()
                .get(BaseTest.LISTINGS_ENDPOINT_XML)
                .then()
                .statusCode(200)
                .contentType("text/xml")
                .extract().response();
        XmlPath xmlPath = response.xmlPath();

        assertNotNull(xmlPath.getInt("LatestListings.TotalCount"));
        assertEquals(xmlPath.getInt("LatestListings.Page"),1);

    }

    @Test(description = "Verify new condition")
    public void RetrieveNewItemXML() {
        Response response = given()
                .spec(ApiUtils.getRequestSpecWithOAuth())
                .queryParam("condition","new")
                .when()
                .get(BaseTest.LISTINGS_ENDPOINT_XML)
                .then()
                .statusCode(200)
                .contentType("text/xml")
                .extract().response();

        XmlPath xmlPath = response.xmlPath();
        List<Node> listings = xmlPath.getList("LatestListings.List.Listing");

        for(int i = 0; i< listings.size();i++) {
            Boolean isNew = xmlPath.getBoolean("LatestListings.List.Listing[" + i + "].IsNew");
            assert(isNew);
        }
    }

    @Test(description = "Verify has buy now")
    public void RetrieveBuyNowItemXML() {
        Response response = given()
                .spec(ApiUtils.getRequestSpecWithOAuth())
                .queryParam("buy", "BuyNow")
                .when()
                .get(BaseTest.LISTINGS_ENDPOINT_XML)
                .then()
                .statusCode(200)
                .contentType("text/xml")
                .extract().response();

        XmlPath xmlPath = response.xmlPath();
        List<Node> listings = xmlPath.getList("LatestListings.List.Listing");

        for (int i = 0; i < listings.size(); i++) {
            Boolean hasBuyNow = xmlPath.getBoolean("LatestListings.List.Listing[" + i + "].HasBuyNow");
            assert (hasBuyNow);
        }
    }
}
