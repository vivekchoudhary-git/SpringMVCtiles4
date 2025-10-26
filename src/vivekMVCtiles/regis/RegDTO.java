package vivekMVCtiles.regis;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import org.springframework.stereotype.Component;

@Component                                                      // dont forget to mention this annotation by vivek
@Entity
@Table(name="reg_mvc_feb")
public class RegDTO {

	@Id
	@GeneratedValue
	@Column(name="rid")
	int rid;
	
	@Column(name="stateCode")
	String stateCode;
	
	@Column(name="distCode")
	String distCode;
	
	@Column(name="name")
	String name;
	
	@Column(name="phone")
	String phone;
	
	public int getRid() {
		return rid;
	}
	public void setRid(int rid) {
		this.rid = rid;
	}
	public String getStateCode() {
		return stateCode;
	}
	public void setStateCode(String stateCode) {
		this.stateCode = stateCode;
	}
	public String getDistCode() {
		return distCode;
	}
	public void setDistCode(String distCode) {
		this.distCode = distCode;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	
	
}
