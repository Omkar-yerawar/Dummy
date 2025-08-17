package CURDOperations;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class PatchOperation {
	
	@Test
	public void patchOperation() {
		JSONObject jobj = new JSONObject();
		jobj.put("description", "It's a repo");
		
		given()
		.contentType(ContentType.JSON)
		.body(jobj)
		.auth().oauth2("")
		
		.when()
		.patch("")
		
		.then().log().all();
	}

}
