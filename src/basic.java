import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class basic {
	
/*Rest Assured Basic
 * Given - All inputs to be provided
 * When - To submit the request
 * Then - Validate the response
 */

	public static void main(String[] args) {

		// Validate Add Place api = Mock Google map api

		/*
		 * Base URL:
		 * https://rahulshettyacademy.com/maps/api/place/add/json?key=qaclick123 POST
		 * Body : 
		 * { "location": { "lat": -38.383494, "lng": 33.427362 }, "accuracy": 50,
		 * "name": "Frontline house", "phone_number": "(+91) 983 893 3937", "address":
		 * "29, side layout, cohen 09", "types": [ "shoe park", "shop" ], "website":
		 * "http://google.com", "language": "French-IN" }
		 * 
		 * Sample Response
		 * 
		 * { "status": "OK", "place_id": "928b51f64aed18713b0d164d9be8d67f", "scope":
		 * "APP", "reference":
		 * "736f3c9bec384af62a184a1936d42bb0736f3c9bec384af62a184a1936d42bb0", "id":
		 * "736f3c9bec384af62a184a1936d42bb0" }
		 * 
		 * 
		 */
		
		RestAssured.baseURI ="https://rahulshettyacademy.com/";
		given().log().all()
			.queryParam("key", "qaclick123").header("content-type","application/json")
			.body("{ \"location\": { \"lat\": -38.383494, \"lng\": 33.427362 }, \"accuracy\": 50,\r\n"
					+ "		 \"name\": \"Frontline house\", \"phone_number\": \"(+91) 983 893 3937\", \"address\":\r\n"
					+ "		 \"29, side layout, cohen 09\", \"types\": [ \"shoe park\", \"shop\" ], \"website\":\r\n"
					+ "		 \"http://google.com\", \"language\": \"French-IN\" }")
		.when().post("/maps/api/place/add/json")
		.then().assertThat().statusCode(200).body("scope", equalTo("app"));

	}
}
