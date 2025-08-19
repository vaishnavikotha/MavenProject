package stepdefinitions;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import utilities.APIUtils;
import org.testng.Assert;
import io.cucumber.java.en.*;

import static io.restassured.RestAssured.given;

public class BookingServiceSteps {
    Response response;

    @Given("load the API configurations")
    public void i_load_api_configurations() throws Exception {
        APIUtils.loadConfig();
    }

    @When("I request an access token")
    public void i_request_access_token() {
        APIUtils.generateAccessToken();
    }

    @Then("I should get a valid token")
    public void i_should_get_a_valid_token() {
        Assert.assertNotNull(APIUtils.accessToken, "Access token was not generated");
        System.out.println("Token: " + APIUtils.accessToken);
    }

    private RequestSpecification buildRequestWithOptionalToken() {
        RequestSpecification req = given().header("Accept", "application/json");

        // Add token header only if available
        if (APIUtils.accessToken != null && !APIUtils.accessToken.isEmpty()) {
            req.header("Authorization", "Bearer " + APIUtils.accessToken);
        }
        return req;
    }

    @When("I send booking details to add booking")
    public void i_send_booking_details_to_add_booking() {
        RequestSpecification req = buildRequestWithOptionalToken()
                .header("Content-Type", "application/x-www-form-urlencoded");

        response = req
                .formParam("bookingId", "15")
                .formParam("bookingDate", "01/01/2022")
                .formParam("departCity", "Coimbatore")
                .formParam("arrivalCity", "Chennai")
                .formParam("passengerCount", "3")
                .formParam("trainName", "ChennaiExpress")
                .formParam("passengerName", "Sam")
                .formParam("trainClass", "ThirdAC")
                .formParam("ticketType", "GENERAL")
                .post(APIUtils.getProperty("addBookingPath"));

        System.out.println("Add booking status: " + response.statusCode());
        System.out.println("Add booking body: " + response.asString());
    }

    @Then("booking should be added successfully")
    public void booking_should_be_added_successfully() {
        response.then().statusCode(200);
    }

    @When("I view all bookings")
    public void i_view_all_bookings() {
        response = buildRequestWithOptionalToken()
                .get(APIUtils.getProperty("viewBookingListPath"));

        System.out.println("View list status: " + response.statusCode());
        System.out.println("View list body: " + response.asString());
    }

    @Then("booking list should be displayed")
    public void booking_list_should_be_displayed() {
        response.then().statusCode(200);
    }

    @When("I view booking with ID {string}")
    public void i_view_booking_with_id(String bookingId) {
        response = buildRequestWithOptionalToken()
                .get(APIUtils.getProperty("viewBookingByIdPath") + bookingId);

        System.out.println("View by id status: " + response.statusCode());
        System.out.println("View by id body: " + response.asString());
    }

    @Then("booking details should be displayed")
    public void booking_details_should_be_displayed() {
        response.then().statusCode(200);
    }

    @When("I view bookings by class {string}")
    public void i_view_bookings_by_class(String trainClass) {
        response = buildRequestWithOptionalToken()
                .get(APIUtils.getProperty("viewBookingByClassPath") + trainClass);

        System.out.println("View by class status: " + response.statusCode());
        System.out.println("View by class body: " + response.asString());
    }

    @Then("bookings of that class should be displayed")
    public void bookings_of_that_class_should_be_displayed() {
        response.then().statusCode(200);
    }

    @When("I delete booking with ID {string}")
    public void i_delete_booking_with_id(String bookingId) {
        response = buildRequestWithOptionalToken()
                .delete(APIUtils.getProperty("deleteBookingPath") + bookingId);

        System.out.println("Delete status: " + response.statusCode());
        System.out.println("Delete body: " + response.asString());
    }

    @Then("booking should be deleted successfully")
    public void booking_should_be_deleted_successfully() {
        response.then().statusCode(200);
    }
}
