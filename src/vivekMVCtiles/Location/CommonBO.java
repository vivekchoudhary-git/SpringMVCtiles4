package vivekMVCtiles.Location;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import vivekMVCtiles.regis.RegDTO;


@Service
public class CommonBO {

	@Autowired
	CommonDAO commonDAO;
	
	public List<CommonBean> getCommonBeanDetails(List<RegDTO> rgList){
		
		List<CommonBean> cba = new ArrayList<CommonBean>();
		System.out.println("cba size is   "+cba.size());                 // notice here cba size is 0
		
		
		for( RegDTO rg : rgList){
			
			CommonBean cb = new CommonBean();
			cb.setRid(rg.getRid());
			System.out.println("cb.getRid  "+cb.getRid());
			cb.setStateCode(rg.getStateCode());
			System.out.println("cb.getStateCode  "+cb.getStateCode());
			cb.setDistCode(rg.getDistCode());
			System.out.println("cb.getDistCode  "+cb.getDistCode());
			cb.setName(rg.getName());
			System.out.println("cb.getName  "+cb.getName());
			cb.setPhone(rg.getPhone());
			System.out.println("cb.getPhone  "+cb.getPhone());
			cb.setStateName(commonDAO.getStateNameByID(Integer.parseInt(rg.getStateCode())));
			System.out.println("cb.getStateName  "+cb.getStateName());
			cb.setDistName(commonDAO.getDistrictNameByID(rg.getDistCode()));
			System.out.println("cb.getDistName  "+cb.getDistName());
			cba.add(cb);
			System.out.println("inside loop cba size is  "+cba.size());
		}
		System.out.println("outside loop cba size is   "+cba.size());                         // notice here cba size is 3
		return cba;
	}
	
}
