public class User {
	
	private String userName;
	private String userEmail;
	private String userPhone;
	
	// constuctor
	public User(String userName, String userEmail, String userPhone) {
		this.userName = userName;
		this.userEmail = userEmail;
		this.userPhone = userPhone;
	}
	
	// getters
	public String getUserName() {
		return userName;
	}
	
	public String getUserEmail() {
		return userEmail;
	}
	
	public String getUserPhone() {
		return userPhone;
	}
	
	// setters
	public void setUserName(String userName) {
		this.userName = userName;
	}
	
	public void setUserEmail(String userEmail) {
		this.userEmail = userEmail;
	}
	
	public void setUserPhone(String userPhone) {
		this.userPhone = userPhone;
	}
	
	// method to display user info
	public void displayUserInfo() {
		System.out.println("=== User Information ===");
		System.out.println("Name: " + userName);
		System.out.println("Email: " + userEmail);
		System.out.println("Phone: " + userPhone);
	}
}
