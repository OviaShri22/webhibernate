package dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class HibernateSession {
	public static Session session = null;
	
	public static Session getSession() throws Exception
	{
		if(session==null)
		{
			Configuration conf = new Configuration();
		    conf.configure("hibernate.cfg.xml");
		    session = conf.buildSessionFactory().openSession();
		    
		}
		return session;
	}
}
