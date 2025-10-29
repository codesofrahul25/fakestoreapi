package Payloads;

import java.util.Random;

import com.github.javafaker.Faker;

import Pojo.ProductPojo;

public class ProductPayload 
{
	Faker faker = new Faker();
	Random random = new Random();
	
	public ProductPojo pdtPayLoad()
	{
	String title = faker.commerce().productName();
	double price = Double.parseDouble(faker.commerce().price());
	String[] categories = {"women's clothing", "men's clothing", "electronics", "jewelery"};
	String category = categories[random.nextInt(categories.length)];
	String description = faker.lorem().sentence();
	String image = "https://fakestoreapi.com/img/71-3HjGNDUL._AC_SY879._SX._UX._SY._UY_t.png";
	
	ProductPojo pdtpojo = new ProductPojo(title, price, category, description, image);
	return pdtpojo;
	
	}
}
