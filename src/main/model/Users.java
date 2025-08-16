package main.model;

public class Users {
	private String UserID;
	private String Email;
	private String Username;
	private String Password;
	private String DOB;
	private String Role;

	public Users(String userID, String email, String username, String password, String dOB, String role) {
		super();
		UserID = userID;
		Email = email;
		Username = username;
		Password = password;
		DOB = dOB;
		Role = role;
	}

	public String getUserID() {
		return UserID;
	}

	public void setUserID(String userID) {
		UserID = userID;
	}

	public String getEmail() {
		return Email;
	}

	public void setEmail(String email) {
		Email = email;
	}

	public String getUsername() {
		return Username;
	}

	public void setUsername(String username) {
		Username = username;
	}

	public String getPassword() {
		return Password;
	}

	public void setPassword(String password) {
		Password = password;
	}

	public String getDOB() {
		return DOB;
	}

	public void setDOB(String dOB) {
		DOB = dOB;
	}

	public String getRole() {
		return Role;
	}

	public void setRole(String role) {
		Role = role;
	}
}