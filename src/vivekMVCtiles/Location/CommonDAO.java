package vivekMVCtiles.Location;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;

public class CommonDAO {

	@Autowired
	SessionFactory sessionFactory;
	
         public String getStateNameByID(int stateCode){
		try{
		Session ses = sessionFactory.openSession();	
		if(ses==null){
			System.out.println("ses is null ");
		}else
		{
			System.out.println("ses is not null");
		}
		Transaction tsc = ses.beginTransaction();
		
	//	int stCode = Integer.parseInt(stateCode);
		System.out.println("CommonDAO stCode is   "+stateCode);
		Criteria cr = ses.createCriteria(StateBean.class);
		cr.add(Restrictions.eq("stateCode", stateCode));
		List<StateBean> lst = cr.list();
		System.out.println("commonDAO lst size is  "+lst.size());
		tsc.commit();                                                                          // dont forget to write this
		StateBean sb = lst.get(0);
		System.out.println("commonDAO StateName is  "+sb.getStateName());
		return sb.getStateName();
		}catch(Exception e)
		{
			e.printStackTrace();
		}
		return null;
	}

     public String getDistrictNameByID(String distCode){
	
	Session ses = sessionFactory.openSession();
	Transaction tsc = ses.beginTransaction();
	Criteria cr = ses.createCriteria(DistrictBean.class);
	cr.add(Restrictions.eq("distCode", distCode));
	List<DistrictBean> dlst = cr.list();
	System.out.println("CommonDAO dlst size is  "+dlst.size());
	tsc.commit();                                                        // dont forget to write this
	DistrictBean db = dlst.get(0);
	System.out.println("commonDAO district name is   "+db.getDistName());
	return db.getDistName();
}
	
}
