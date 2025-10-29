package Root;

public class Routes 
{
	public static final String URL = "https://fakestoreapi.com/";
	
	//Products
	public static final String GET_ALL_PDT = "/products";
	public static final String GET_SPECIFIC_PDT = "/products/{id}";
	public static final String GET_LIMIT_PDT = "/products?limit={LIMIT}";
	public static final String GET_SORTED_PDT = "/products?sort={order}";
	public static final String GET_ALL_PDT_CATEGORY = "/products/categories";
	public static final String GET_SPECIFIC_PDT_CATEGORY = "/products/category/{category}";
	
	//Users
	public static final String GET_ALL_USERS = "/users";
	public static final String GET_SPECIFIC_USER = "/users/{id}";
	public static final String GET_LIMITED_USER = "/users?limit={limit}";
	public static final String GET_SORTED_USERS = "/users?sort={order}";
	
}
