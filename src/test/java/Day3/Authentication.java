package Day3;
import static org.hamcrest.Matchers.*;
import static io.restassured.RestAssured.*;
import org.testng.annotations.Test;

public class Authentication {
	
	//1. Basic Authentication
	//@Test
	void verifyBasicAuth() {
		
		given()
			.auth().basic("postman","password")
		.when()
			.get("https://postman-echo.com/basic-auth") //https://postman-echo.com/basic-auth
		.then()
			.statusCode(200)
			.body("authenticated", equalTo(true))
			.log().body();
		
	}
	
	//============================================================================================================================
	//2. Basic Preemptive Authentication
	//@Test
	void verifyBasicPreemptiveAuth() {
		
		given()
			.auth().preemptive().basic("postman","password")
		.when()
			.get("https://postman-echo.com/basic-auth") //https://postman-echo.com/basic-auth
		.then()
			.statusCode(200)
			.body("authenticated", equalTo(true))
			.log().body();
		
	}
	
	//============================================================================================================================
	//3. Digest Authentication
	//@Test
	void verifyDigestAuth() {
		
		given()
			.auth().digest("postman","password")
		.when()
			.get("https://postman-echo.com/basic-auth") //https://postman-echo.com/basic-auth
		.then()
			.statusCode(200)
			.body("authenticated", equalTo(true))
			.log().body();
		
	}
	
//============================================================================================================================
	//4. Bearer token Authentication
	//@Test
	void verifyTokenAuth() {
		
		String bearerToken = "Token";
		
		given()
			.header("Authorization","Bearer "+ bearerToken)
		.when()
			.get("https://api.github.com/user/repos") 
		.then()
			.statusCode(200)
			.log().body();
		
	}
	
//============================================================================================================================
		//5. API Key Authentication
		//@Test
		void verifyAPIKeyAuth() {
			
			given()
				.queryParam("q", "Ongole")
				.queryParam("appid", "aToken")
			.when()
				.get("https://api.openweathermap.org/data/2.5/weather") 
			.then()
				.statusCode(200)
				.log().body();
			
		}
		
//============================================================================================================================
		//6. OAUTH2.0 Authentication
		
		/*
		 Pre-requsite for Oauth2.o
		 1.Client ID
		 2.Client Secrete
		 3.Generate Token (Post request)
		 
		 */
				//@Test
				void verifyOAUTHAuth() {
					
					given()
						.queryParam("q", "Ongole")
						.queryParam("appid", "Token")
					.when()
						.get("https://api.openweathermap.org/data/2.5/weather") 
					.then()
						.statusCode(200)
						.log().body();
					
				}
}
