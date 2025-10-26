package vivekMVCtiles.login;

import org.springframework.stereotype.Component;

@Component
public class LoginBean {

	String uid;
	String password;
	
	public String getUid() {
		return uid;
	}
	public void setUid(String uid) {
		this.uid = uid;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	
}
