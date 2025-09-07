package Base;


import TradeMeAPIs.config.ApiConfig;
import io.restassured.RestAssured;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.net.URI;

public class BaseTest {
    protected static final Logger logger = LoggerFactory.getLogger(BaseTest.class);
    protected static final String LISTINGS_ENDPOINT = "/listings/latest.Json";
    protected static final String LIST_ITEM_ENDPOINT = "/Selling.Json";
    protected static final String LISTINGS_ENDPOINT_XML = "/listings/latest.xml";
    protected static final String LIST_ITEM_ENDPOINT_XML = "/Selling.xml";

    @BeforeClass
    public void setupClass() {
        RestAssured.baseURI = ApiConfig.getBaseUrl();
        RestAssured.basePath = "/" + ApiConfig.getApiVersion();

        if (Boolean.parseBoolean(ApiConfig.getProperty("log.requests"))) {
            RestAssured.filters(new RequestLoggingFilter());
        }
        if (Boolean.parseBoolean(ApiConfig.getProperty("log.responses"))) {
            RestAssured.filters(new ResponseLoggingFilter());
        }

        logger.info("Base URL: " + RestAssured.baseURI + RestAssured.basePath);
    }

    @BeforeMethod
    public void setupMethod() {
        logger.info("Starting test: " + this.getClass().getSimpleName());
    }
}
