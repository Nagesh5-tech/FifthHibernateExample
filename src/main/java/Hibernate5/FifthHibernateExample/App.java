package Hibernate5.FifthHibernateExample;
import java.util.*;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
    	
          Scanner sc=new Scanner(System.in);
          Configuration con=new Configuration();
          con.configure("hibernate.cfg.xml");
          
          SessionFactory sf=con.buildSessionFactory();
          
          Session s=sf.openSession();
          
          Transaction t=s.beginTransaction();
          System.out.println("enter id ");
          int id=sc.nextInt();
          NewStudent ns=s.get(NewStudent.class, id);
          if(ns!=null) {
        	  s.remove(ns);
        	  System.out.println("student delete successfully");
          }else {
        	  System.out.println("No data found");
          }
          //System.out.println(ns.id+" "+ns.name+" "+ns.city+" "+ns.pincode);
          
          t.commit();
          
          s.close();
          sf.close();
          
          
        
    }
}
