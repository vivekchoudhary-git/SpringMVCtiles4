package vivekMVCtiles.regis;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import vivekMVCtiles.LocatDAO;
import vivekMVCtiles.Location.CommonBO;
import vivekMVCtiles.Location.CommonBean;
import vivekMVCtiles.Location.CommonDAO;

@Controller
public class ViewController {

	@Autowired
	RegDAO regDAO;	
	@Autowired
	CommonBO commonBO;
	
	@RequestMapping(value="view",method=RequestMethod.GET)
	public ModelAndView viewRegData(ModelMap m){
		
		List<RegDTO> rgList = regDAO.getRegDetails();
		System.out.println("rgList size is  "+rgList.size());
		
		List<CommonBean> cbl = commonBO.getCommonBeanDetails(rgList);
		System.out.println("cbl list size is   "+cbl.size());
            m.addAttribute("comb", cbl);
		
	//	return new ModelAndView("viewRegg","listbindd",rgList);
            return new ModelAndView("viewRegg");
	}
	
}
