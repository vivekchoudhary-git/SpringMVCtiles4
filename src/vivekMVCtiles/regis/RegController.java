package vivekMVCtiles.regis;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import vivekMVCtiles.LocatDAO;
import vivekMVCtiles.Location.StateBean;

@Controller
public class RegController {

	@Autowired
	RegBean regBean;
	
    @Autowired
    LocatDAO locatDAO;
    
    @Autowired
    RegBO regBO;
    
    @Autowired
    RegDAO regDAO;
	
	@RequestMapping(value="reg",method=RequestMethod.GET)
	public ModelAndView openRegistration(){
		
		return new ModelAndView("openReg","regBind",regBean);
	}
		
	
	@ModelAttribute("statList")                                                          // // ModelAttribute would transfer the stList to reg jsp and the stList is binded in statList by vivek
	public List<StateBean> exploreStateList(){
		
		List<StateBean> stList = locatDAO.fetchStateDetails();
		return stList;
	}
	
	@RequestMapping(value="regSub",method=RequestMethod.POST)
	public ModelAndView regStatus(@ModelAttribute("regBind") RegBean regBean){
		
		if(regBO.transferDataToDTO(regBean)){
			return new ModelAndView("regStatus");
		}else		
		return new ModelAndView("regError");
	}
}
