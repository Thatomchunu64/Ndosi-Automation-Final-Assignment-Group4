package RequestBuilders.Admin;

import io.restassured.response.Response;

import static Commons.Routes.*;
import static PayloadBuilders.Admin.AdminPayloadBuilds.updateUserRolePayload;
import static RequestBuilders.Authorization.AuthorizationRequestBuilds.loginRequest;
import static RequestBuilders.Authorization.AuthorizationRequestBuilds.registerUserId;
import static io.restassured.RestAssured.given;

public class AdminRequestBuilds {

    public static String adminToken;
    public static Response response;

    public static Response adminLoginRequest(String adminEmail, String adminPassword) {

        response = loginRequest(adminEmail, adminPassword);

        adminToken = response.jsonPath().getString("data.token");


        return response;

    }


    public static Response approveUserRequest() {

        return given()
                .baseUri(BASE_URL)
                .basePath(APPROVE_USER)
                .contentType("application/json")
                .header("Authorization", "Bearer " + adminToken)
                .pathParam("id", registerUserId)
                .when()
                .put();
    }

    public static Response updateUserRoleRequest(String newRole) {

        return given()
                .baseUri(BASE_URL)
                .basePath(UPDATE_USER_ROLE)
                .contentType("application/json")
                .header("Authorization", "Bearer " + adminToken)
                .pathParam("id", registerUserId)
                .body(updateUserRolePayload(newRole))
                .when()
                .put();
    }


}
