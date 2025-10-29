package Tests;

import org.testng.annotations.Test;

import Payloads.ProductPayload;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.io.IOException;
import java.util.List;

import Root.Routes;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import static org.hamcrest.MatcherAssert.assertThat;

public class ProductTests extends BaseClass
{
	
	//getting all products
	@Test
	public void getAllProducts()
	{
		given()
		.when()
		 .get(Routes.GET_ALL_PDT)
		.then()
		 .statusCode(200)
		 .body("size()", greaterThan(0));
	}
	
	//getting a specific product
	@Test
	public void getSpecificProduct() throws IOException
	{
		int id = reader.getIntProperty("productId");
		
		given()
			.pathParam("id",id)
		.when()
			.get(Routes.GET_SPECIFIC_PDT)
		.then()
			.statusCode(200)
			.log().body();
	}
	
	//Adding a new Product
	@Test
	public void addProduct()
	{
		ProductPayload payload = new ProductPayload();
		given()
			.contentType(ContentType.JSON)
			.body(payload.pdtPayLoad())
		.when()
			.post(Routes.GET_ALL_PDT)
		.then()
			.statusCode(201)
			.log().body();
	}
	
	//Getting limited product
	@Test
	public void getLimitedProduct()
	{
		given()
			.pathParam("LIMIT","3")
		.when()
			.get(Routes.GET_LIMIT_PDT)
		.then()
			.statusCode(200)
			.log().body()
			.body("size()", equalTo(3));
	}
	
	//Getting products sorted in ascending order
	@Test
	public void getAscendingProduct()
	{
		Response resp = given()
			.pathParam("order", "asc")
		.when()
			.get(Routes.GET_SORTED_PDT)
		.then()
			.statusCode(200)
			.extract().response();
		
		List<Integer> intvalue = resp.jsonPath().getList("id", Integer.class);
		assertThat(isSortedAsceding(intvalue), is(true));
	}
	
	//Getting all product categories
	@Test
	public void getAllCategory()
	{
		given()
		.when()
			.get(Routes.GET_ALL_PDT_CATEGORY)
		.then()
			.statusCode(200)
			.log().body();
	}
	
	//Getting specific product category
	@Test
	public void getSpecificCategory()
	{
		given()
			.pathParam("category", "electronics")
		.when()
			.get(Routes.GET_SPECIFIC_PDT_CATEGORY)
		.then()
			.statusCode(200)
			.log().body();
	}


}
