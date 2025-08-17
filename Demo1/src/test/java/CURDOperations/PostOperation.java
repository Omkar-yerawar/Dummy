package CURDOperations;

import org.json.simple.JSONObject;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class PostOperation {
	
	@Test
	public void postOperation() {
		JSONObject jobj = new JSONObject();
		jobj.put("name","CTSAPItest");
		jobj.put("description", "It is a dummy repo");
		
		given()
		.contentType(ContentType.JSON);
		.body(jobj)
		.auth().oauth2("")
		
		.when()
		.post("")
		
		.then()
		.log.all();
		
	}

}
