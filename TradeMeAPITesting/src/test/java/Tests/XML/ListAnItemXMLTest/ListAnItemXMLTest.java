package Tests.XML.ListAnItemXMLTest;

import Base.BaseTest;
import TradeMeAPIs.utils.ApiUtils;
import TradeMeAPIs.utils.TestDataReader;
import io.qameta.allure.Story;
import io.restassured.path.xml.XmlPath;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import java.io.IOException;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertNotNull;

public class ListAnItemXMLTest extends BaseTest {
    @Story("List an item return xml")
    @Test(description = "List An Item XML test")
    public void testListGeneralItemFromJsonFileXML() throws IOException {
        String requestBody = TestDataReader.readJsonAsString("listGeneralItem.json");

        Response response = given()
                .spec(ApiUtils.getRequestSpecWithOAuth())
                .body(requestBody)
                .when()
                .post(BaseTest.LIST_ITEM_ENDPOINT_XML)
                .then()
                .statusCode(200)
                .extract()
                .response();

        XmlPath xmlPath = response.xmlPath();
        assert(xmlPath.getBoolean("ListingResponse.Success"));
        assertNotNull(xmlPath.getString("ListingResponse.ListingId"));
        assertNotNull(xmlPath.getString("ListingResponse.Description"));

    }

}
