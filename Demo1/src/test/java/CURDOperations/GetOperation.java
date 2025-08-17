package CURDOperations;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class GetOperation {

	@Test
	public void getoperation() {
		given()
		.get("https://api.github.com/repos/")
		.then()
		.log().all();
	}
}
