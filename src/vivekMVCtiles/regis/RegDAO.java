package vivekMVCtiles.regis;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class RegDAO {

	@Autowired
	SessionFactory sessionFactory;
	
	public boolean insertRegDetails(RegDTO regDTO){
		
		Session ses = sessionFactory.openSession();
		Transaction tsc = ses.beginTransaction();
		int i = (Integer)ses.save(regDTO);
		tsc.commit();                                                         //dont forget to mention this 
		if(i>0){
			return true;
		}else
			return false;	
	}
		
	public List<RegDTO> getRegDetails(){
		
		try {
			Session ses = sessionFactory.openSession();
			Transaction tsc = ses.beginTransaction();
			Criteria cr = ses.createCriteria(RegDTO.class);
			List<RegDTO> rlist = cr.list();
			tsc.commit();
			return rlist;
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	
}
