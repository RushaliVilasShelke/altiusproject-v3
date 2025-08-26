package test;
/**
 * @author ${Kartik Gavhale}
 *
 * ${Automation}
 */
public class UserDetails 
{
	String username ;
	String password;
	String condition;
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
	public String getCondition() {
		return condition;
	}
	public void setCondition(String condition) {
		this.condition = condition;
	}
	@Override
	public String toString() {
		return "UserDetails [username=" + username + ", password=" + password + ", condition=" + condition + "]";
	}

	
}
