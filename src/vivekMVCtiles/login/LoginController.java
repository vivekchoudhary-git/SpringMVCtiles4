package vivekMVCtiles.login;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class LoginController {

	@Autowired
	LoginBean loginBean;
	
	@RequestMapping(value="open",method=RequestMethod.GET)
	public ModelAndView openLoginPage(){
		
		return new ModelAndView("loginn","log",loginBean);                       // here log is a model attribute name by vivek
	}
	
	@RequestMapping(value="ulogin",method=RequestMethod.POST)
	public ModelAndView openRegistrationPage(LoginBean loginBean){
		
		String uidd = loginBean.getUid();
		String pass = loginBean.getPassword();
		if(!uidd.equalsIgnoreCase(pass)){
			return new ModelAndView("regg");
		}else
		{
		return new ModelAndView("error");
		}
	}
	
}
