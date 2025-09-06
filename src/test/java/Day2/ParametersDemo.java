package Day2;
import static io.restassured.RestAssured.*;
import org.testng.annotations.Test;

public class ParametersDemo {
	
	//@Test
	void pathParms() {
		given()
			.pathParam("id",200)
		.when()
			.get("http://localhost:5000/api/employees/{id}")
		.then()
			.statusCode(200)
			.log().all();
	}
	
	//============================================================================================================================
	
	@Test
	void queryParams() {
		given()
			.queryParam("page", 2)
			.queryParam("id", 38)
		.when()
			.get("http://localhost:5000/api/employees")
		.then()
			.statusCode(200)
			.log().body();
		
	}

}
