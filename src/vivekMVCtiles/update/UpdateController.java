package vivekMVCtiles.update;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import vivekMVCtiles.Location.CommonBean;
import vivekMVCtiles.Location.CommonDAO;
import vivekMVCtiles.regis.RegDAO;
import vivekMVCtiles.regis.RegDTO;

@Controller
public class UpdateController {

	@Autowired
	RegDAO regDAO;
	@Autowired
	RegDTO regDTO;
	@Autowired
	UpdateDAO updateDAO;
	@Autowired
	CommonBean commonBean;
	@Autowired
	CommonDAO commonDAO;
	
	@RequestMapping(value="update",method=RequestMethod.GET)
	public ModelAndView SelectUpdateRegDetails(ModelMap m){
		
	 List<RegDTO> rgList = regDAO.getRegDetails();
		
	 m.addAttribute("ridBind", regDTO);                                           // rid data in updateSelect jsp  is binded in modelAttribute ridBind and from ridBind we have transfered rid data into regDTO object by vivek
	                                                                                                    // updateSelect form data must be binded by modelAttribute within this method
		return new ModelAndView("updateReg","ridd",rgList);
		
	}
	
	@RequestMapping(value="updateOpen",method=RequestMethod.POST)
	public String UpdateRegDetails(@ModelAttribute("ridBind") RegDTO regDTO,ModelMap m){
		
		RegDTO rdto = updateDAO.getRegDetailsByRID(regDTO.getRid());
		
		BeanUtils.copyProperties(rdto, commonBean);
		commonBean.setStateName(commonDAO.getStateNameByID(Integer.parseInt(rdto.getStateCode())));
		commonBean.setDistName(commonDAO.getDistrictNameByID(rdto.getDistCode()));
		
		m.addAttribute("comBind", commonBean);
		m.addAttribute("upBind", commonBean);
		return "updateRev";
	}
	
	@RequestMapping(value="saveUpdate",method=RequestMethod.POST)
	public String saveUpdatedRegDetails(@ModelAttribute("upBind") CommonBean commonBean,ModelMap m){
		
		BeanUtils.copyProperties(commonBean, regDTO);
		
		System.out.println("saveUpdate "+regDTO.getName()+" "+regDTO.getStateCode()+"  "+regDTO.getDistCode());
		
		if(updateDAO.saveUpdatedData()){
			m.addAttribute("updateMessage", "registration is updated succussfully in database");
		}else
		{
			m.addAttribute("updateMessage", "registration is not updated in database");
		}
		
		return "updateStatus";
		
	}
	
}
