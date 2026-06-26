package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class BeeceptorSteps {

    Response response;

    @Given("I send GET request to Beeceptor API")
    public void sendGetRequest() {
        response =
                given()
                        .baseUri("https://echo.free.beeceptor.com")
                        .queryParam("author", "beeceptor")
                        .when()
                        .get("/sample-request")
                        .then()
                        .statusCode(200)
                        .extract().response();
    }

    @Then("I validate path ip and headers in GET response")
    public void validateGetResponse() {
        response.then()
                .body("path", notNullValue())
                .body("ip", notNullValue())
                .body("headers", notNullValue());
    }

    @Given("I send POST request with order payload")
    public void sendPostRequest() {

        String payload = """
        {
          "order_id": "12345",
          "customer": {
            "name": "Jane Smith",
            "email": "janesmith@example.com",
            "phone": "1-987-654-3210",
            "address": {
              "street": "456 Oak Street",
              "city": "Metropolis",
              "state": "NY",
              "zipcode": "10001",
              "country": "USA"
            }
          },
          "items": [
            {
              "product_id": "A101",
              "name": "Wireless Headphones",
              "quantity": 1,
              "price": 79.99
            },
            {
              "product_id": "B202",
              "name": "Smartphone Case",
              "quantity": 2,
              "price": 15.99
            }
          ],
          "payment": {
            "method": "credit_card",
            "transaction_id": "txn_67890",
            "amount": 111.97,
            "currency": "USD"
          },
          "shipping": {
            "method": "standard",
            "cost": 5.99,
            "estimated_delivery": "2024-11-15"
          },
          "order_status": "processing",
          "created_at": "2024-11-07T12:00:00Z"
        }
        """;

        response =
                given()
                        .baseUri("http://echo.free.beeceptor.com")
                        .queryParam("author", "beeceptor")
                        .header("Content-Type", "application/json")
                        .body(payload)
                        .when()
                        .post("/sample-request")
                        .then()
                        .statusCode(200)
                        .extract().response();
        System.out.println(response.asPrettyString());
    }

    @Then("I validate customer payment and product information")
    public void validatePostResponse() {
        response.then()
                .body("parsedBody.order_id", equalTo("12345"))
                .body("parsedBody.customer.name", equalTo("Jane Smith"))
                .body("parsedBody.customer.email", equalTo("janesmith@example.com"))
                .body("parsedBody.customer.phone", equalTo("1-987-654-3210"))
                .body("parsedBody.customer.address.city", equalTo("Metropolis"))
                .body("parsedBody.customer.address.state", equalTo("NY"))
                .body("parsedBody.customer.address.country", equalTo("USA"))
                .body("parsedBody.items[0].product_id", equalTo("A101"))
                .body("parsedBody.items[0].name", equalTo("Wireless Headphones"))
                .body("parsedBody.items[0].quantity", equalTo(1))
                .body("parsedBody.items[1].product_id", equalTo("B202"))
                .body("parsedBody.items[1].name", equalTo("Smartphone Case"))
                .body("parsedBody.items[1].quantity", equalTo(2))
                .body("parsedBody.payment.method", equalTo("credit_card"))
                .body("parsedBody.payment.transaction_id", equalTo("txn_67890"))
                .body("parsedBody.payment.amount", equalTo(111.97f))
                .body("parsedBody.payment.currency", equalTo("USD"))
                .body("parsedBody.shipping.method", equalTo("standard"))
                .body("parsedBody.order_status", equalTo("processing"));
    }
}