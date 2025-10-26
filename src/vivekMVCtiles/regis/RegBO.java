package vivekMVCtiles.regis;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RegBO {

	@Autowired
	RegDTO regDTO;
	
	@Autowired
	RegDAO regDAO;
	
	public Boolean transferDataToDTO(RegBean regBean){
	
		BeanUtils.copyProperties(regBean, regDTO);
		Boolean res = regDAO.insertRegDetails(regDTO);
		return res;
		
	}
	
}
