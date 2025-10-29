package Tests;

import static io.restassured.RestAssured.given;

import java.util.Map;

import org.testng.annotations.Test;

import Payloads.ProductPayload;
import Pojo.ProductPojo;
import Root.Routes;
import io.restassured.http.ContentType;

public class ProductDataDrivenTest extends BaseClass {
	
	@Test(dataProvider = "jsonDataProvider", dataProviderClass = Utils.DataProviders.class)
	public void testProductDDT(Map<String, String> data)
	{
		String title = data.get("title");
		double price = Double.parseDouble(data.get("price"));
		String category = data.get("category");
		String description = data.get("description");
		String image = data.get("image");
		
		ProductPojo pojo = new ProductPojo(title, price, category, description, image);
		
		given()
			.contentType(ContentType.JSON)
			.body(pojo)
		.when()
			.post(Routes.GET_ALL_PDT)
		.then()
			.statusCode(201)
			.log().body();
	}

}
