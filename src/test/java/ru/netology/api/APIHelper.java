package ru.netology.api;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import ru.netology.data.DataHelper;

import java.util.Arrays;
import java.util.List;

import static io.restassured.RestAssured.given;

public class APIHelper {
    private static final RequestSpecification requestSpec = new RequestSpecBuilder()
            .setBaseUri("http://localhost")
            .setPort(9999)
            .setAccept(ContentType.JSON)
            .setContentType(ContentType.JSON)
            .log(LogDetail.ALL)
            .build();

    private APIHelper() {
    }

    public static void login(DataHelper.AuthInfo authInfo, int expectedStatusCode) {
        given()
                .spec(requestSpec)
                .body(authInfo)
                .when()
                .post("/api/auth")
                .then()
                .statusCode(expectedStatusCode);
    }

    public static String verifyAndGetToken(DataHelper.VerificationInfo verificationInfo) {
        return given()
                .spec(requestSpec)
                .body(verificationInfo)
                .when()
                .post("/api/auth/verification")
                .then()
                .statusCode(200)
                .extract()
                .path("token");
    }

    public static List<DataHelper.CardInfo> getCards(String token) {
        DataHelper.CardInfo[] cards = given()
                .spec(requestSpec)
                .header("Authorization", "Bearer " + token)
                .when()
                .get("/api/cards")
                .then()
                .statusCode(200)
                .extract()
                .as(DataHelper.CardInfo[].class);
        return Arrays.asList(cards);
    }

    public static void transfer(String token, DataHelper.TransferInfo transferInfo, int expectedStatusCode) {
        given()
                .spec(requestSpec)
                .header("Authorization", "Bearer " + token)
                .body(transferInfo)
                .when()
                .post("/api/transfer")
                .then()
                .statusCode(expectedStatusCode);
    }
}