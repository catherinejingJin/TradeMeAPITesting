package TradeMeAPIs.utils;


import TradeMeAPIs.config.ApiConfig;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.qameta.allure.restassured.AllureRestAssured;

public class ApiUtils {

    public static RequestSpecification getRequestSpec() {
        return new RequestSpecBuilder()
                .setBaseUri(ApiConfig.getBaseUrl())
                .setBasePath("/" + ApiConfig.getApiVersion())
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .addFilter(new AllureRestAssured())
                .log(LogDetail.ALL)
                .build();
    }

    public static RequestSpecification getRequestSpecWithOAuth() {
        return getRequestSpec()
                .auth()
                .oauth(ApiConfig.getOAuthConsumerKey(),ApiConfig.getOAuthConsumerSecret(),ApiConfig.getOAuthToken(),ApiConfig.getOAuthSignature());
    }

}
