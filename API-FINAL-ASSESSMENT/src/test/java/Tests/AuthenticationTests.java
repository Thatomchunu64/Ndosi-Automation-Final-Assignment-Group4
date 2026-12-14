package Tests;

import Utils.DatabaseConnection;
import com.github.javafaker.Faker;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.sql.SQLException;

import static RequestBuilders.Admin.AdminRequestBuilds.*;
import static RequestBuilders.Authorization.AuthorizationRequestBuilds.RegistrationRequest;
import static RequestBuilders.Authorization.AuthorizationRequestBuilds.loginRequest;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

public class AuthenticationTests {

    public static String firstname;
    public static String lastname;
    public static String email;
    public static String password;
    public static String groupId;

    public static Faker fake = new Faker();

    public static int randomNumber() {
        return fake.random().nextInt(1000);
    }

    @BeforeClass
    public static void setUpData() {

        firstname = fake.name().firstName();
        lastname = fake.name().lastName();
        email = firstname + randomNumber()+"@gmail.com";
        password = fake.dragonBall().character() + "@2026";
        groupId = "02215ab2-c57b-43e0-89f8-7538977ffda3";

    }


    @Test
    public static void userRegistrationTest() throws SQLException {

        RegistrationRequest(firstname, lastname, email, password, groupId)
                .then()
                .log()
                .all()
                .assertThat()
                .statusCode(201)
                .body("success", equalTo(true));

        DatabaseConnection.insertUser(email,password);

    }

    @Test(priority = 1)
    public static void adminLoginTest() throws SQLException {

        DatabaseConnection.getLoginDetails("demonslayer@gmail.com");

        adminLoginRequest(DatabaseConnection.getEmail, DatabaseConnection.getPassword)
                .then()
                .log()
                .all()
                .assertThat()
                .statusCode(200)
                .body("success", equalTo(true))//other way of asserting
                .body("message", equalTo("Login successful"))//other way of asserting
                .body("data.token",notNullValue());

    }


    @Test(dependsOnMethods = {"userRegistrationTest", "adminLoginTest"})
    public static void approveUserTest() {

        approveUserRequest()
                .then()
                .log()
                .all()
                .body("success", equalTo(true))
                .body("message", equalTo("User approved successfully"))
                .body("data.approvalStatus", equalTo("approved"));


    }

    @Test(dependsOnMethods = "approveUserTest")
    public static void updateUserRoleTest() {

        String newRole = "admin";

        updateUserRoleRequest(newRole)
                .then()
                .log()
                .all()
                .body("success", equalTo(true))
                .body("message", equalTo("User role updated successfully"))
                .body("data.role", equalTo("admin"));

    }

    @Test(dependsOnMethods = "updateUserRoleTest")
    public static void userLoginTest() throws SQLException {

        DatabaseConnection.getLoginDetails(email);

        loginRequest(DatabaseConnection.getEmail, DatabaseConnection.getPassword)
                .then()
                .log()
                .all()
                .assertThat()
                .statusCode(200)
                .body("success", equalTo(true))
                .body("message", equalTo("Login successful"))
                .body("data.token",notNullValue())
                .body("data.user.role", equalTo("admin"));


    }








}
