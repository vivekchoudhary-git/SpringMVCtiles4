package vivekMVCtiles;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import vivekMVCtiles.Location.DistrictBean;
import vivekMVCtiles.Location.StateBean;

@Component
public class LocatDAO {

	@Autowired                                                                             
  SessionFactory sessionFactory;                                        // dont make sessionFactory static over here (especially in case of dependency injection in spring) it would cause error
	
	public List<StateBean> fetchStateDetails(){
		
		Session ses = sessionFactory.openSession();
		Transaction tsc = ses.beginTransaction();                                  // dont forget to write this
		Criteria cri = ses.createCriteria(StateBean.class);
		tsc.commit();                                                                          // dont forget to write this
		List<StateBean> listt = cri.list();
		return listt;
	}
	
	public List<DistrictBean> fetchDistrictDetails(String stCode){
		
		Session ses = sessionFactory.openSession();
		Transaction tsc = ses.beginTransaction();                               
		Criteria cr = ses.createCriteria(DistrictBean.class);
		cr.add(Restrictions.eq("stateCode", stCode));
		tsc.commit();
		List<DistrictBean> dList = cr.list();
	
		return dList;
	}
	
	/*public String getStateNameByID(String stateCode){
		
		Session ses = sessionFactory.openSession();	
		Transaction tsc = ses.beginTransaction();
		
		int stCode = Integer.parseInt(stateCode);
		
		Criteria cr = ses.createCriteria(StateBean.class);
		cr.add(Restrictions.eq("stateCode", stCode));
		List<StateBean> lst = cr.list();
		tsc.commit();                                                                          // dont forget to write this
		StateBean sb = lst.get(0);
		return sb.getStateName();
	}*/
	
	/*public String getDistrictNameByID(String distCode){
		
		Session ses = sessionFactory.openSession();
		Transaction tsc = ses.beginTransaction();
		Criteria cr = ses.createCriteria(DistrictBean.class);
		cr.add(Restrictions.eqOrIsNull("distCode", distCode));
		List<DistrictBean> dlst = cr.list();
		DistrictBean db = dlst.get(0);
		return db.getDistName();
	}*/
}
