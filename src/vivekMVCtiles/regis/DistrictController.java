package vivekMVCtiles.regis;

// Make this controller webService
//  http://localhost:8080/SpringMVCtiles4/dist.do

import java.io.IOException;
import java.util.List;

import org.codehaus.jackson.JsonGenerationException;
import org.codehaus.jackson.map.JsonMappingException;
import org.codehaus.jackson.map.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import vivekMVCtiles.LocatDAO;
import vivekMVCtiles.Location.DistrictBean;

@Controller
public class DistrictController {

	@Autowired
	LocatDAO locatDAO;
	
	@RequestMapping(value="dist",method=RequestMethod.GET)
	public @ResponseBody String getDistrictList(@RequestParam("stateCode")String stateCode){                          //here @ResponseBody is used for webservice by vivek
		
		List<DistrictBean> dlistt = locatDAO.fetchDistrictDetails(stateCode);
		System.out.println("check stCode is  "+stateCode);
		System.out.println("dlistt size is  "+dlistt.size());
		ObjectMapper omap = new ObjectMapper();                                // used this to convert district list into JSON String
		try {
			String jsonLtString = omap.writeValueAsString(dlistt);
			System.out.println(jsonLtString);
			return jsonLtString;
		} catch (JsonGenerationException e) {
		
			e.printStackTrace();
		} catch (JsonMappingException e) {
			
			e.printStackTrace();
		} catch (IOException e) {
			
			e.printStackTrace();
		}
		return null;
	}
	
}
