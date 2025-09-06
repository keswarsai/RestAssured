package Day1;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;

/*
 Pre-conditions  ---given()---- content type,set cookies,add auth,add param,set headers etc..,
 Actions/steps   ---when() ---- get,post,patch,put,delete
 validation      ---then() ---- validate status code, extract response,headers,cookies &response body
 
 Validations:
 	status code
 	Response Body
 	Response Type
 	Content-Type
 	Response String
 */
public class HTTPMethodsDemo {
	int userId;
	
	//Test to retrieve users and validate the response
	@Test(priority =1, enabled = false)
	void getUsers() {
		given()
		
		.when()
			.get("http://localhost:5000/api/employees?page=1")
			
		.then()
			.statusCode(200)
			.body("page",equalTo(1))
			.body(containsString("email"))
			.header("Content-Type", equalTo("application/json"))
			.time(lessThan(2000L))
			.log().all();
	}
	
	@Test(priority =2, enabled = false)
	void createUsers() {
		HashMap<String, String> data =new HashMap<String, String>();
		data.put("first_name", "Eswarsairam");
		data.put("last_name", "KOTTA");
        data.put("job_title", "Associate Consultant");
        data.put("department", "Testing");
		
		userId = given()
			.contentType(ContentType.JSON)
			.body(data)
			
		.when()
			.post("http://192.168.29.106:5000/api/employees")
			
		.then()
			.statusCode(201)
			.time(lessThan(2000L))
			.header("Content-Type", equalTo("application/json"))
			.body("first_name", equalTo("Eswarsairam"))
			.body("last_name", equalTo("KOTTA"))
			.body("department", equalTo("Testing"))
			.body("job_title", equalTo("Associate Consultant"))
			.body(containsString("id"))
			.log().all()
			.extract().jsonPath().getInt("id");
	}
	
	@Test(priority =3, dependsOnMethods= {"createUsers"}, enabled = false)
	void updateUsers() {
		HashMap<String, String> data =new HashMap<String, String>();
		data.put("first_name", "Eswar");
		data.put("last_name", "K");
        data.put("job_title", "Sr.Associate Consultant");
        data.put("department", "AutomationTesting");
		
		given()
			.contentType(ContentType.JSON)
			.body(data)
			
		
		.when()
			.put("http://192.168.29.106:5000/api/employees/"+ userId)
			
		.then()
			.statusCode(200)
			.time(lessThan(2000L))
			.header("Content-Type", equalTo("application/json"))
			.body("first_name", equalTo("Eswar"))
			.body("job_title", equalTo("Sr.Associate Consultant"))
			.body(containsString("id"))
			.log().all();
	}
	@Test(priority = 5, dependsOnMethods= {"createUsers"}, enabled = false)
	void deleteUsers() {
		given()
		.when()
			.delete("http://192.168.29.106:5000/api/employees/"+  userId)
		.then()
			.statusCode(200)
			.time(lessThan(2000L))
			//.body(emptyOrNullString())
			.log().all();
	}
	
	@Test(priority = 4, enabled = false)
	void gethangeLog() {
		given()
		.when()
			.get("http://192.168.29.106:5000/api/changelog")
		.then()
			.log().all()
			.statusCode(200);
	}
	
	@Test(priority = 5, enabled = false)
	void deleteUser() {
		given()
		.when()
			.delete("http://192.168.29.106:5000/api/employees/204")
		.then()
			.statusCode(200);
	}
		
}
