package Payloads;

import java.util.Random;

import com.github.javafaker.Faker;

import Pojo.Users_address;
import Pojo.Users_geolocation;
import Pojo.Users_name;

public class UsersPayload 
{
	Faker faker;
	Random random;
	
	public void userPayload()
	{
		String email = faker.internet().emailAddress();
		String username = faker.internet().domainName();
		String passwordd = faker.internet().password();
		
		String firstname = faker.name().firstName();
		String lastname = faker.name().lastName();
		Users_name name = new Users_name(firstname, lastname);
		
		String city = faker.address().city();
		String street = faker.address().streetName();
		int number = Integer.parseInt(faker.address().buildingNumber());
		String zipcode = faker.address().zipCode();
		String lat = faker.address().latitude();
		String lon = faker.address().longitude();
		Users_geolocation geo = new Users_geolocation(lat, lon);
		Users_address addresss = new Users_address(city, street, number, zipcode, geo);
	}

}
