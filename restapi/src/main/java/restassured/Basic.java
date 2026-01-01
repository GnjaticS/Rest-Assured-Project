package restassured;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.testng.Assert;

import restassured.files.payload;
import restassured.files.ReusableMethods;


/**
 * Hello world!
 *
 */
public class Basic
{
    public static void main( String[] args )
    {
        RestAssured.baseURI = "https://rahulshettyacademy.com";

        // Add Place 
        String response = given().queryParam("key", "qaclick123")
        .header("Content-Type","application/json").body(payload.AddPlace())
        .when().post("maps/api/place/add/json")
                        .then().assertThat().statusCode(200)
                        .body("scope", equalTo("APP"))
                        .header("Server","Apache/2.4.52 (Ubuntu)").extract().asString();

        System.out.println(response);
        //JsonPath js = new JsonPath(response); //for parsing the Json file 
        JsonPath js = ReusableMethods.rawToJson(response);
        String placeID = js.getString("place_id");
        System.out.println("Place ID is "+ placeID);

        //Update address

        String updatedAddress = "Devet Jugovica 15, Novi Sad";

        given().log().all().queryParam("key", "qaclick123").header("Content-Type", "application/json").body("{\r\n" + //
                        "\"place_id\":\""+placeID+"\",\r\n" + //
                        "\"address\":\""+updatedAddress+"\",\r\n" + //
                        "\"key\":\"qaclick123\"\r\n" + //
                        "}").when().put("maps/api/place/update/json").then().assertThat().log().all().statusCode(200).body("msg", equalTo("Address successfully updated"));

        // Get Place 

        
        String getAddress = given().log().all().queryParam("key","qaclick123" ).queryParam("place_id", placeID)
        .when().get("maps/api/place/get/json").then().assertThat().log().all().statusCode(200).extract().asString();

        System.out.println(getAddress);
        //JsonPath js2 = new JsonPath(getAddress);
        JsonPath js2 = ReusableMethods.rawToJson(getAddress);
        String newAddress = js2.getString("address");
        System.out.println("The updated address is " + newAddress);

        ReusableMethods.rawToJson(response);
        

        Assert.assertEquals(newAddress, updatedAddress);

    }}

