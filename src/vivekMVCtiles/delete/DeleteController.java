package vivekMVCtiles.delete;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import vivekMVCtiles.regis.RegDAO;
import vivekMVCtiles.regis.RegDTO;
import vivekMVCtiles.update.UpdateDAO;

@Controller
public class DeleteController {

	@Autowired
	RegDAO regDAO;
	@Autowired
	RegDTO regDTO;
	@Autowired
	UpdateDAO updateDAO;
	
	@RequestMapping(value="delete",method=RequestMethod.GET)
	public ModelAndView selectRidToDelete(ModelMap m){
		
		List<RegDTO> regList = regDAO.getRegDetails();
		m.addAttribute("deleteRidBind", regDTO);
		
		return new ModelAndView("deleteTile","regListBind",regList);
	}
	
	@RequestMapping(value="deleteThis",method=RequestMethod.POST)
	public String deleteRegDetails(@ModelAttribute("deleteRidBind") RegDTO regDTO,ModelMap m){
		
		System.out.println("deleteThis   "+regDTO.getRid());
		
		if(updateDAO.deleteRegData(regDTO.getRid())){
			m.addAttribute("deleteMessage", "Successfully deleted the registration details in database");
		}else
		{
			m.addAttribute("deleteMessage", "failed registration details are not deleted in database");
		}
		return "deleteStatus";
	}
}
