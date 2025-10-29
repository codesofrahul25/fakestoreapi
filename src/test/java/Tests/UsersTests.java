package Tests;

import org.testng.annotations.Test;

import Payloads.ProductPayload;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.io.IOException;
import java.util.List;
import java.util.Random;

import Root.Routes;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import static org.hamcrest.MatcherAssert.assertThat;

public class UsersTests extends BaseClass
{
	
	//Get all users
	//@Test
	public void getAllUsers()
	{
		given()
		.when()
			.get(Routes.GET_ALL_USERS)
		.then()
			.statusCode(200)
			.body("size()", greaterThan(0));
	}
	
	//Get specific user
	//@Test
	public void getSpecificUser() throws IOException
	{
		int id = reader.getIntProperty("userId");
		
		given()
			.pathParam("id", id)
		.when()
			.get(Routes.GET_SPECIFIC_USER)
		.then()
			.statusCode(200);
	}
	
	//Get Limited Users
	@Test
	public void getLimitUser()
	{
		Random ran = new Random();
		given()
			.pathParam("limit", ran.nextInt(5))
		.when()
			.get(Routes.GET_LIMITED_USER)
		.then()
			.statusCode(200);
	}
	
	//Get sorted users
	@Test
	public void getSortedUser()
	{
		Response resp = given()
			.pathParam("order", "desc")
		.when()
			.get(Routes.GET_SORTED_USERS)
		.then()
			.extract().response();
		List<Integer> intvalue = resp.jsonPath().getList("id", Integer.class);
		assertThat(isSortedDesceding(intvalue), is(true));
	}

}
