package Pojo;

public class UsersPojo 
{
	
	private String email;
	private String username;
	private String password;
	private Users_name name;
	private Users_address address;
	private String phone;
	
	public UsersPojo(String email, String username, String password, Users_name name, Users_address address, String phone)
	{
		this.email = email;
		this.username = username;
		this.password = password;
		this.name = name;
		this.address = address;
		this.phone = phone;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public Users_name getName() {
		return name;
	}

	public void setName(Users_name name) {
		this.name = name;
	}

	public Users_address getAddress() {
		return address;
	}

	public void setAddress(Users_address address) {
		this.address = address;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}
	
	

}
