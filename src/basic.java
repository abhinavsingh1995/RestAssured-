import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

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
		
		//Post Adding a new Address,
		String response = given()/*.log().all()*/
			.queryParam("key", "qaclick123").header("content-type","application/json")
			.body("{ \"location\": { \"lat\": -38.383494, \"lng\": 33.427362 }, \"accuracy\": 50,\r\n"
					+ "		 \"name\": \"Frontline house\", \"phone_number\": \"(+91) 983 893 3937\", \"address\":\r\n"
					+ "		 \"29, side layout, cohen 09\", \"types\": [ \"shoe park\", \"shop\" ], \"website\":\r\n"
					+ "		 \"http://google.com\", \"language\": \"French-IN\" }")
		.when().post("/maps/api/place/add/json")
		.then().assertThat().statusCode(200).body("scope", equalTo("APP"))
		.extract().response().asString();
		
//		System.out.println(response);
		
		JsonPath js = new JsonPath(response);
		
		String place_id = js.getString("place_id");
		System.out.println("\n\nplace id : " + place_id);
		
		//Updating a address,
		 String updateResponse = given()/*.log().all()*/
		 	.queryParam("key", "qaclick123").header("content-type","application/json")
		 	.body("{\r\n"
		 			+ "    \"place_id\": \"" + place_id + "\",\r\n"
		 			+ "    \"address\": \"020, side layout, cohen 09\",\r\n"
		 			+ "    \"key\":\"qaclick123\"\r\n"
		 			+ "}\r\n"
		 			+ "")
		 	.when().put("maps/api/place/update/json")
		 	.then().assertThat().statusCode(200)
		 	.extract().response().asString();
		 
		 JsonPath updateObj = new JsonPath(updateResponse);
		 String result = updateObj.get("msg");
		 System.out.println("Response from updating "+result);
		 
		 //get the updated address and verify
		 String givenResponse = given()/*.log().all()*/
		 	.queryParam("key", "qaclick123")
		 	.queryParam("place_id", place_id)
		 	.header("content-type","application/json")
		 .when().get("maps/api/place/get/json")
		 .then().assertThat().statusCode(200).body("address", equalTo("020, side layout, cohen 09"))
		 .extract().response().asString();
		 
		 System.out.println("Response form Given " + givenResponse);

	}
}
