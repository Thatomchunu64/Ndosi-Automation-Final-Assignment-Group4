package RequestBuilders.Authorization;


import io.restassured.response.Response;

import static Commons.Routes.*;
import static PayloadBuilders.Authorization.AuthorizationPayloadBuilds.loginUserPayload;
import static PayloadBuilders.Authorization.AuthorizationPayloadBuilds.registerUserPayload;
import static io.restassured.RestAssured.given;

public class AuthorizationRequestBuilds {

    public static String registerUserId;
    public static String token;

    public static Response loginRequest(String email, String password) {

        Response response = given()
                .baseUri(BASE_URL)
                .basePath(LOGIN)
                .body(loginUserPayload(email, password))
                .when()
                .post();

        token = response.jsonPath().getString("data.token");

        return response;
    }


    public static Response RegistrationRequest(String firstname, String lastname, String email, String password, String groupId) {

        Response response = given()
                .baseUri(BASE_URL)
                .basePath(REGISTER)
                .body(registerUserPayload(firstname, lastname, email, password, groupId))
                .when()
                .post()
                .then()
                .statusCode(201)
                .extract()
                .response();

        registerUserId = response.jsonPath().getString("data.id");

        return response;
    }



}
