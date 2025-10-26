package vivekMVCtiles.update;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import vivekMVCtiles.regis.RegDTO;

@Component
public class UpdateDAO {

	@Autowired
	SessionFactory sessionFactory;
	@Autowired
	RegDTO regDTO;
	
	public List<Integer> getRIDlist(){                                   // there is no requirement of this method as we can show rid list in select tag in jsp using regDTO list
		
		try {
			Session ses = sessionFactory.openSession();
			Transaction tsc = ses.beginTransaction();
		Criteria cr = ses.createCriteria(RegDTO.class).setProjection(Projections.property("rid"));
			List<Integer> ridList = cr.list();
			tsc.commit();
			return ridList;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	
	public RegDTO getRegDetailsByRID(int riid){
		
		try {
			Session ses = sessionFactory.openSession();
			System.out.println("UpdateDAO ridd  "+riid);
			Transaction tsc = ses.beginTransaction();
		Criteria	cr = ses.createCriteria(RegDTO.class);
		cr.add(Restrictions.eq("rid", riid));
		List<RegDTO> listt = cr.list();
		System.out.println("UpdateDAO listt size is  "+listt.size());
		RegDTO rdto = listt.get(0);
		tsc.commit();
			return rdto;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	
	public boolean saveUpdatedData(){
		
		try {
			Session ses = sessionFactory.openSession();
			if(ses==null){
				System.out.println("session is null");
			}else
			{
				Transaction tsc = ses.beginTransaction();
				ses.saveOrUpdate(regDTO);
				tsc.commit();                                              // don't forget to write this
				return true;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}
	
	public boolean deleteRegData(int rid){
		
		try {
		Session ses = sessionFactory.openSession();
		 Transaction tsc = ses.beginTransaction();
		  RegDTO rdto = (RegDTO)ses.load(RegDTO.class, rid);                   // here rid is primary key
		  ses.delete(rdto);                                                                              // here rdto is object of the selected primary key
		  tsc.commit();                                         // don't forget to write this
		  return true ;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false ;
	}
	
}
