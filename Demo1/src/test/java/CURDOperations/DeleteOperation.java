package CURDOperations;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class DeleteOperation {
	
	@Test
	public void deleteOperation() {
		
		given()
		.auth().oauth2("")
		
		when()
		.delete("")
		.
	}

}
