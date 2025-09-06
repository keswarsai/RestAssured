package Day2;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.HashMap;
import io.restassured.http.ContentType;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
import org.json.JSONObject;
import org.json.JSONTokener;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

public class PostRequestExamples {
	
	String studentId;
	
	//=======================================================================================================================
	// Create post request body using HasMap
	
	//@Test 
	void createUserUsingHashMap() {
		HashMap <String, Object> requestbody = new HashMap<String, Object>();
		
		requestbody.put("first_name", "Anjalipriya");
		requestbody.put("last_name", "Rajulagari");
		requestbody.put("job_title", "Jr.Associate Consultant");
		requestbody.put("department", "Testing");
		String Courses[]= {"C","C++"};
		requestbody.put("courses", Courses);
				
		studentId = given()
			.contentType("application/json")
			.body(requestbody)
		.when()
			.post("http://192.168.29.106:5000/api/employees")
		.then()
			.statusCode(201)
			.body("first_name",equalTo("Anjalipriya"))
			.body("last_name",equalTo("Rajulagari"))
			.body("job_title", equalTo("Jr.Associate Consultant"))
			.body("courses[0]",equalTo("C"))
			.body("courses[1]",equalTo("C++"))
			.body("department",equalTo("Testing"))
			.log().body()
			.extract().jsonPath().getString("id");
		
	}
	
	//@AfterMethod
	void deleteuserRecord() {
		given()
		.when()
			.delete("http://192.168.29.106:5000/api/employees/" + studentId)
		.then()
			.statusCode(200);
	}
	
	//=========================================================================================================================
	//Using org.json Library
	//@Test 
	void createUserUsingJsonLibrary() {
		JSONObject requestbody = new JSONObject();
		requestbody.put("first_name", "Vamsivardhan");
		requestbody.put("last_name", "Raju");
		requestbody.put("job_title", "Sr.Associate Consultant");
		requestbody.put("department", "Performance Testing");
		String Courses[]= {"C#","Python"};
		requestbody.put("courses", Courses);
				
		studentId = given()
			.contentType("application/json")
			.body(requestbody.toString())
			
		.when()
		
			.post("http://192.168.29.106:5000/api/employees")
		.then()
			.statusCode(201)
			.body("first_name",equalTo("Vamsivardhan"))
			.body("last_name",equalTo("Raju"))
			.body("job_title", equalTo("Sr.Associate Consultant"))
			.body("courses[0]",equalTo("C#"))
			.body("courses[1]",equalTo("Python"))
			.body("department",equalTo("Performance Testing"))
			.log().body()
			.extract().jsonPath().getString("id");
		
	}
	
	//@AfterMethod
	void deletepersonRecord() {
		given()
		.when()
			.delete("http://192.168.29.106:5000/api/employees/" + studentId)
		.then()
			.statusCode(200);
	}
	
	//=======================================================================================================================
	//Using POJO class
	//@Test 
	void createUserUsingPojoClass() {
		UsingPojo requestbody = new UsingPojo();
		requestbody.setFirst_name("Aparna");
		requestbody.setLast_name("KOTTA");
		requestbody.setJob_title("Jr.Associate Consultant");
		requestbody.setDepartment("Manual Testing");
		String Courses[]= {"Java","Python"};
		requestbody.setCourses (Courses);
				
		studentId = given()
			.contentType("application/json")
			.body(requestbody)
			
		.when()
		
			.post("http://192.168.29.106:5000/api/employees")
		.then()
			.statusCode(201)
			.body("first_name",equalTo(requestbody.getFirst_name()))
			.body("last_name",equalTo(requestbody.getLast_name()))
			.body("job_title", equalTo(requestbody.getJob_title()))
			.body("courses[0]",equalTo(requestbody.getCourses()[0]))
			.body("courses[1]",equalTo(requestbody.getCourses()[1]))
			.body("department",equalTo(requestbody.getDepartment()))
			.log().body()
			.extract().jsonPath().getString("id");
		
	}
	
	//@AfterMethod
	void deleteNewUserRecords() {
		given()
			.log().all()
		.when()
			.delete("http://192.168.29.106:5000/api/employees/" + studentId)
		.then()
			.log().all()
			.statusCode(200);
	}
	
	//=======================================================================================================================
	//Using External JSON file
	@Test 
		void createUserUsingExternalFile() throws FileNotFoundException {
		
			File myfile = new File(".\\src\\test\\resources\\Day2\\body.json");
			FileReader fileReader = new FileReader(myfile);
			JSONTokener JsonTokener = new JSONTokener(fileReader);
			JSONObject requestbody = new JSONObject(JsonTokener);
					
			studentId = given()
				.contentType("application/json")
				.body(requestbody.toString())
			.when()
			
				.post("http://127.0.0.1:5000/api/employees")
			.then()
				.statusCode(201)
				.body("first_name",equalTo("Dharahasni"))
				.body("last_name",equalTo("Velamuri"))
				.body("job_title", equalTo("Consultant Manager"))
				.body("courses[0]",equalTo("C#"))
				.body("courses[1]",equalTo("Python"))
				.body("courses[2]",equalTo("Project Management"))
				.body("department",equalTo("SDE"))
				.log().body()
				.extract().jsonPath().getString("id");
			
		}
		
		@AfterMethod
		void deleteJSONUserRecords() {
			given()
				.log().uri()
			.when()
				.delete("http://127.0.0.1:5000/api/employees/"+studentId)
				
			.then()
				//.log().all()
				.statusCode(200);
		}

}

