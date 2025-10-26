package vivekMVCtiles.Location;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="master_state_list")
public class StateBean {

	@Id
	@Column(name="state_code")
	 int stateCode;
	
	@Column(name="state_name")
	String stateName;
	
	@Column(name="state_shortname")
    String stateShortName;
    
	public int getStateCode() {
		return stateCode;
	}
	public void setStateCode(int stateCode) {
		this.stateCode = stateCode;
	}
	public String getStateName() {
		return stateName;
	}
	public void setStateName(String stateName) {
		this.stateName = stateName;
	}
	public String getStateShortName() {
		return stateShortName;
	}
	public void setStateShortName(String stateShortName) {
		this.stateShortName = stateShortName;
	}
	
	
}
