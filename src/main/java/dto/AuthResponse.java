package dto;

public class AuthResponse {
	  private String jwt;
	  private String email;
	  private boolean paid;
	  private String role;

	  public AuthResponse(String jwt, String email, boolean paid, String role) {
	    this.jwt = jwt; this.email = email; this.paid = paid; this.role = role;
	  }

	  public String getJwt() {
		  return jwt;
	  }

	  public void setJwt(String jwt) {
		  this.jwt = jwt;
	  }

	  public String getEmail() {
		  return email;
	  }

	  public void setEmail(String email) {
		  this.email = email;
	  }

	  public boolean isPaid() {
		  return paid;
	  }

	  public void setPaid(boolean paid) {
		  this.paid = paid;
	  }

	  public String getRole() {
		  return role;
	  }

	  public void setRole(String role) {
		  this.role = role;
	  }
	  
	  
	}